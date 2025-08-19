package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ET1;
import X.C0EU7;
import X.C0EUF;
import X.C0EUG;
import X.C0EUO;
import X.C0EUR;
import X.C0EUZ;
import X.C0EV2;
import X.C0EYJ;
import X.C0F8Z;
import X.C0FEF;
import X.C0FJN;
import X.C0FJY;
import X.C23614096z;
import X.C369320ETf;
import X.C369330ETg;
import X.C369430ETq;
import X.C369470ETu;
import X.C369490ETw;
import X.C369590EUg;
import X.C370240EWt;
import X.InterfaceC369350ETi;
import X.InterfaceC369390ETm;
import X.InterfaceC388360F4l;
import Y.AObjectS17S0000000_8;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.helpers.FillRule;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FillShape implements Shape, C0EUF {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIILL = {null, null, null, null, null, null, null, new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(InterfaceC369350ETi.class), new Annotation[0])};
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final AnimatedNumber LJ;
    public final AnimatedColor LJFF;
    public final FillRule LJI;
    public final C0FJY LJII;
    public final int LJIIIIZZ;
    public List<? extends InterfaceC369390ETm> LJIIIZ;
    public final InterfaceC369350ETi LJIIJ;
    public C369470ETu LJIIJJI;
    public RoundShape LJIIL;
    public final Lazy LJIILIIL;
    public final C23614096z LJIILJJIL;

    public static final class Companion {
        public final KSerializer<FillShape> serializer() {
            return FillShape$$serializer.LIZ;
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
        return new FillShape(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ.LJIIIIZZ(), this.LJFF.LJIIIIZZ(), this.LJI);
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final void LJ(String str, C0EUO c0euo) {
        C369470ETu c369470ETu;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            if (c0euo != null) {
                c369470ETu = (C369470ETu) c0euo.LIZ(C0EUZ.LIZ(str, str2), Reflection.getOrCreateKotlinClass(C369470ETu.class));
            } else {
                c369470ETu = null;
            }
            this.LJIIJJI = c369470ETu;
            if (c0euo != null) {
                c0euo.LIZ(C0EUZ.LIZ(str, this.LIZIZ), Reflection.getOrCreateKotlinClass(C369490ETw.class));
            }
        }
    }

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        RoundShape roundShape;
        Object next;
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
        ArrayList arrayList = new ArrayList();
        for (Object obj : contentsAfter) {
            if (obj instanceof InterfaceC369390ETm) {
                arrayList.add(obj);
            }
        }
        this.LJIIIZ = arrayList;
        Iterator<? extends C0EUG> it = contentsBefore.iterator();
        while (true) {
            roundShape = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof RoundShape) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof RoundShape) {
            roundShape = (RoundShape) next;
        }
        this.LJIIL = roundShape;
    }

    @Override // X.C0EUF
    public final void LJIJJLI(InterfaceC388360F4l drawScope, float[] parentMatrix, float f, C0EV2 state) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        if (((Boolean) C370240EWt.LIZ(null, state, Boolean.valueOf(this.LIZJ))).booleanValue()) {
            return;
        }
        this.LJIIJ.LJII(this.LJFF.LIZIZ(state).LIZ);
        this.LJIIJ.LIZLLL(null);
        C369320ETf.LIZ(this.LJIIJJI, this.LJIIJ, state, f, parentMatrix, this.LJ, new AObjectS17S0000000_8(42), this.LJIILJJIL);
        RoundShape roundShape = this.LJIIL;
        if (roundShape != null) {
            C369330ETg.LIZ(roundShape, this.LJIIJ, state);
        }
        state.LJIIL.LJIIL().LIZ(this.LJIIJ, state, (C0ET1) this.LJIILIIL.getValue());
        this.LJII.reset();
        this.LJII.LJI(this.LJIIIIZZ);
        List<? extends InterfaceC369390ETm> list = this.LJIIIZ;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C0EYJ.LIZ(this.LJII, list.get(i).LIZJ(state), parentMatrix);
        }
        drawScope.LJJIJ().getCanvas().LJIILLIIL(this.LJII, this.LJIIJ);
    }

    @Override // X.C0EUF
    public final void LJIILLIIL(InterfaceC388360F4l drawScope, float[] parentMatrix, boolean z, C0EV2 state, C369590EUg outBounds) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        this.LJII.reset();
        List<? extends InterfaceC369390ETm> list = this.LJIIIZ;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C0EYJ.LIZ(this.LJII, list.get(i).LIZJ(state), parentMatrix);
        }
        C0EUR.LIZJ(outBounds, this.LJII.LJIIZILJ());
        C0EUR.LIZ(outBounds, 1.0f);
    }

    public FillShape(String str, String str2, boolean z, int i, AnimatedNumber opacity, AnimatedColor color, FillRule fillRule) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(opacity, "opacity");
        Intrinsics.checkNotNullParameter(color, "color");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = opacity;
        this.LJFF = color;
        this.LJI = fillRule;
        C0FJY c0fjyLIZ = C0F8Z.LIZ();
        this.LJII = c0fjyLIZ;
        if (fillRule != null) {
            iLIZ = C369430ETq.LIZ(fillRule.LIZ);
        } else {
            iLIZ = c0fjyLIZ.LIZ();
        }
        this.LJIIIIZZ = iLIZ;
        this.LJIIIZ = CollectionsKt__CollectionsKt.emptyList();
        C0FJN c0fjnLIZ = C0FEF.LIZ();
        c0fjnLIZ.LJIIJ();
        this.LJIIJ = c0fjnLIZ;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(43));
        this.LJIILJJIL = new C23614096z();
    }

    public FillShape(int i, String str, String str2, boolean z, int i2, AnimatedNumber animatedNumber, AnimatedColor animatedColor, FillRule fillRule, InterfaceC369350ETi interfaceC369350ETi) {
        int iLIZ;
        if (32 != (i & 32)) {
            PluginExceptionsKt.throwMissingFieldException(i, 32, FillShape$$serializer.LIZIZ);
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
            this.LJ = C0EU7.LIZ(AnimatedNumber.Companion);
        } else {
            this.LJ = animatedNumber;
        }
        this.LJFF = animatedColor;
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = fillRule;
        }
        C0FJY c0fjyLIZ = C0F8Z.LIZ();
        this.LJII = c0fjyLIZ;
        FillRule fillRule2 = this.LJI;
        if (fillRule2 != null) {
            iLIZ = C369430ETq.LIZ(fillRule2.LIZ);
        } else {
            iLIZ = c0fjyLIZ.LIZ();
        }
        this.LJIIIIZZ = iLIZ;
        this.LJIIIZ = CollectionsKt__CollectionsKt.emptyList();
        if ((i & 128) == 0) {
            C0FJN c0fjnLIZ = C0FEF.LIZ();
            c0fjnLIZ.LJIIJ();
            this.LJIIJ = c0fjnLIZ;
        } else {
            this.LJIIJ = interfaceC369350ETi;
        }
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(41));
        this.LJIILJJIL = new C23614096z();
    }
}
