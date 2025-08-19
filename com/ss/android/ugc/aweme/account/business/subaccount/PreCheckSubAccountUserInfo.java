package com.ss.android.ugc.aweme.account.business.subaccount;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PreCheckSubAccountUserInfo extends BaseResponse {

    @SerializedName("block_result")
    public final Map<String, String> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PreCheckSubAccountUserInfo) && Intrinsics.areEqual(this.a, ((PreCheckSubAccountUserInfo) obj).a);
    }

    public final int hashCode() {
        Map<String, String> map = this.a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreCheckSubAccountUserInfo(block_result=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LJJLIIIJLJLI() {
        return this.a;
    }

    public PreCheckSubAccountUserInfo() {
        this(null);
    }

    public PreCheckSubAccountUserInfo(Map<String, String> map) {
        this.a = map;
    }
}
