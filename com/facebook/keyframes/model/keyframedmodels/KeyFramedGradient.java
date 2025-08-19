package com.facebook.keyframes.model.keyframedmodels;

import X.C1ERE;
import X.C1ERN;
import X.C1ERZ;
import X.InterfaceC2285471ERa;
import android.graphics.Color;
import java.util.List;

/* loaded from: classes46.dex */
public final class KeyFramedGradient extends C1ERN<C1ERZ, C1ERE> {
    public final Position LJ;

    /* loaded from: classes13.dex */
    public enum Position {
        START,
        END
    }

    public KeyFramedGradient(List<C1ERZ> list, float[][][] fArr, Position position) {
        super(list, fArr);
        this.LJ = position;
    }

    public static int LIZJ(float f, int i, int i2) {
        return ((Color.alpha(i) + ((int) ((Color.alpha(i2) - r1) * f))) << 24) | ((Color.red(i) + ((int) ((Color.red(i2) - r7) * f))) << 16) | ((Color.green(i) + ((int) ((Color.green(i2) - r6) * f))) << 8) | (Color.blue(i) + ((int) (f * (Color.blue(i2) - r5))));
    }

    @Override // X.C1ERN
    public final void LIZIZ(InterfaceC2285471ERa interfaceC2285471ERa, InterfaceC2285471ERa interfaceC2285471ERa2, float f, C1ERE c1ere) {
        C1ERZ c1erz = (C1ERZ) interfaceC2285471ERa;
        C1ERZ c1erz2 = (C1ERZ) interfaceC2285471ERa2;
        C1ERE c1ere2 = c1ere;
        if (c1erz2 == null) {
            if (this.LJ == Position.START) {
                c1ere2.LIZ = c1erz.LIZIZ;
                return;
            } else {
                c1ere2.LIZIZ = c1erz.LIZIZ;
                return;
            }
        }
        if (this.LJ == Position.START) {
            c1ere2.LIZ = LIZJ(f, c1erz.LIZIZ, c1erz2.LIZIZ);
        } else {
            c1ere2.LIZIZ = LIZJ(f, c1erz.LIZIZ, c1erz2.LIZIZ);
        }
    }
}
