package com.ss.android.ugc.aweme.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AlgorithmReportData {

    @SerializedName("switch")
    public final boolean open;

    @SerializedName("subTitle")
    public final String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final AlgorithmReportData copy(boolean z, String str, String str2) {
        return new AlgorithmReportData(z, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlgorithmReportData)) {
            return false;
        }
        AlgorithmReportData algorithmReportData = (AlgorithmReportData) obj;
        return this.open == algorithmReportData.open && Intrinsics.areEqual(this.title, algorithmReportData.title) && Intrinsics.areEqual(this.subTitle, algorithmReportData.subTitle);
    }

    public int hashCode() {
        int i = (this.open ? 1231 : 1237) * 31;
        String str = this.title;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlgorithmReportData(open=");
        sb.append(this.open);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public AlgorithmReportData() {
        this(true, "", "");
    }

    public AlgorithmReportData(boolean z, String str, String str2) {
        this.open = z;
        this.title = str;
        this.subTitle = str2;
    }
}
