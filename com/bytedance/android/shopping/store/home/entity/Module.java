package com.bytedance.android.shopping.store.home.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes7.dex */
public final class Module implements Serializable {

    @SerializedName("data")
    public String data;

    @SerializedName("material_id")
    public String materialId;

    @SerializedName("module_extra")
    public Map<String, String> moduleExtra;

    @SerializedName("name")
    public String name = "";

    public final String getData() {
        return this.data;
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final Map<String, String> getModuleExtra() {
        return this.moduleExtra;
    }

    public final String getName() {
        return this.name;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setMaterialId(String str) {
        this.materialId = str;
    }

    public final void setModuleExtra(Map<String, String> map) {
        this.moduleExtra = map;
    }

    public final void setName(String str) {
        this.name = str;
    }
}
