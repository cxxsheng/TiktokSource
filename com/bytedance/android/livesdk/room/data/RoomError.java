package com.bytedance.android.livesdk.room.data;

import X.InterfaceC1732806jj;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class RoomError implements InterfaceC1732806jj {
    public final int LIZ;
    public int LIZIZ;
    public String LIZJ = "";
    public String LIZLLL = "";
    public EndReason LJ;
    public String LJFF;
    public String LJI;
    public int LJII;
    public String LJIIIIZZ;

    @Override // X.InterfaceC1732806jj
    public int getErrorCode() {
        return this.LIZ;
    }

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public RoomError(int i) {
        this.LIZ = i;
    }
}
