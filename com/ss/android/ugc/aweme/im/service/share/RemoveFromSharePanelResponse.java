package com.ss.android.ugc.aweme.im.service.share;

import X.C1082780eAr;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class RemoveFromSharePanelResponse extends BaseResponse {

    @SerializedName("remove_share_panel_list")
    public List<C1082780eAr> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RemoveFromSharePanelResponse) && Intrinsics.areEqual(this.a, ((RemoveFromSharePanelResponse) obj).a);
    }

    public final int hashCode() {
        List<C1082780eAr> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoveFromSharePanelResponse(removeSharePanelList=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1082780eAr> LJJLIIIJLJLI() {
        return this.a;
    }

    public RemoveFromSharePanelResponse() {
        this(null);
    }

    public RemoveFromSharePanelResponse(List<C1082780eAr> list) {
        this.a = list;
    }
}
