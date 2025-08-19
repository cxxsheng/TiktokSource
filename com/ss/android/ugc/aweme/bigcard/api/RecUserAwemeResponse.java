package com.ss.android.ugc.aweme.bigcard.api;

import X.C407420FrV;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RecUserAwemeResponse extends BaseResponse {

    @SerializedName("user_extra_list")
    public final List<C407420FrV> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RecUserAwemeResponse) && Intrinsics.areEqual(this.a, ((RecUserAwemeResponse) obj).a);
    }

    public final int hashCode() {
        List<C407420FrV> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecUserAwemeResponse(userExtraList=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C407420FrV> LJJLIIIJLJLI() {
        return this.a;
    }

    public RecUserAwemeResponse() {
        this(null);
    }

    public RecUserAwemeResponse(List<C407420FrV> list) {
        this.a = list;
    }
}
