package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ET1;
import X.C0EU7;
import X.C0EUF;
import X.C0EUG;
import X.C0EUO;
import X.C0EUR;
import X.C0EUV;
import X.C0EUZ;
import X.C0EV2;
import X.C0EYJ;
import X.C0F8Z;
import X.C0FEF;
import X.C0FJN;
import X.C0FJY;
import X.C23614096z;
import X.C369300ETd;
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
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import io.github.alexzhirkevich.compottie.internal.helpers.FillRule;
import io.github.alexzhirkevich.compottie.internal.helpers.GradientColors;
import io.github.alexzhirkevich.compottie.internal.helpers.GradientType;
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
public final class GradientFillShape implements Shape, C0EUF {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIJ = {null, null, null, null, null, null, null, null, null, new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(InterfaceC369350ETi.class), new Annotation[0])};
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final AnimatedNumber LIZLLL;
    public final AnimatedVector2 LJ;
    public final AnimatedVector2 LJFF;
    public final byte LJI;
    public final GradientColors LJII;
    public final FillRule LJIIIIZZ;
    public final C0FJY LJIIIZ;
    public final int LJIIJ;
    public final C369590EUg LJIIJJI;
    public List<? extends InterfaceC369390ETm> LJIIL;
    public final InterfaceC369350ETi LJIILIIL;
    public C369470ETu LJIILJJIL;
    public final C23614096z LJIILL;
    public RoundShape LJIILLIIL;
    public final Lazy LJIIZILJ;

    public static final class Companion {
        public final KSerializer<GradientFillShape> serializer() {
            return GradientFillShape$$serializer.LIZ;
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
        String str = this.LIZ;
        String str2 = this.LIZIZ;
        boolean z = this.LIZJ;
        AnimatedNumber animatedNumberLJIIIIZZ = this.LIZLLL.LJIIIIZZ();
        AnimatedVector2 animatedVector2LJIIIIZZ = this.LJ.LJIIIIZZ();
        AnimatedVector2 animatedVector2LJIIIIZZ2 = this.LJFF.LJIIIIZZ();
        byte b = this.LJI;
        GradientColors gradientColors = this.LJII;
        gradientColors.getClass();
        return new GradientFillShape(str, str2, z, animatedNumberLJIIIIZZ, animatedVector2LJIIIIZZ, animatedVector2LJIIIIZZ2, b, new GradientColors(gradientColors.LIZ.LJIIIIZZ(), gradientColors.LIZIZ), this.LJIIIIZZ);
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
            this.LJIILJJIL = c369470ETu;
            if (c0euo != null) {
                c0euo.LIZ(C0EUZ.LIZ(str, this.LIZIZ), Reflection.getOrCreateKotlinClass(C369490ETw.class));
            }
        }
    }

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        C0EUG c0eug;
        C0EUG next;
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
        ArrayList arrayList = new ArrayList();
        for (Object obj : contentsAfter) {
            if (obj instanceof InterfaceC369390ETm) {
                arrayList.add(obj);
            }
        }
        this.LJIIL = arrayList;
        Iterator<? extends C0EUG> it = contentsBefore.iterator();
        while (true) {
            c0eug = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof RoundShape)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof RoundShape) {
            c0eug = next;
        }
        this.LJIILLIIL = (RoundShape) c0eug;
    }

    @Override // X.C0EUF
    public final void LJIJJLI(InterfaceC388360F4l drawScope, float[] parentMatrix, float f, C0EV2 state) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJIILIIL.LIZLLL(null);
        if (((Boolean) C370240EWt.LIZ(null, state, Boolean.valueOf(this.LIZJ))).booleanValue()) {
            return;
        }
        this.LJIILIIL.LJIIIZ(C369300ETd.LIZ(this.LJI, this.LJ, this.LJFF, this.LJII, state, parentMatrix, this.LJIILL));
        LJIILLIIL(drawScope, C0EUV.LIZJ, false, state, this.LJIIJJI);
        C369320ETf.LIZ(this.LJIILJJIL, this.LJIILIIL, state, f, parentMatrix, this.LIZLLL, new GradientFillShape$draw$1(this.LJIIJJI), this.LJIILL);
        state.LJIIL.LJIIL().LIZ(this.LJIILIIL, state, (C0ET1) this.LJIIZILJ.getValue());
        this.LJIIIZ.reset();
        this.LJIIIZ.LJI(this.LJIIJ);
        List<? extends InterfaceC369390ETm> list = this.LJIIL;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C0EYJ.LIZ(this.LJIIIZ, list.get(i).LIZJ(state), parentMatrix);
        }
        RoundShape roundShape = this.LJIILLIIL;
        if (roundShape != null) {
            C369330ETg.LIZ(roundShape, this.LJIILIIL, state);
        }
        drawScope.LJJIJ().getCanvas().LJIILLIIL(this.LJIIIZ, this.LJIILIIL);
    }

    @Override // X.C0EUF
    public final void LJIILLIIL(InterfaceC388360F4l drawScope, float[] parentMatrix, boolean z, C0EV2 state, C369590EUg outBounds) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        this.LJIIIZ.reset();
        List<? extends InterfaceC369390ETm> list = this.LJIIL;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C0EYJ.LIZ(this.LJIIIZ, list.get(i).LIZJ(state), parentMatrix);
        }
        C0EUR.LIZJ(outBounds, this.LJIIIZ.LJIIZILJ());
        C0EUR.LIZ(outBounds, 1.0f);
    }

    public GradientFillShape(String str, String str2, boolean z, AnimatedNumber opacity, AnimatedVector2 startPoint, AnimatedVector2 endPoint, byte b, GradientColors colors, FillRule fillRule) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(opacity, "opacity");
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = opacity;
        this.LJ = startPoint;
        this.LJFF = endPoint;
        this.LJI = b;
        this.LJII = colors;
        this.LJIIIIZZ = fillRule;
        C0FJY c0fjyLIZ = C0F8Z.LIZ();
        this.LJIIIZ = c0fjyLIZ;
        if (fillRule != null) {
            iLIZ = C369430ETq.LIZ(fillRule.LIZ);
        } else {
            iLIZ = c0fjyLIZ.LIZ();
        }
        this.LJIIJ = iLIZ;
        this.LJIIJJI = new C369590EUg();
        this.LJIIL = CollectionsKt__CollectionsKt.emptyList();
        C0FJN c0fjnLIZ = C0FEF.LIZ();
        c0fjnLIZ.LJIIJ();
        this.LJIILIIL = c0fjnLIZ;
        this.LJIILL = new C23614096z();
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(45));
    }

    public GradientFillShape(int i, String str, String str2, boolean z, AnimatedNumber animatedNumber, AnimatedVector2 animatedVector2, AnimatedVector2 animatedVector22, GradientType gradientType, GradientColors gradientColors, FillRule fillRule, InterfaceC369350ETi interfaceC369350ETi) {
        int iLIZ;
        if (240 != (i & ReportExperiment.MASK_REPORT)) {
            PluginExceptionsKt.throwMissingFieldException(i, ReportExperiment.MASK_REPORT, GradientFillShape$$serializer.LIZIZ);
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
            this.LIZLLL = C0EU7.LIZ(AnimatedNumber.Companion);
        } else {
            this.LIZLLL = animatedNumber;
        }
        this.LJ = animatedVector2;
        this.LJFF = animatedVector22;
        this.LJI = gradientType.LIZ;
        this.LJII = gradientColors;
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = fillRule;
        }
        C0FJY c0fjyLIZ = C0F8Z.LIZ();
        this.LJIIIZ = c0fjyLIZ;
        FillRule fillRule2 = this.LJIIIIZZ;
        if (fillRule2 != null) {
            iLIZ = C369430ETq.LIZ(fillRule2.LIZ);
        } else {
            iLIZ = c0fjyLIZ.LIZ();
        }
        this.LJIIJ = iLIZ;
        this.LJIIJJI = new C369590EUg();
        this.LJIIL = CollectionsKt__CollectionsKt.emptyList();
        if ((i & 512) == 0) {
            C0FJN c0fjnLIZ = C0FEF.LIZ();
            c0fjnLIZ.LJIIJ();
            this.LJIILIIL = c0fjnLIZ;
        } else {
            this.LJIILIIL = interfaceC369350ETi;
        }
        this.LJIILJJIL = null;
        this.LJIILL = new C23614096z();
        this.LJIILLIIL = null;
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(44));
    }
}
