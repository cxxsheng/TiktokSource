package com.bytedance.android.shopping.store.moments.dto;

import X.C0NJE;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Deprecated;

@Deprecated(message = "混排 建议使用商城的 ECHybridListSectionDTO")
/* loaded from: classes7.dex */
public final class SectionDTO implements Serializable {
    public static final C0NJE Companion = new Object() { // from class: X.0NJE
    };

    @SerializedName("items")
    public ArrayList<ItemDTO> items;

    @SerializedName("layout_column")
    public int layoutColumn;

    @SerializedName("operation_type")
    public Integer operationType;

    @SerializedName("section_id")
    public String sectionId;

    @SerializedName("section_style")
    public StyleDTO sectionStyle;

    @SerializedName("type")
    public int type;

    public final ArrayList<ItemDTO> getItems() {
        return this.items;
    }

    public final int getLayoutColumn() {
        return this.layoutColumn;
    }

    public final Integer getOperationType() {
        return this.operationType;
    }

    public final String getSectionId() {
        return this.sectionId;
    }

    public final StyleDTO getSectionStyle() {
        return this.sectionStyle;
    }

    public final int getType() {
        return this.type;
    }

    public final void setItems(ArrayList<ItemDTO> arrayList) {
        this.items = arrayList;
    }

    public final void setLayoutColumn(int i) {
        this.layoutColumn = i;
    }

    public final void setOperationType(Integer num) {
        this.operationType = num;
    }

    public final void setSectionId(String str) {
        this.sectionId = str;
    }

    public final void setSectionStyle(StyleDTO styleDTO) {
        this.sectionStyle = styleDTO;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
