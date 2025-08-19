package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class EffectGameResponse extends BaseResponse implements Serializable {

    @SerializedName("played")
    public List<EffectGame> recentEffectList;

    @SerializedName("recommend")
    public List<EffectGame> recommendEffectList;

    public final List<EffectGame> getRecentEffectList() {
        return this.recentEffectList;
    }

    public final List<EffectGame> getRecommendEffectList() {
        return this.recommendEffectList;
    }

    public final void setRecentEffectList(List<EffectGame> list) {
        this.recentEffectList = list;
    }

    public final void setRecommendEffectList(List<EffectGame> list) {
        this.recommendEffectList = list;
    }
}
