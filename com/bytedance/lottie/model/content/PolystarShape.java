package com.bytedance.lottie.model.content;

import X.AbstractC2366631Hdq;
import X.C2366231HdC;
import X.C2366781He5;
import X.InterfaceC2366131Hd2;
import X.InterfaceC2366391HdS;
import X.InterfaceC2367231Heo;
import android.graphics.PointF;
import com.bytedance.lottie.LottieDrawable;

/* loaded from: classes49.dex */
public final class PolystarShape implements InterfaceC2366131Hd2 {
    public final String LIZ;
    public final Type LIZIZ;
    public final C2366781He5 LIZJ;
    public final InterfaceC2367231Heo<PointF, PointF> LIZLLL;
    public final C2366781He5 LJ;
    public final C2366781He5 LJFF;
    public final C2366781He5 LJI;
    public final C2366781He5 LJII;
    public final C2366781He5 LJIIIIZZ;

    public enum Type {
        Star(1),
        Polygon(2);

        public final int value;

        public static Type forValue(int i) {
            for (Type type : values()) {
                if (type.value == i) {
                    return type;
                }
            }
            return null;
        }

        Type(int i) {
            this.value = i;
        }
    }

    @Override // X.InterfaceC2366131Hd2
    public final InterfaceC2366391HdS LIZ(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq) {
        return new C2366231HdC(lottieDrawable, abstractC2366631Hdq, this);
    }

    public PolystarShape(String str, Type type, C2366781He5 c2366781He5, InterfaceC2367231Heo<PointF, PointF> interfaceC2367231Heo, C2366781He5 c2366781He52, C2366781He5 c2366781He53, C2366781He5 c2366781He54, C2366781He5 c2366781He55, C2366781He5 c2366781He56) {
        this.LIZ = str;
        this.LIZIZ = type;
        this.LIZJ = c2366781He5;
        this.LIZLLL = interfaceC2367231Heo;
        this.LJ = c2366781He52;
        this.LJFF = c2366781He53;
        this.LJI = c2366781He54;
        this.LJII = c2366781He55;
        this.LJIIIIZZ = c2366781He56;
    }
}
