package com.ss.android.ugc.aweme.collection.data;

import X.C207535162w;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiCollectionList extends BaseResponse {

    @SerializedName("poi_collect_list")
    public List<C207535162w> a;

    @SerializedName("nearby_poi_collect_list")
    public List<C207535162w> b;

    @SerializedName("cursor")
    public int c;

    @SerializedName("has_more")
    public boolean d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiCollectionList)) {
            return false;
        }
        PoiCollectionList poiCollectionList = (PoiCollectionList) obj;
        return Intrinsics.areEqual(this.a, poiCollectionList.a) && Intrinsics.areEqual(this.b, poiCollectionList.b) && this.c == poiCollectionList.c && this.d == poiCollectionList.d;
    }

    public final int hashCode() {
        List<C207535162w> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C207535162w> list2 = this.b;
        return ((((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.c) * 31) + (this.d ? 1231 : 1237);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCollectionList(items=");
        sb.append(this.a);
        sb.append(", nearItems=");
        sb.append(this.b);
        sb.append(", cursor=");
        sb.append(this.c);
        sb.append(", hasMore=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C207535162w> getItems() {
        return this.a;
    }

    public PoiCollectionList() {
        this(new ArrayList(), new ArrayList(), 0, true);
    }

    public PoiCollectionList(List<C207535162w> list, List<C207535162w> list2, int i, boolean z) {
        this.a = list;
        this.b = list2;
        this.c = i;
        this.d = z;
    }
}
