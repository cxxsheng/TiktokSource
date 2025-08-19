package com.ss.android.ugc.aweme.school.model;

import X.C1016000cR9;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.school.report.annotation.RequestType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@RequestType("4")
/* loaded from: classes2.dex */
public final class SchoolItemList extends BaseResponse {

    @SerializedName("cursor")
    public long a;

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("schools")
    public List<C1016000cR9> c;

    @SerializedName("place_schools")
    public List<C1016000cR9> d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SchoolItemList)) {
            return false;
        }
        SchoolItemList schoolItemList = (SchoolItemList) obj;
        return this.a == schoolItemList.a && this.b == schoolItemList.b && Intrinsics.areEqual(this.c, schoolItemList.c) && Intrinsics.areEqual(this.d, schoolItemList.d);
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + (this.b ? 1231 : 1237)) * 31;
        List<C1016000cR9> list = this.c;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<C1016000cR9> list2 = this.d;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchoolItemList(cursor=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", schools=");
        sb.append(this.c);
        sb.append(", placeSchools=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1016000cR9> LJJLIIIJLJLI() {
        return this.d;
    }

    public final List<C1016000cR9> LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final long getCursor() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.b;
    }

    public SchoolItemList(long j, boolean z, List<C1016000cR9> list, List<C1016000cR9> list2) {
        this.a = j;
        this.b = z;
        this.c = list;
        this.d = list2;
    }
}
