package com.gitee.sqlrest.common.dto;

import com.gitee.sqlrest.common.enums.ParamTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("出参信息")
public class OutParam implements Serializable {

  @ApiModelProperty("ID(前端生成并使用)")
  private String id;

  @ApiModelProperty("参数名")
  private String name;

  @ApiModelProperty("参数类型")
  private ParamTypeEnum type;

  @ApiModelProperty("是否为数组")
  private Boolean isArray;

  @ApiModelProperty("参数描述")
  private String remark;

  @ApiModelProperty("Object类型的子元素")
  private List<OutParam> children;
}
