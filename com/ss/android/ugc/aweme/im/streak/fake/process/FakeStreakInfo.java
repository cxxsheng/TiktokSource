package com.ss.android.ugc.aweme.im.streak.fake.process;

import X.C15NO;
import X.C1737530vCu;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FakeStreakInfo {

    @SerializedName("cross_update_versions")
    public final Set<String> LIZ;

    @SerializedName("sync_time")
    public final Long LIZIZ;

    @SerializedName("flame_info")
    public final List<C15NO> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FakeStreakInfo)) {
            return false;
        }
        FakeStreakInfo fakeStreakInfo = (FakeStreakInfo) obj;
        return Intrinsics.areEqual(this.LIZ, fakeStreakInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, fakeStreakInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, fakeStreakInfo.LIZJ);
    }

    public final int hashCode() {
        Set<String> set = this.LIZ;
        int iHashCode = (set == null ? 0 : set.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        List<C15NO> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FakeStreakInfo(updateVersion=");
        sb.append(this.LIZ);
        sb.append(", dataSyncTimeS=");
        sb.append(this.LIZIZ);
        sb.append(", flameInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C15NO> LIZJ() {
        return this.LIZJ;
    }

    public final Set<String> LIZLLL() {
        return this.LIZ;
    }

    public FakeStreakInfo() {
        this(null, Long.valueOf(C1737530vCu.LIZJ()), null);
    }

    public final FakeStreakInfo LJ(boolean z) {
        Set linkedHashSet;
        Long lValueOf;
        Set<String> set = this.LIZ;
        AFLambdaS401S0000000_42 action = AFLambdaS401S0000000_42.get$arr$(73);
        Intrinsics.checkNotNullParameter(action, "action");
        if (z || set == null || (linkedHashSet = CollectionsKt___CollectionsKt.toMutableSet(set)) == null) {
            linkedHashSet = new LinkedHashSet();
        }
        action.invoke(linkedHashSet);
        if (z) {
            lValueOf = Long.valueOf(C1737530vCu.LIZJ());
        } else {
            lValueOf = this.LIZIZ;
        }
        return LIZ(this, linkedHashSet, lValueOf, null, 4);
    }

    public FakeStreakInfo(Set<String> set, Long l, List<C15NO> list) {
        this.LIZ = set;
        this.LIZIZ = l;
        this.LIZJ = list;
    }

    public static FakeStreakInfo LIZ(FakeStreakInfo fakeStreakInfo, Set set, Long l, List list, int i) {
        if ((i & 1) != 0) {
            set = fakeStreakInfo.LIZ;
        }
        if ((i & 2) != 0) {
            l = fakeStreakInfo.LIZIZ;
        }
        if ((i & 4) != 0) {
            list = fakeStreakInfo.LIZJ;
        }
        fakeStreakInfo.getClass();
        return new FakeStreakInfo(set, l, list);
    }
}
