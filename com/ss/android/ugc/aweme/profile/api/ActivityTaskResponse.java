package com.ss.android.ugc.aweme.profile.api;

import X.C02SK;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ActivityTaskResponse extends BaseResponse {

    @SerializedName("tasks")
    public final List<C02SK> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ActivityTaskResponse) && Intrinsics.areEqual(this.a, ((ActivityTaskResponse) obj).a);
    }

    public final int hashCode() {
        List<C02SK> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityTaskResponse(tasks=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C02SK> LJJLIIIJLJLI() {
        return this.a;
    }

    public ActivityTaskResponse() {
        this(null);
    }

    public ActivityTaskResponse(List<C02SK> list) {
        this.a = list;
    }
}
