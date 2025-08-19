package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MultiDeleteCommentResp extends BaseCommentResponse {

    @SerializedName("block_result")
    public final List<MultiBlockResult> blockResult;

    @SerializedName("control_comment_check")
    public final Boolean controlCommentCheck;

    @SerializedName("delete_result")
    public final List<MultiDeleteResult> deleteResult;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiDeleteCommentResp)) {
            return false;
        }
        MultiDeleteCommentResp multiDeleteCommentResp = (MultiDeleteCommentResp) obj;
        return Intrinsics.areEqual(this.deleteResult, multiDeleteCommentResp.deleteResult) && Intrinsics.areEqual(this.blockResult, multiDeleteCommentResp.blockResult) && Intrinsics.areEqual(this.controlCommentCheck, multiDeleteCommentResp.controlCommentCheck);
    }

    public final int hashCode() {
        List<MultiDeleteResult> list = this.deleteResult;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<MultiBlockResult> list2 = this.blockResult;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.controlCommentCheck;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiDeleteCommentResp(deleteResult=");
        sb.append(this.deleteResult);
        sb.append(", blockResult=");
        sb.append(this.blockResult);
        sb.append(", controlCommentCheck=");
        sb.append(this.controlCommentCheck);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MultiBlockResult> LJJLIIIJLLLLLLLZ() {
        return this.blockResult;
    }

    public final Boolean LJJLIIJ() {
        return this.controlCommentCheck;
    }

    public final List<MultiDeleteResult> LJJLJ() {
        return this.deleteResult;
    }

    public MultiDeleteCommentResp() {
        this(null, null, null);
    }

    public MultiDeleteCommentResp(List<MultiDeleteResult> list, List<MultiBlockResult> list2, Boolean bool) {
        this.deleteResult = list;
        this.blockResult = list2;
        this.controlCommentCheck = bool;
    }
}
