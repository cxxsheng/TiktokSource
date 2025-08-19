package com.ss.android.ugc.aweme.feed.danmaku.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class SendDanmakuResp extends BaseDanmakuResp {

    @SerializedName("danmaku_id")
    public String danmaKuId;

    public final String getDanmaKuId() {
        return this.danmaKuId;
    }

    public final void setDanmaKuId(String str) {
        this.danmaKuId = str;
    }
}
