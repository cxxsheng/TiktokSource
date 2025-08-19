package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ClipMappingResponse extends BaseResponse {

    @SerializedName("mapping_media")
    public final Map<Long, NetMedia> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClipMappingResponse) && Intrinsics.areEqual(this.a, ((ClipMappingResponse) obj).a);
    }

    public final int hashCode() {
        Map<Long, NetMedia> map = this.a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClipMappingResponse(mediaList=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Long, NetMedia> LJJLIIIJLJLI() {
        return this.a;
    }

    public ClipMappingResponse(Map<Long, NetMedia> map) {
        this.a = map;
    }
}
