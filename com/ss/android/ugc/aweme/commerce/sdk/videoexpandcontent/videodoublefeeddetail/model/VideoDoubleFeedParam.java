package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model;

import X.C1EE4;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class VideoDoubleFeedParam implements Serializable {
    public static final C1EE4 Companion = new Object() { // from class: X.1EE4
    };
    public final String authorId;
    public final String awemeId;
    public final int cardReform;
    public final String enterFrom;
    public final String entranceInfo;
    public final String labelName;
    public String mCurMonitorId;
    public final int parentEntrance;

    public final VideoDoubleFeedParam copy(String mCurMonitorId, String str, String str2, String str3, int i, int i2, String str4, String str5) {
        Intrinsics.checkNotNullParameter(mCurMonitorId, "mCurMonitorId");
        return new VideoDoubleFeedParam(mCurMonitorId, str, str2, str3, i, i2, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoDoubleFeedParam)) {
            return false;
        }
        VideoDoubleFeedParam videoDoubleFeedParam = (VideoDoubleFeedParam) obj;
        return Intrinsics.areEqual(this.mCurMonitorId, videoDoubleFeedParam.mCurMonitorId) && Intrinsics.areEqual(this.awemeId, videoDoubleFeedParam.awemeId) && Intrinsics.areEqual(this.enterFrom, videoDoubleFeedParam.enterFrom) && Intrinsics.areEqual(this.authorId, videoDoubleFeedParam.authorId) && this.cardReform == videoDoubleFeedParam.cardReform && this.parentEntrance == videoDoubleFeedParam.parentEntrance && Intrinsics.areEqual(this.labelName, videoDoubleFeedParam.labelName) && Intrinsics.areEqual(this.entranceInfo, videoDoubleFeedParam.entranceInfo);
    }

    public int hashCode() {
        int iHashCode = this.mCurMonitorId.hashCode() * 31;
        String str = this.awemeId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enterFrom;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authorId;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.cardReform) * 31) + this.parentEntrance) * 31;
        String str4 = this.labelName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.entranceInfo;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoDoubleFeedParam(mCurMonitorId=");
        sb.append(this.mCurMonitorId);
        sb.append(", awemeId=");
        sb.append(this.awemeId);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", authorId=");
        sb.append(this.authorId);
        sb.append(", cardReform=");
        sb.append(this.cardReform);
        sb.append(", parentEntrance=");
        sb.append(this.parentEntrance);
        sb.append(", labelName=");
        sb.append(this.labelName);
        sb.append(", entranceInfo=");
        sb.append(this.entranceInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final int getCardReform() {
        return this.cardReform;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getLabelName() {
        return this.labelName;
    }

    public final String getMCurMonitorId() {
        return this.mCurMonitorId;
    }

    public final int getParentEntrance() {
        return this.parentEntrance;
    }

    public VideoDoubleFeedParam() {
        this("", null, null, null, 0, 0, null, null);
    }

    public final void setMCurMonitorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mCurMonitorId = str;
    }

    public VideoDoubleFeedParam(String mCurMonitorId, String str, String str2, String str3, int i, int i2, String str4, String str5) {
        Intrinsics.checkNotNullParameter(mCurMonitorId, "mCurMonitorId");
        this.mCurMonitorId = mCurMonitorId;
        this.awemeId = str;
        this.enterFrom = str2;
        this.authorId = str3;
        this.cardReform = i;
        this.parentEntrance = i2;
        this.labelName = str4;
        this.entranceInfo = str5;
    }
}
