package com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes48.dex */
public final class ECMarketingImageModel extends ECMarketingCommonModel {

    @SerializedName("biz_tag")
    public final String bizTag;

    @SerializedName("scene_tag")
    public final String sceneTag;

    public final String getBizTag() {
        return this.bizTag;
    }

    public final String getSceneTag() {
        return this.sceneTag;
    }
}
