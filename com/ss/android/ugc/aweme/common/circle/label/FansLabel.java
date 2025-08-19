package com.ss.android.ugc.aweme.common.circle.label;

import X.C12NW;
import X.C12NX;
import X.C12NY;
import X.C19786812Nb;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class FansLabel extends C12NY {

    @SerializedName("fans_max")
    public Integer LIZ;

    @SerializedName("fans_min")
    public Integer LIZIZ;

    public static FansLabel LJIIIIZZ() {
        return new FansLabel();
    }

    @Override // X.C12NY
    public final Integer LJI() {
        return this.LIZ;
    }

    @Override // X.C12NY
    public final Integer LJII() {
        return this.LIZIZ;
    }

    @Override // X.C12NY
    public final int LJ() {
        C12NW c12nw = C12NX.LIZ;
        if (c12nw != null) {
            return c12nw.LJII.invoke().intValue();
        }
        return 0;
    }

    @Override // X.C12NY
    public final Integer LJFF(C19786812Nb labelInfo) {
        Intrinsics.checkNotNullParameter(labelInfo, "labelInfo");
        return labelInfo.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICircleLabel
    public final boolean LIZJ(C19786812Nb info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.LIZJ() == null && C12NX.LIZ()) {
            info.LJIIIZ(Integer.valueOf(LJ()));
            return true;
        }
        return false;
    }
}
