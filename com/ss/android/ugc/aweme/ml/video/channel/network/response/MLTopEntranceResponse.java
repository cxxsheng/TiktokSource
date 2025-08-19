package com.ss.android.ugc.aweme.ml.video.channel.network.response;

import X.C550100Lb3;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MLTopEntranceResponse extends BaseResponse {

    @SerializedName("diamond_config_list")
    public final List<C550100Lb3> scene;

    public final MLTopEntranceResponse copy(List<C550100Lb3> list) {
        return new MLTopEntranceResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MLTopEntranceResponse) && Intrinsics.areEqual(this.scene, ((MLTopEntranceResponse) obj).scene);
    }

    public int hashCode() {
        List<C550100Lb3> list = this.scene;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLTopEntranceResponse(scene=");
        sb.append(this.scene);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C550100Lb3> getScene() {
        return this.scene;
    }

    public MLTopEntranceResponse() {
        this(null);
    }

    public MLTopEntranceResponse(List<C550100Lb3> list) {
        this.scene = list;
    }
}
