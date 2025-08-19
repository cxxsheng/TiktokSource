package com.ss.android.ugc.aweme.account.business.accountmanager;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SocialSettingsQueryData extends BaseResponse {

    @SerializedName("result")
    public final String a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SocialSettingsQueryData) && Intrinsics.areEqual(this.a, ((SocialSettingsQueryData) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialSettingsQueryData(result=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.a;
    }

    public SocialSettingsQueryData() {
        this(null);
    }

    public SocialSettingsQueryData(String str) {
        this.a = str;
    }
}
