package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class VideoRedPacketConfig implements Serializable {

    @SerializedName("video_redpacket_btn_text")
    public final String btnText;

    @SerializedName("amount_max_limit")
    public final int limitMaxAmount;

    @SerializedName("count_max_limit")
    public final int limitMaxCount;

    @SerializedName("count_min_limit")
    public final int limitMinCount;

    public final VideoRedPacketConfig copy(int i, int i2, int i3, String str) {
        return new VideoRedPacketConfig(i, i2, i3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoRedPacketConfig)) {
            return false;
        }
        VideoRedPacketConfig videoRedPacketConfig = (VideoRedPacketConfig) obj;
        return this.limitMaxCount == videoRedPacketConfig.limitMaxCount && this.limitMinCount == videoRedPacketConfig.limitMinCount && this.limitMaxAmount == videoRedPacketConfig.limitMaxAmount && Intrinsics.areEqual(this.btnText, videoRedPacketConfig.btnText);
    }

    public int hashCode() {
        int i = ((((this.limitMaxCount * 31) + this.limitMinCount) * 31) + this.limitMaxAmount) * 31;
        String str = this.btnText;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoRedPacketConfig(limitMaxCount=");
        sb.append(this.limitMaxCount);
        sb.append(", limitMinCount=");
        sb.append(this.limitMinCount);
        sb.append(", limitMaxAmount=");
        sb.append(this.limitMaxAmount);
        sb.append(", btnText=");
        sb.append(this.btnText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final int getLimitMaxAmount() {
        return this.limitMaxAmount;
    }

    public final int getLimitMaxCount() {
        return this.limitMaxCount;
    }

    public final int getLimitMinCount() {
        return this.limitMinCount;
    }

    public VideoRedPacketConfig() {
        this(20000, 20, 50000, null);
    }

    public VideoRedPacketConfig(int i, int i2, int i3, String str) {
        this.limitMaxCount = i;
        this.limitMinCount = i2;
        this.limitMaxAmount = i3;
        this.btnText = str;
    }
}
