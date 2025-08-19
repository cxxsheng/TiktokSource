package com.ss.android.ugc.aweme.helper.ambient;

import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes20.dex */
public final class TabInfo {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public TabFeedModel LJ;
    public boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TabInfo) {
            return CheckNpe.checkEqual(((TabInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabInfo:%s,%s,%s,%s", LIZ());
    }

    public final boolean isAlwaysShowWhenScroll() {
        return this.LIZJ;
    }

    public final boolean isShowOnTopWhenNoItem() {
        return this.LIZLLL;
    }

    public TabInfo(int i, boolean z, boolean z2, boolean z3) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }
}
