package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes46.dex */
public final class VideoDoubleFeedResponse extends CommerceBaseResponse {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra extra;

    @SerializedName("page")
    public final PageStruct page;

    @SerializedName("penetrate_data")
    public final String penetrateData;

    @SerializedName("card_infos")
    public final List<CommonCard> doubleFeedCardList = new ArrayList();

    @SerializedName("dislike_info")
    public final List<DislikeTypeStruct> dislikeTypeList = new ArrayList();

    public final List<DislikeTypeStruct> getDislikeTypeList() {
        return this.dislikeTypeList;
    }

    public final List<CommonCard> getDoubleFeedCardList() {
        return this.doubleFeedCardList;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final PageStruct getPage() {
        return this.page;
    }

    public final String getPenetrateData() {
        return this.penetrateData;
    }
}
