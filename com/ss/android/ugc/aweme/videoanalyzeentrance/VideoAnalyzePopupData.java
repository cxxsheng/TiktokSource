package com.ss.android.ugc.aweme.videoanalyzeentrance;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class VideoAnalyzePopupData implements Serializable {
    public String bizData;
    public String bizLogExtra;
    public Integer diagnoseType;
    public String from;
    public long playUvCount;
    public Integer popupType;
    public String schema;
    public String tabDesc;

    public final VideoAnalyzePopupData copy(String from, long j, String str, String str2, String str3, String str4, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new VideoAnalyzePopupData(from, j, str, str2, str3, str4, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoAnalyzePopupData)) {
            return false;
        }
        VideoAnalyzePopupData videoAnalyzePopupData = (VideoAnalyzePopupData) obj;
        return Intrinsics.areEqual(this.from, videoAnalyzePopupData.from) && this.playUvCount == videoAnalyzePopupData.playUvCount && Intrinsics.areEqual(this.tabDesc, videoAnalyzePopupData.tabDesc) && Intrinsics.areEqual(this.schema, videoAnalyzePopupData.schema) && Intrinsics.areEqual(this.bizData, videoAnalyzePopupData.bizData) && Intrinsics.areEqual(this.bizLogExtra, videoAnalyzePopupData.bizLogExtra) && Intrinsics.areEqual(this.popupType, videoAnalyzePopupData.popupType) && Intrinsics.areEqual(this.diagnoseType, videoAnalyzePopupData.diagnoseType);
    }

    public int hashCode() {
        int iHashCode = this.from.hashCode() * 31;
        long j = this.playUvCount;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.tabDesc;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.schema;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bizData;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bizLogExtra;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.popupType;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.diagnoseType;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoAnalyzePopupData(from=");
        sb.append(this.from);
        sb.append(", playUvCount=");
        sb.append(this.playUvCount);
        sb.append(", tabDesc=");
        sb.append(this.tabDesc);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", bizData=");
        sb.append(this.bizData);
        sb.append(", bizLogExtra=");
        sb.append(this.bizLogExtra);
        sb.append(", popupType=");
        sb.append(this.popupType);
        sb.append(", diagnoseType=");
        sb.append(this.diagnoseType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBizData() {
        return this.bizData;
    }

    public final String getBizLogExtra() {
        return this.bizLogExtra;
    }

    public final Integer getDiagnoseType() {
        return this.diagnoseType;
    }

    public final String getFrom() {
        return this.from;
    }

    public final long getPlayUvCount() {
        return this.playUvCount;
    }

    public final Integer getPopupType() {
        return this.popupType;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTabDesc() {
        return this.tabDesc;
    }

    public VideoAnalyzePopupData() {
        this("", 0L, null, null, null, null, -1, -1);
    }

    public final void setBizData(String str) {
        this.bizData = str;
    }

    public final void setBizLogExtra(String str) {
        this.bizLogExtra = str;
    }

    public final void setDiagnoseType(Integer num) {
        this.diagnoseType = num;
    }

    public final void setPlayUvCount(long j) {
        this.playUvCount = j;
    }

    public final void setPopupType(Integer num) {
        this.popupType = num;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTabDesc(String str) {
        this.tabDesc = str;
    }

    public final void setFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.from = str;
    }

    public VideoAnalyzePopupData(String from, long j, String str, String str2, String str3, String str4, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.from = from;
        this.playUvCount = j;
        this.tabDesc = str;
        this.schema = str2;
        this.bizData = str3;
        this.bizLogExtra = str4;
        this.popupType = num;
        this.diagnoseType = num2;
    }
}
