package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import X.C527780Kg9;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class GroupPFPBatchResponse extends BaseResponse {

    @SerializedName("pfp_batch_status")
    public final List<C527780Kg9> a;

    @SerializedName("global_version")
    public final long b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupPFPBatchResponse)) {
            return false;
        }
        GroupPFPBatchResponse groupPFPBatchResponse = (GroupPFPBatchResponse) obj;
        return Intrinsics.areEqual(this.a, groupPFPBatchResponse.a) && this.b == groupPFPBatchResponse.b;
    }

    public final int hashCode() {
        List<C527780Kg9> list = this.a;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.b;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupPFPBatchResponse(pfpBatchStatus=");
        sb.append(this.a);
        sb.append(", globalVersion=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<C527780Kg9> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public GroupPFPBatchResponse() {
        this(CollectionsKt__CollectionsKt.emptyList(), 0L);
    }

    public GroupPFPBatchResponse(List<C527780Kg9> list, long j) {
        this.a = list;
        this.b = j;
    }
}
