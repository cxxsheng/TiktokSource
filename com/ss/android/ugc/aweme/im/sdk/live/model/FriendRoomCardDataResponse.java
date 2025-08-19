package com.ss.android.ugc.aweme.im.sdk.live.model;

import X.AnonymousClass0242;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FriendRoomCardDataResponse extends BaseResponse {

    @SerializedName("data")
    public final AnonymousClass0242 a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FriendRoomCardDataResponse) && Intrinsics.areEqual(this.a, ((FriendRoomCardDataResponse) obj).a);
    }

    public final int hashCode() {
        AnonymousClass0242 anonymousClass0242 = this.a;
        if (anonymousClass0242 == null) {
            return 0;
        }
        return anonymousClass0242.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendRoomCardDataResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnonymousClass0242 LJJLIIIJLJLI() {
        return this.a;
    }

    public FriendRoomCardDataResponse() {
        this(null);
    }

    public FriendRoomCardDataResponse(AnonymousClass0242 anonymousClass0242) {
        this.a = anonymousClass0242;
    }
}
