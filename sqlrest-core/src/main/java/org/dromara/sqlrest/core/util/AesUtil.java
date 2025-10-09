package org.dromara.sqlrest.core.util;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;

public class AesUtil {
	public static  String SECRET_KEY="6635BC05BC357FEC7A85FDB9C972AD01";//秘钥,32位 ,十六进制字符串
	private static final String KEY_AES = "AES";
	private static final String MODEL = "AES/CBC/PKCS5Padding";
	private static final int IV_LENGTH = 16;

	public static void main(String[] args) throws Exception {
		//System.out.println("新秘钥generateSecureKey()->"+generateSecureKey());
		//System.out.println("1加密后的值"+encryptString("1"));
	}
	public static String generateSecureKey() {
		SecureRandom random = new SecureRandom();
		byte[] keyBytes = new byte[16]; // 128 bits
		random.nextBytes(keyBytes);
		return byte2hex(keyBytes); // 转换为十六进制字符串表示
	}
	public static String encryptString(String src) throws Exception {
		if(src==null ||src.equals("")) {
			return "";
		}
		return encrypt(src,SECRET_KEY);
	}

	public static String encrypt(String src, String key) throws Exception {
		if (key == null || key.length() != 32) {
			throw new Exception("key length error");
		}
		byte[] raw = key.getBytes();
		SecretKeySpec skeySpec = new SecretKeySpec(raw, KEY_AES);
		Cipher cipher = Cipher.getInstance(MODEL);

		// 生成随机IV
		byte[] iv = new byte[IV_LENGTH];
		new SecureRandom().nextBytes(iv);
		IvParameterSpec ivSpec = new IvParameterSpec(iv);

		cipher.init(Cipher.ENCRYPT_MODE, skeySpec, ivSpec);
		byte[] encrypted = cipher.doFinal(src.getBytes("UTF-8"));

		// 将IV和密文合并
		byte[] encryptedWithIv = new byte[IV_LENGTH + encrypted.length];
		System.arraycopy(iv, 0, encryptedWithIv, 0, IV_LENGTH);
		System.arraycopy(encrypted, 0, encryptedWithIv, IV_LENGTH, encrypted.length);

		return byte2hex(encryptedWithIv);
	}

	public static String decryptString(String src) throws Exception {
		if(src==null ||src.equals("")) {
			return "";
		}
		return decrypt(src,SECRET_KEY);
	}
	public static String decrypt(String src, String key) throws Exception {
		if (key == null || key.length() != 32) {
			throw new Exception("key不满足条件");
		}
		byte[] raw = key.getBytes();
		SecretKeySpec skeySpec = new SecretKeySpec(raw, KEY_AES);
		Cipher cipher = Cipher.getInstance(MODEL);

		// 从密文中提取IV
		byte[] srcBytes = hex2byte(src);
		byte[] iv = new byte[IV_LENGTH];
		byte[] encrypted = new byte[srcBytes.length - IV_LENGTH];

		System.arraycopy(srcBytes, 0, iv, 0, IV_LENGTH);
		System.arraycopy(srcBytes, IV_LENGTH, encrypted, 0, encrypted.length);

		IvParameterSpec ivSpec = new IvParameterSpec(iv);

		cipher.init(Cipher.DECRYPT_MODE, skeySpec, ivSpec);
		byte[] original = cipher.doFinal(encrypted);
		String originalString = new String(original, "UTF-8");
		return originalString;	}

	public static byte[] hex2byte(String strhex) {
		if (strhex == null) {
			return null;
		}
		int l = strhex.length();
		if (l % 2 == 1) {
			return null;
		}
		byte[] b = new byte[l / 2];
		for (int i = 0; i != l / 2; i++) {
			b[i] = (byte) Integer.parseInt(strhex.substring(i * 2, i * 2 + 2),
					16);
		}
		return b;
	}

	public static String byte2hex(byte[] b) {
		String hs = "";
		String stmp = "";
		for (int n = 0; n < b.length; n++) {
			stmp = (Integer.toHexString(b[n] & 0XFF));
			if (stmp.length() == 1) {
				hs = hs + "0" + stmp;
			} else {
				hs = hs + stmp;
			}
		}
		return hs.toUpperCase();
	}


}
