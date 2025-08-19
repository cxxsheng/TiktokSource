package com.bytedance.android.shopping.store.home.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ECShopBrandModuleInfo implements Serializable {

    @SerializedName("module_list")
    public final List<ECShopBrandHeaderModule> moduleList;

    public final List<ECShopBrandHeaderModule> getModuleList() {
        return this.moduleList;
    }
}
