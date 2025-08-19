package com.ss.android.ugc.aweme.game;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GameDebugResponse extends BaseResponse {

    @SerializedName("data")
    public final DebugInfo a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GameDebugResponse) && Intrinsics.areEqual(this.a, ((GameDebugResponse) obj).a);
    }

    public final int hashCode() {
        DebugInfo debugInfo = this.a;
        if (debugInfo == null) {
            return 0;
        }
        return debugInfo.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDebugResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public GameDebugResponse() {
        this(null);
    }

    public GameDebugResponse(DebugInfo debugInfo) {
        this.a = debugInfo;
    }
}
