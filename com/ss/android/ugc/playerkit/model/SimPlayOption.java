package com.ss.android.ugc.playerkit.model;

import X.C1698560uC3;
import com.ss.android.ugc.aweme.player.sdk.api.SubTitle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SimPlayOption {
    public static final /* synthetic */ int LJIILIIL = 0;
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public SubTitle LJ;
    public boolean LJFF;
    public boolean LJI;
    public Object LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public C1698560uC3 LJIIJJI;
    public boolean LJIIL;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimPlayOption:%s", this.LIZ);
    }

    public SimPlayOption(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = from;
        this.LIZIZ = "";
        this.LIZJ = -1;
        this.LIZLLL = -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimPlayOption)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((SimPlayOption) obj).LIZ}, new Object[]{this.LIZ});
    }
}
