package com.ss.android.ugc.aweme.comment.presenter;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CommentReviewAccelerateResp extends BaseResponse {

    @SerializedName("review_text")
    public final String a;

    @SerializedName("popup_result_title")
    public final String b;

    @SerializedName("popup_result_desc")
    public final String c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentReviewAccelerateResp)) {
            return false;
        }
        CommentReviewAccelerateResp commentReviewAccelerateResp = (CommentReviewAccelerateResp) obj;
        return Intrinsics.areEqual(this.a, commentReviewAccelerateResp.a) && Intrinsics.areEqual(this.b, commentReviewAccelerateResp.b) && Intrinsics.areEqual(this.c, commentReviewAccelerateResp.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentReviewAccelerateResp(reviewText=");
        sb.append(this.a);
        sb.append(", dialogTitle=");
        sb.append(this.b);
        sb.append(", dialogMessage=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CommentReviewAccelerateResp() {
        this("", "", "");
    }

    public CommentReviewAccelerateResp(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
