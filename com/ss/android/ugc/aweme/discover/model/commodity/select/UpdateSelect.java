package com.ss.android.ugc.aweme.discover.model.commodity.select;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes20.dex */
public final class UpdateSelect implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("business_info")
    public Map<String, BusinessItem> businessInfo;

    @SerializedName("delete_info")
    public List<DeleteRenderInfo> deleteRenderInfos;

    @SerializedName("reback_params")
    public Map<String, String> rebackParams;

    @SerializedName("style_info")
    public Map<String, StyleItem> styleInfo;

    @SerializedName("render_info")
    public List<UpdateRenderInfo> updateRenderInfos;

    @SerializedName("update_strategy")
    public String updateStrategy;

    public static final class Companion {
    }

    public final Map<String, BusinessItem> getBusinessInfo() {
        return this.businessInfo;
    }

    public final List<DeleteRenderInfo> getDeleteRenderInfos() {
        return this.deleteRenderInfos;
    }

    public final Map<String, String> getRebackParams() {
        return this.rebackParams;
    }

    public final Map<String, StyleItem> getStyleInfo() {
        return this.styleInfo;
    }

    public final List<UpdateRenderInfo> getUpdateRenderInfos() {
        return this.updateRenderInfos;
    }

    public final String getUpdateStrategy() {
        return this.updateStrategy;
    }

    public final void setBusinessInfo(Map<String, BusinessItem> map) {
        this.businessInfo = map;
    }

    public final void setDeleteRenderInfos(List<DeleteRenderInfo> list) {
        this.deleteRenderInfos = list;
    }

    public final void setRebackParams(Map<String, String> map) {
        this.rebackParams = map;
    }

    public final void setStyleInfo(Map<String, StyleItem> map) {
        this.styleInfo = map;
    }

    public final void setUpdateRenderInfos(List<UpdateRenderInfo> list) {
        this.updateRenderInfos = list;
    }

    public final void setUpdateStrategy(String str) {
        this.updateStrategy = str;
    }
}
