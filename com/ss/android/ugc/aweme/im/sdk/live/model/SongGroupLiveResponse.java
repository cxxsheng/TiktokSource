package com.ss.android.ugc.aweme.im.sdk.live.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SongGroupLiveResponse extends BaseResponse {

    @SerializedName("data")
    public final LiveGroupInfo data;

    public final SongGroupLiveResponse copy(LiveGroupInfo liveGroupInfo) {
        return new SongGroupLiveResponse(liveGroupInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SongGroupLiveResponse) && Intrinsics.areEqual(this.data, ((SongGroupLiveResponse) obj).data);
    }

    public int hashCode() {
        LiveGroupInfo liveGroupInfo = this.data;
        if (liveGroupInfo == null) {
            return 0;
        }
        return liveGroupInfo.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SongGroupLiveResponse(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LiveGroupInfo getData() {
        return this.data;
    }

    public SongGroupLiveResponse() {
        this(null);
    }

    public SongGroupLiveResponse(LiveGroupInfo liveGroupInfo) {
        this.data = liveGroupInfo;
    }
}
