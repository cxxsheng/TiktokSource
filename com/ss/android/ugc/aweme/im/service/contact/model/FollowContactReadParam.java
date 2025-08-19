package com.ss.android.ugc.aweme.im.service.contact.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FollowContactReadParam {
    public final String LIZ;
    public final List<ContactFollowCondition> LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;
    public final boolean LJII;

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("source:");
        sb2.append(this.LIZ);
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(", followStatus:");
        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZIZ, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(234), 31, null));
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(", limit:");
        sb4.append(this.LJ);
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(", offset:");
        sb5.append(this.LJFF);
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(", sortByFollow:");
        sb6.append(this.LJI);
        sb.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(", sortByWeight:");
        sb7.append(this.LJII);
        sb.append(StringBuilderCache.release(sb7));
        if (!this.LIZJ.isEmpty()) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(", includeUidList:");
            sb8.append(this.LIZJ.size());
            sb.append(StringBuilderCache.release(sb8));
        }
        if (!this.LIZLLL.isEmpty()) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(", excludeUidList:");
            sb9.append(this.LIZLLL.size());
            sb.append(StringBuilderCache.release(sb9));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public FollowContactReadParam(String source, List followCondition, List includeUidList, List excludeUidList, int i, int i2, boolean z, boolean z2, int i3) {
        includeUidList = (i3 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : includeUidList;
        excludeUidList = (i3 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : excludeUidList;
        i = (i3 & 16) != 0 ? CameraPositionSearchWaitTime.DEFAULT : i;
        i2 = (i3 & 32) != 0 ? 0 : i2;
        z = (i3 & 64) != 0 ? false : z;
        z2 = (i3 & 128) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(followCondition, "followCondition");
        Intrinsics.checkNotNullParameter(includeUidList, "includeUidList");
        Intrinsics.checkNotNullParameter(excludeUidList, "excludeUidList");
        this.LIZ = source;
        this.LIZIZ = followCondition;
        this.LIZJ = includeUidList;
        this.LIZLLL = excludeUidList;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = z;
        this.LJII = z2;
    }
}
