package com.ss.android.ugc.aweme.emoji.aiemoji.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FaceImageUploadResponse extends BaseResponse {

    @SerializedName("upload_status")
    public final Integer a;

    @SerializedName("task_ids")
    public final List<String> b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceImageUploadResponse)) {
            return false;
        }
        FaceImageUploadResponse faceImageUploadResponse = (FaceImageUploadResponse) obj;
        return Intrinsics.areEqual(this.a, faceImageUploadResponse.a) && Intrinsics.areEqual(this.b, faceImageUploadResponse.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<String> list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FaceImageUploadResponse(uploadStatus=");
        sb.append(this.a);
        sb.append(", taskIds=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LJJLIIIJLJLI() {
        return this.b;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public FaceImageUploadResponse(Integer num, List<String> list) {
        this.a = num;
        this.b = list;
    }
}
