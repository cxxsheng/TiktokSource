package com.bytedance.android.shopping.store.home.entity;

import X.C600670NaQ;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECShopBrandHeaderModule implements Serializable {

    @SerializedName("cover_info")
    public final ECUrlModel coverInfo;

    @SerializedName("is_anchored")
    public final boolean isAnchored;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("live_info")
    public final C600670NaQ liveInfo;

    @SerializedName("main_title")
    public final String mainTitle;

    @SerializedName("main_title_icon")
    public final ECUrlModel mainTitleIcon;

    @SerializedName("module_type")
    public final int moduleType = -1;

    @SerializedName("sub_title")
    public final String subTitle;

    public final ECUrlModel getCoverInfo() {
        return this.coverInfo;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final C600670NaQ getLiveInfo() {
        return this.liveInfo;
    }

    public final String getMainTitle() {
        return this.mainTitle;
    }

    public final ECUrlModel getMainTitleIcon() {
        return this.mainTitleIcon;
    }

    public final int getModuleType() {
        return this.moduleType;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final boolean isAnchored() {
        return this.isAnchored;
    }
}
