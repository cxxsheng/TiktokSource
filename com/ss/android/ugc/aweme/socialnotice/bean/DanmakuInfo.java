package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class DanmakuInfo implements Serializable {

    @SerializedName("danmaku_id")
    public String danmakuId;

    @SerializedName("offset")
    public long danmakuOffset;

    @SerializedName("status")
    public int danmakuStatus;

    public final String getDanmakuId() {
        return this.danmakuId;
    }

    public final long getDanmakuOffset() {
        return this.danmakuOffset;
    }

    public final int getDanmakuStatus() {
        return this.danmakuStatus;
    }

    public final void setDanmakuId(String str) {
        this.danmakuId = str;
    }

    public final void setDanmakuOffset(long j) {
        this.danmakuOffset = j;
    }

    public final void setDanmakuStatus(int i) {
        this.danmakuStatus = i;
    }
}
