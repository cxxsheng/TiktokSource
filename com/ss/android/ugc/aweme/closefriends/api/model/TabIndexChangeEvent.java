package com.ss.android.ugc.aweme.closefriends.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class TabIndexChangeEvent {
    public final MomentTabState LIZ;
    public final MomentTabState LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TabIndexChangeEvent) {
            return CheckNpe.checkEqual(((TabIndexChangeEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabIndexChangeEvent:%s,%s,%s,%s", LIZ());
    }

    public final int getChangeType() {
        return this.LIZLLL;
    }

    public final MomentTabState getCurTab() {
        return this.LIZIZ;
    }

    public final MomentTabState getPreTab() {
        return this.LIZ;
    }

    public final boolean isInitial() {
        return this.LIZJ;
    }

    public TabIndexChangeEvent(MomentTabState preTab, MomentTabState curTab, boolean z, int i) {
        Intrinsics.checkNotNullParameter(preTab, "preTab");
        Intrinsics.checkNotNullParameter(curTab, "curTab");
        this.LIZ = preTab;
        this.LIZIZ = curTab;
        this.LIZJ = z;
        this.LIZLLL = i;
    }
}
