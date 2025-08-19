package com.ss.android.ugc.aweme.task.tribute.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PayTributeTipConf {

    @SerializedName("bg_color")
    public final List<String> bgColor;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("tip_duration")
    public final int tipDuration;

    @SerializedName("tip_enable")
    public final boolean tipEnable;

    @SerializedName("tip_size")
    public final String tipSize;

    public final PayTributeTipConf copy(boolean z, List<String> list, int i, String str, String str2, String str3) {
        return new PayTributeTipConf(z, list, i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayTributeTipConf)) {
            return false;
        }
        PayTributeTipConf payTributeTipConf = (PayTributeTipConf) obj;
        return this.tipEnable == payTributeTipConf.tipEnable && Intrinsics.areEqual(this.bgColor, payTributeTipConf.bgColor) && this.tipDuration == payTributeTipConf.tipDuration && Intrinsics.areEqual(this.textColor, payTributeTipConf.textColor) && Intrinsics.areEqual(this.content, payTributeTipConf.content) && Intrinsics.areEqual(this.tipSize, payTributeTipConf.tipSize);
    }

    public int hashCode() {
        int i = (this.tipEnable ? 1231 : 1237) * 31;
        List<String> list = this.bgColor;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + this.tipDuration) * 31;
        String str = this.textColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.content;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tipSize;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PayTributeTipConf(tipEnable=");
        sb.append(this.tipEnable);
        sb.append(", bgColor=");
        sb.append(this.bgColor);
        sb.append(", tipDuration=");
        sb.append(this.tipDuration);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", tipSize=");
        sb.append(this.tipSize);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getBgColor() {
        return this.bgColor;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final int getTipDuration() {
        return this.tipDuration;
    }

    public final boolean getTipEnable() {
        return this.tipEnable;
    }

    public final String getTipSize() {
        return this.tipSize;
    }

    public PayTributeTipConf() {
        this(false, null, 0, null, null, null);
    }

    public PayTributeTipConf(boolean z, List<String> list, int i, String str, String str2, String str3) {
        this.tipEnable = z;
        this.bgColor = list;
        this.tipDuration = i;
        this.textColor = str;
        this.content = str2;
        this.tipSize = str3;
    }
}
