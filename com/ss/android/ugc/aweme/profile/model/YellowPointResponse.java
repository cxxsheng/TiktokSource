package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class YellowPointResponse extends BaseResponse {

    @SerializedName("need_points")
    public List<NeedPointStruct> needPoints;

    public final YellowPointResponse copy(List<NeedPointStruct> list) {
        return new YellowPointResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YellowPointResponse) && Intrinsics.areEqual(this.needPoints, ((YellowPointResponse) obj).needPoints);
    }

    public int hashCode() {
        List<NeedPointStruct> list = this.needPoints;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("YellowPointResponse(needPoints=");
        sb.append(this.needPoints);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<NeedPointStruct> getNeedPoints() {
        return this.needPoints;
    }

    public YellowPointResponse() {
        this(null);
    }

    public final void setNeedPoints(List<NeedPointStruct> list) {
        this.needPoints = list;
    }

    public YellowPointResponse(List<NeedPointStruct> list) {
        this.needPoints = list;
    }
}
