package com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UploadResponse extends BaseResponse {

    @SerializedName("data")
    public final List<MsgResult> uploadResult;

    public final UploadResponse copy(List<MsgResult> list) {
        return new UploadResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UploadResponse) && Intrinsics.areEqual(this.uploadResult, ((UploadResponse) obj).uploadResult);
    }

    public int hashCode() {
        List<MsgResult> list = this.uploadResult;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadResponse(uploadResult=");
        sb.append(this.uploadResult);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MsgResult> getUploadResult() {
        return this.uploadResult;
    }

    public UploadResponse() {
        this(null);
    }

    public UploadResponse(List<MsgResult> list) {
        this.uploadResult = list;
    }
}
