package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PoiFTaskResponse extends BaseResponse implements Serializable {

    @SerializedName("has_more")
    public final int hasMore;

    @SerializedName("task_detail")
    public final PoiFPlanTaskStruct taskStatus;

    public final PoiFTaskResponse copy(int i, PoiFPlanTaskStruct poiFPlanTaskStruct) {
        return new PoiFTaskResponse(i, poiFPlanTaskStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiFTaskResponse)) {
            return false;
        }
        PoiFTaskResponse poiFTaskResponse = (PoiFTaskResponse) obj;
        return this.hasMore == poiFTaskResponse.hasMore && Intrinsics.areEqual(this.taskStatus, poiFTaskResponse.taskStatus);
    }

    public int hashCode() {
        int i = this.hasMore * 31;
        PoiFPlanTaskStruct poiFPlanTaskStruct = this.taskStatus;
        return i + (poiFPlanTaskStruct == null ? 0 : poiFPlanTaskStruct.hashCode());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFTaskResponse(hasMore=");
        sb.append(this.hasMore);
        sb.append(", taskStatus=");
        sb.append(this.taskStatus);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final PoiFPlanTaskStruct getTaskStatus() {
        return this.taskStatus;
    }

    public PoiFTaskResponse() {
        this(0, null);
    }

    public PoiFTaskResponse(int i, PoiFPlanTaskStruct poiFPlanTaskStruct) {
        this.hasMore = i;
        this.taskStatus = poiFPlanTaskStruct;
    }
}
