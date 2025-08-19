package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import X.C416870GGc;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationQueueTaskResponse extends BaseResponse {

    @SerializedName("generation_list")
    public final List<C416870GGc> a;

    @SerializedName("data_list")
    public final List<AigcGenerationStruct> b;

    @SerializedName("task_list")
    public final List<AigcProcessTaskInfoResponse> c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationQueueTaskResponse)) {
            return false;
        }
        AICreationQueueTaskResponse aICreationQueueTaskResponse = (AICreationQueueTaskResponse) obj;
        return Intrinsics.areEqual(this.a, aICreationQueueTaskResponse.a) && Intrinsics.areEqual(this.b, aICreationQueueTaskResponse.b) && Intrinsics.areEqual(this.c, aICreationQueueTaskResponse.c);
    }

    public final int hashCode() {
        List<C416870GGc> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<AigcGenerationStruct> list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<AigcProcessTaskInfoResponse> list3 = this.c;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationQueueTaskResponse(generationList=");
        sb.append(this.a);
        sb.append(", dataList=");
        sb.append(this.b);
        sb.append(", taskList=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AigcGenerationStruct> LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<C416870GGc> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final List<AigcProcessTaskInfoResponse> LJJLIIJ() {
        return this.c;
    }

    public AICreationQueueTaskResponse() {
        this(null, null, null);
    }

    public AICreationQueueTaskResponse(List<C416870GGc> list, List<AigcGenerationStruct> list2, List<AigcProcessTaskInfoResponse> list3) {
        this.a = list;
        this.b = list2;
        this.c = list3;
    }

    public AICreationQueueTaskResponse(Integer num, String str, List<C416870GGc> list, List<AigcGenerationStruct> list2, List<AigcProcessTaskInfoResponse> list3) {
        this(list, list2, list3);
    }
}
