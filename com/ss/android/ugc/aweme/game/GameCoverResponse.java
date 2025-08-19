package com.ss.android.ugc.aweme.game;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GameCoverResponse extends BaseResponse {

    @SerializedName("data")
    public final DataInfo a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GameCoverResponse) && Intrinsics.areEqual(this.a, ((GameCoverResponse) obj).a);
    }

    public final int hashCode() {
        DataInfo dataInfo = this.a;
        if (dataInfo == null) {
            return 0;
        }
        return dataInfo.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCoverResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public GameCoverResponse() {
        this(null);
    }

    public GameCoverResponse(DataInfo dataInfo) {
        this.a = dataInfo;
    }
}
