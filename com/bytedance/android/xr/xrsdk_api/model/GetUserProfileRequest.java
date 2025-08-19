package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GetUserProfileRequest {
    public final String session_id;

    public final GetUserProfileRequest copy(String str) {
        return new GetUserProfileRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GetUserProfileRequest) && Intrinsics.areEqual(this.session_id, ((GetUserProfileRequest) obj).session_id);
    }

    public int hashCode() {
        String str = this.session_id;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetUserProfileRequest(session_id=");
        sb.append(this.session_id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSession_id() {
        return this.session_id;
    }

    public GetUserProfileRequest() {
        this("");
    }

    public GetUserProfileRequest(String str) {
        this.session_id = str;
    }
}
