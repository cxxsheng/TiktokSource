package com.bytedance.android.shopping.anchorv3.guessulike.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class GULFeedbackDislikeReq implements Serializable {
    public final String creativeId;
    public final String dislikeAdType;
    public final String dislikeId;
    public final String dislikeName;
    public final String enterMethod;
    public final Integer feedbackType;
    public final String logExtra;

    public final GULFeedbackDislikeReq copy(String str, String str2, String str3, String str4, String str5, String str6, Integer num) {
        return new GULFeedbackDislikeReq(str, str2, str3, str4, str5, str6, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GULFeedbackDislikeReq)) {
            return false;
        }
        GULFeedbackDislikeReq gULFeedbackDislikeReq = (GULFeedbackDislikeReq) obj;
        return Intrinsics.areEqual(this.creativeId, gULFeedbackDislikeReq.creativeId) && Intrinsics.areEqual(this.dislikeId, gULFeedbackDislikeReq.dislikeId) && Intrinsics.areEqual(this.dislikeName, gULFeedbackDislikeReq.dislikeName) && Intrinsics.areEqual(this.logExtra, gULFeedbackDislikeReq.logExtra) && Intrinsics.areEqual(this.enterMethod, gULFeedbackDislikeReq.enterMethod) && Intrinsics.areEqual(this.dislikeAdType, gULFeedbackDislikeReq.dislikeAdType) && Intrinsics.areEqual(this.feedbackType, gULFeedbackDislikeReq.feedbackType);
    }

    public int hashCode() {
        String str = this.creativeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dislikeId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dislikeName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.logExtra;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.enterMethod;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.dislikeAdType;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.feedbackType;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GULFeedbackDislikeReq(creativeId=");
        sb.append(this.creativeId);
        sb.append(", dislikeId=");
        sb.append(this.dislikeId);
        sb.append(", dislikeName=");
        sb.append(this.dislikeName);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", dislikeAdType=");
        sb.append(this.dislikeAdType);
        sb.append(", feedbackType=");
        sb.append(this.feedbackType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getDislikeAdType() {
        return this.dislikeAdType;
    }

    public final String getDislikeId() {
        return this.dislikeId;
    }

    public final String getDislikeName() {
        return this.dislikeName;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Integer getFeedbackType() {
        return this.feedbackType;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public GULFeedbackDislikeReq() {
        this(null, null, null, null, null, null, null);
    }

    public GULFeedbackDislikeReq(String str, String str2, String str3, String str4, String str5, String str6, Integer num) {
        this.creativeId = str;
        this.dislikeId = str2;
        this.dislikeName = str3;
        this.logExtra = str4;
        this.enterMethod = str5;
        this.dislikeAdType = str6;
        this.feedbackType = num;
    }
}
