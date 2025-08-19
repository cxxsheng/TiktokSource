package com.ss.android.ugc.aweme.following.reminder.bean;

import X.C029C;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LivePushStatusUpdateResp extends BaseResponse {

    @SerializedName("data")
    public final C029C a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LivePushStatusUpdateResp) && Intrinsics.areEqual(this.a, ((LivePushStatusUpdateResp) obj).a);
    }

    public final int hashCode() {
        C029C c029c = this.a;
        if (c029c == null) {
            return 0;
        }
        return c029c.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePushStatusUpdateResp(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C029C LJJLIIIJLJLI() {
        return this.a;
    }

    public LivePushStatusUpdateResp() {
        this(null);
    }

    public LivePushStatusUpdateResp(C029C c029c) {
        this.a = c029c;
    }
}
