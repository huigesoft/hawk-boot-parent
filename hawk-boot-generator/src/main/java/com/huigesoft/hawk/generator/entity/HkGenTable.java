/*
 * Copyright 2026-present the HuiGeSoft or Wangwenhui.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * 
 * Email: wangwha@126.com
 * 
 */
package com.huigesoft.hawk.generator.entity;

import java.util.List;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.huigesoft.hawk.base.annotation.HkEntity;
import com.huigesoft.hawk.base.annotation.HkField;
import com.huigesoft.hawk.base.entity.BaseEntity;

/**
 * @ClassName: HkGeneratorCode
 *
 * @Description: 代码生成器实体类
 *
 * @author: 王文辉
 *
 * @date: 2026年5月13日 11:59:40
 * 
 */
@HkEntity("代码生成器")
public class HkGenTable extends BaseEntity {

	private static final long serialVersionUID = 3568898004818565274L;

	@TableId(value = "code_id", type = IdType.ASSIGN_ID)
	private String codeId;

	@HkField("代码类型")
	private Integer codeType;

	@HkField("代码备注")
	private String codeMark;

	@HkField("表名")
	private String tableName;

	@HkField("父类字段名")
	private String parentColumn;

	@HkField("关联字段名")
	private String associate‌Column;

	@HkField("父类ID")
	private String parentCodeId;

	@HkField("字段列表")
	private List<HkGenColumn> columns;

	@HkField("查询字段")
	private List<HkGenColumn> searchColumns;

	@HkField("子表列表")
	private List<HkGenTable> subTables;

	public String getCodeId() {
		return codeId;
	}

	public void setCodeId(String codeId) {
		this.codeId = codeId;
	}

	public Integer getCodeType() {
		return codeType;
	}

	public void setCodeType(Integer codeType) {
		this.codeType = codeType;
	}

	public String getCodeMark() {
		return codeMark;
	}

	public void setCodeMark(String codeMark) {
		this.codeMark = codeMark;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public String getParentColumn() {
		return parentColumn;
	}

	public void setParentColumn(String parentColumn) {
		this.parentColumn = parentColumn;
	}

	public String getAssociateColumn() {
		return associateColumn;
	}

	public void setAssociateColumn(String associateColumn) {
		this.associateColumn = associateColumn;
	}

	public List<HkGenColumn> getColumns() {
		return columns;
	}

	public void setColumns(List<HkGenColumn> columns) {
		this.columns = columns;
	}

	public List<HkGenTable> getSubTables() {
		return subTables;
	}

	public void setSubTables(List<HkGenTable> subTables) {
		this.subTables = subTables;
	}

	public List<HkGenColumn> getSearchColumns() {
		return searchColumns;
	}

	public void setSearchColumns(List<HkGenColumn> searchColumns) {
		this.searchColumns = searchColumns;
	}

	public String getParentCodeId() {
		return parentCodeId;
	}

	public void setParentCodeId(String parentCodeId) {
		this.parentCodeId = parentCodeId;
	}

}
