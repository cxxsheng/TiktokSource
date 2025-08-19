package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AutoCloseConfig implements Serializable {

    @SerializedName("countdown_double_pre")
    public final String countdownDoublePre;

    @SerializedName("countdown_double_suf")
    public final String countdownDoubleSuf;

    @SerializedName("countdown_num")
    public final int countdownNum;

    @SerializedName("countdown_single_pre")
    public final String countdownSinglePre;

    @SerializedName("countdown_single_suf")
    public final String countdownSingleSuf;

    @SerializedName("enlarge_close_height")
    public final int enlargeCloseHeight;

    @SerializedName("show_countdown")
    public final boolean showCountdown;

    public final AutoCloseConfig copy(int i, boolean z, String str, String str2, String str3, String str4, int i2) {
        return new AutoCloseConfig(i, z, str, str2, str3, str4, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutoCloseConfig)) {
            return false;
        }
        AutoCloseConfig autoCloseConfig = (AutoCloseConfig) obj;
        return this.enlargeCloseHeight == autoCloseConfig.enlargeCloseHeight && this.showCountdown == autoCloseConfig.showCountdown && Intrinsics.areEqual(this.countdownSinglePre, autoCloseConfig.countdownSinglePre) && Intrinsics.areEqual(this.countdownSingleSuf, autoCloseConfig.countdownSingleSuf) && Intrinsics.areEqual(this.countdownDoublePre, autoCloseConfig.countdownDoublePre) && Intrinsics.areEqual(this.countdownDoubleSuf, autoCloseConfig.countdownDoubleSuf) && this.countdownNum == autoCloseConfig.countdownNum;
    }

    public int hashCode() {
        int i = ((this.enlargeCloseHeight * 31) + (this.showCountdown ? 1231 : 1237)) * 31;
        String str = this.countdownSinglePre;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.countdownSingleSuf;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.countdownDoublePre;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.countdownDoubleSuf;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.countdownNum;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoCloseConfig(enlargeCloseHeight=");
        sb.append(this.enlargeCloseHeight);
        sb.append(", showCountdown=");
        sb.append(this.showCountdown);
        sb.append(", countdownSinglePre=");
        sb.append(this.countdownSinglePre);
        sb.append(", countdownSingleSuf=");
        sb.append(this.countdownSingleSuf);
        sb.append(", countdownDoublePre=");
        sb.append(this.countdownDoublePre);
        sb.append(", countdownDoubleSuf=");
        sb.append(this.countdownDoubleSuf);
        sb.append(", countdownNum=");
        sb.append(this.countdownNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCountdownDoublePre() {
        return this.countdownDoublePre;
    }

    public final String getCountdownDoubleSuf() {
        return this.countdownDoubleSuf;
    }

    public final int getCountdownNum() {
        return this.countdownNum;
    }

    public final String getCountdownSinglePre() {
        return this.countdownSinglePre;
    }

    public final String getCountdownSingleSuf() {
        return this.countdownSingleSuf;
    }

    public final int getEnlargeCloseHeight() {
        return this.enlargeCloseHeight;
    }

    public final boolean getShowCountdown() {
        return this.showCountdown;
    }

    public AutoCloseConfig() {
        this(0, false, null, null, null, null, 0);
    }

    public AutoCloseConfig(int i, boolean z, String str, String str2, String str3, String str4, int i2) {
        this.enlargeCloseHeight = i;
        this.showCountdown = z;
        this.countdownSinglePre = str;
        this.countdownSingleSuf = str2;
        this.countdownDoublePre = str3;
        this.countdownDoubleSuf = str4;
        this.countdownNum = i2;
    }
}
