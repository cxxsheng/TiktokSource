package com.ss.android.ugc.aweme.common.circle.label;

import X.C12NW;
import X.C12NX;
import X.C12NY;
import X.C19786812Nb;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class FriendLabel extends C12NY {

    @SerializedName("friend_max")
    public Integer LIZ;

    @SerializedName("friend_min")
    public Integer LIZIZ;

    public static FriendLabel LJIIIIZZ() {
        return new FriendLabel();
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
            return c12nw.LIZIZ.invoke().intValue();
        }
        return 0;
    }

    @Override // X.C12NY
    public final Integer LJFF(C19786812Nb labelInfo) {
        Intrinsics.checkNotNullParameter(labelInfo, "labelInfo");
        return labelInfo.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICircleLabel
    public final boolean LIZJ(C19786812Nb info) {
        C12NW c12nw;
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.LIZLLL() != null || !C12NX.LIZ() || (c12nw = C12NX.LIZ) == null || !c12nw.LJFF.invoke().booleanValue()) {
            return false;
        }
        info.LJIIJ(Integer.valueOf(LJ()));
        return true;
    }
}
