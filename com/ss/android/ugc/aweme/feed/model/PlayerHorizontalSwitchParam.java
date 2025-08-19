package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PlayerHorizontalSwitchParam {
    public final String aid;
    public final boolean isNext;
    public final int position;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.position), this.aid, Boolean.valueOf(this.isNext)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayerHorizontalSwitchParam) {
            return CheckNpe.checkEqual(((PlayerHorizontalSwitchParam) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayerHorizontalSwitchParam:%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.aid;
    }

    public final int LIZJ() {
        return this.position;
    }

    public final boolean LIZLLL() {
        return this.isNext;
    }

    public PlayerHorizontalSwitchParam(int i, String aid, boolean z) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.position = i;
        this.aid = aid;
        this.isNext = z;
    }
}
