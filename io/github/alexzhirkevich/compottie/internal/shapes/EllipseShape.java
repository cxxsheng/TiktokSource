package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ETO;
import X.C0ETQ;
import X.C0EU6;
import X.C0EUE;
import X.C0EUG;
import X.C0EUO;
import X.C0EUZ;
import X.C0EV2;
import X.C0EYM;
import X.C0F8Q;
import X.C0F8Z;
import X.C0FJY;
import X.C369490ETw;
import X.C370240EWt;
import X.C386410Eyi;
import X.C387000Ezf;
import X.InterfaceC369390ETm;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EllipseShape implements Shape, InterfaceC369390ETm {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final AnimatedVector2 LJ;
    public final AnimatedVector2 LJFF;
    public final C0FJY LJI;
    public C0ETO LJII;

    public static final class Companion {
        public final KSerializer<EllipseShape> serializer() {
            return EllipseShape$$serializer.LIZ;
        }
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final boolean LIZ() {
        return this.LIZJ;
    }

    @Override // X.C0EUG
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final Shape LIZIZ() {
        return new EllipseShape(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ.LJIIIIZZ(), this.LJFF.LJIIIIZZ());
    }

    @Override // X.InterfaceC369390ETm
    public final C0F8Q LIZJ(C0EV2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (((Boolean) C370240EWt.LIZ(null, state, Boolean.valueOf(this.LIZJ))).booleanValue()) {
            this.LJI.reset();
            return this.LJI;
        }
        long j = this.LJFF.LIZIZ(state).LIZ;
        long jLIZ = C386410Eyi.LIZ(C0EYM.LIZLLL(j), C0EYM.LJ(j));
        float fLIZLLL = C387000Ezf.LIZLLL(jLIZ) / 2.0f;
        float fLIZIZ = C387000Ezf.LIZIZ(jLIZ) / 2.0f;
        float f = fLIZLLL * 0.55228f;
        float f2 = 0.55228f * fLIZIZ;
        this.LJI.reset();
        float f3 = -fLIZIZ;
        this.LJI.LIZIZ(0.0f, f3);
        float f4 = 0;
        float f5 = f4 + f;
        float f6 = f4 - f2;
        this.LJI.LJIIL(f5, f3, fLIZLLL, f6, fLIZLLL, 0.0f);
        float f7 = f2 + f4;
        this.LJI.LJIIL(fLIZLLL, f7, f5, fLIZIZ, 0.0f, fLIZIZ);
        float f8 = f4 - f;
        float f9 = -fLIZLLL;
        this.LJI.LJIIL(f8, fLIZIZ, f9, f7, f9, 0.0f);
        this.LJI.LJIIL(f9, f6, f8, f3, 0.0f, f3);
        this.LJI.LJIJI(this.LJ.LIZIZ(state).LIZ);
        this.LJI.close();
        C0ETO c0eto = this.LJII;
        if (c0eto != null) {
            c0eto.LIZ(this.LJI, state);
        }
        return this.LJI;
    }

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
        this.LJII = C0ETQ.LIZ(contentsBefore);
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final void LJ(String str, C0EUO c0euo) {
        C369490ETw c369490ETw;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            if (c0euo != null) {
                c369490ETw = (C369490ETw) c0euo.LIZ(C0EUZ.LIZ(str, str2), Reflection.getOrCreateKotlinClass(C369490ETw.class));
            } else {
                c369490ETw = null;
            }
            boolean z = c369490ETw instanceof C0EU6;
            C0EUE.LJFF(this.LJFF);
            C0EUE.LJ(this.LJ);
        }
    }

    public EllipseShape(String str, String str2, boolean z, int i, AnimatedVector2 position, AnimatedVector2 size) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = position;
        this.LJFF = size;
        this.LJI = C0F8Z.LIZ();
    }

    public EllipseShape(int i, String str, String str2, boolean z, int i2, AnimatedVector2 animatedVector2, AnimatedVector2 animatedVector22) {
        if (32 != (i & 32)) {
            PluginExceptionsKt.throwMissingFieldException(i, 32, EllipseShape$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = false;
        } else {
            this.LIZJ = z;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 1;
        } else {
            this.LIZLLL = i2;
        }
        if ((i & 16) == 0) {
            this.LJ = C0EUE.LIZJ(AnimatedVector2.Companion);
        } else {
            this.LJ = animatedVector2;
        }
        this.LJFF = animatedVector22;
        this.LJI = C0F8Z.LIZ();
        this.LJII = null;
    }
}
