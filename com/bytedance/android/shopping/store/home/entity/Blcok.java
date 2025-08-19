package com.bytedance.android.shopping.store.home.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class Blcok implements Serializable {

    @SerializedName("block_code")
    public String blockCode = "";

    @SerializedName("global_data")
    public Map<String, String> globalData;

    @SerializedName("module_list")
    public List<Module> moduleList;

    public final String getBlockCode() {
        return this.blockCode;
    }

    public final Map<String, String> getGlobalData() {
        return this.globalData;
    }

    public final List<Module> getModuleList() {
        return this.moduleList;
    }

    public final void setBlockCode(String str) {
        this.blockCode = str;
    }

    public final void setGlobalData(Map<String, String> map) {
        this.globalData = map;
    }

    public final void setModuleList(List<Module> list) {
        this.moduleList = list;
    }
}
