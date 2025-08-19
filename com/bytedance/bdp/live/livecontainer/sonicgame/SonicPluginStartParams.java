package com.bytedance.bdp.live.livecontainer.sonicgame;

import android.view.ViewGroup;
import android.view.Window;
import com.bytedance.bdp.live.livecontainer.base.LiveContainerParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes25.dex */
public final class SonicPluginStartParams extends LiveContainerParams {
    public final ViewGroup LIZLLL;
    public final Window LJ;
    public final boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public final ViewGroup LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final boolean LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;

    public SonicPluginStartParams() {
        this(null, null, false, false, false, null, false, 0, 0, false, 0, 0, 4095, null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), this.LJIIIIZZ, Boolean.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL), Integer.valueOf(this.LJIILJJIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SonicPluginStartParams) {
            return CheckNpe.checkEqual(((SonicPluginStartParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SonicPluginStartParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean getForceOpenVConsole() {
        return this.LJII;
    }

    public final void setDebug(boolean z) {
        this.LJI = z;
    }

    public final void setForceOpenVConsole(boolean z) {
        this.LJII = z;
    }

    public SonicPluginStartParams(ViewGroup viewGroup, Window window, boolean z, boolean z2, boolean z3, ViewGroup viewGroup2, boolean z4, int i, int i2, boolean z5, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        viewGroup = (i5 & 1) != 0 ? null : viewGroup;
        window = (i5 & 2) != 0 ? null : window;
        z = (i5 & 4) != 0 ? true : z;
        z2 = (i5 & 8) != 0 ? false : z2;
        z3 = (i5 & 16) != 0 ? false : z3;
        ViewGroup viewGroup3 = (i5 & 32) == 0 ? viewGroup2 : null;
        z4 = (i5 & 64) != 0 ? false : z4;
        i = (i5 & 128) != 0 ? 0 : i;
        i2 = (i5 & 256) != 0 ? 0 : i2;
        z5 = (i5 & 512) != 0 ? false : z5;
        i3 = (i5 & 1024) != 0 ? 0 : i3;
        int i6 = (i5 & 2048) == 0 ? i4 : 0;
        this.LIZLLL = viewGroup;
        this.LJ = window;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = viewGroup3;
        this.LJIIIZ = z4;
        this.LJIIJ = i;
        this.LJIIJJI = i2;
        this.LJIIL = z5;
        this.LJIILIIL = i3;
        this.LJIILJJIL = i6;
    }
}
