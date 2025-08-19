package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0EU7;
import X.C0EUV;
import X.C0EV2;
import X.C369290ETc;
import X.C369300ETd;
import X.InterfaceC388360F4l;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import io.github.alexzhirkevich.compottie.internal.helpers.GradientColors;
import io.github.alexzhirkevich.compottie.internal.helpers.GradientType;
import io.github.alexzhirkevich.compottie.internal.helpers.StrokeDash;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class GradientStrokeShape extends BaseStrokeShape {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJIIJ = {null, null, null, null, null, null, null, null, new ArrayListSerializer(C369290ETc.LIZ), null, null, null, null, null, null};
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final boolean LJIILL;
    public final byte LJIILLIIL;
    public final byte LJIIZILJ;
    public final float LJIJ;
    public final AnimatedNumber LJIJI;
    public final AnimatedNumber LJIJJ;
    public final List<StrokeDash> LJIJJLI;
    public final AnimatedVector2 LJIL;
    public final AnimatedVector2 LJJ;
    public final AnimatedNumber LJJI;
    public final AnimatedNumber LJJIFFI;
    public final GradientColors LJJII;
    public final byte LJJIII;

    public GradientStrokeShape() {
        throw null;
    }

    public static final class Companion {
        public final KSerializer<GradientStrokeShape> serializer() {
            return GradientStrokeShape$$serializer.LIZ;
        }
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final boolean LIZ() {
        return this.LJIILL;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.BaseStrokeShape
    public final byte LJJ() {
        return this.LJIILLIIL;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.BaseStrokeShape
    public final byte LJJI() {
        return this.LJIIZILJ;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.BaseStrokeShape
    public final AnimatedNumber LJJIFFI() {
        return this.LJIJI;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.BaseStrokeShape
    public final List<StrokeDash> LJJIIJ() {
        return this.LJIJJLI;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.BaseStrokeShape
    public final float LJJIIJZLJL() {
        return this.LJIJ;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.BaseStrokeShape
    public final AnimatedNumber LJJIIZ() {
        return this.LJIJJ;
    }

    @Override // X.C0EUG
    public final String getName() {
        return this.LJIILJJIL;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final Shape LIZIZ() {
        ArrayList arrayList;
        AnimatedNumber animatedNumberLJIIIIZZ;
        AnimatedNumber animatedNumberLJIIIIZZ2;
        String str = this.LJIILIIL;
        String str2 = this.LJIILJJIL;
        boolean z = this.LJIILL;
        byte b = this.LJIILLIIL;
        byte b2 = this.LJIIZILJ;
        float f = this.LJIJ;
        AnimatedNumber animatedNumberLJIIIIZZ3 = this.LJIJI.LJIIIIZZ();
        AnimatedNumber animatedNumberLJIIIIZZ4 = this.LJIJJ.LJIIIIZZ();
        List<StrokeDash> list = this.LJIJJLI;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (StrokeDash strokeDash : list) {
                strokeDash.getClass();
                arrayList.add(new StrokeDash(strokeDash.LIZ, strokeDash.LIZIZ, strokeDash.LIZJ, strokeDash.LIZLLL.LJIIIIZZ()));
            }
        } else {
            arrayList = null;
        }
        AnimatedVector2 animatedVector2LJIIIIZZ = this.LJIL.LJIIIIZZ();
        AnimatedVector2 animatedVector2LJIIIIZZ2 = this.LJJ.LJIIIIZZ();
        AnimatedNumber animatedNumber = this.LJJI;
        if (animatedNumber != null) {
            animatedNumberLJIIIIZZ = animatedNumber.LJIIIIZZ();
        } else {
            animatedNumberLJIIIIZZ = null;
        }
        AnimatedNumber animatedNumber2 = this.LJJIFFI;
        if (animatedNumber2 != null) {
            animatedNumberLJIIIIZZ2 = animatedNumber2.LJIIIIZZ();
        } else {
            animatedNumberLJIIIIZZ2 = null;
        }
        GradientColors gradientColors = this.LJJII;
        gradientColors.getClass();
        return new GradientStrokeShape(str, str2, z, b, b2, f, animatedNumberLJIIIIZZ3, animatedNumberLJIIIIZZ4, arrayList, animatedVector2LJIIIIZZ, animatedVector2LJIIIIZZ2, animatedNumberLJIIIIZZ, animatedNumberLJIIIIZZ2, new GradientColors(gradientColors.LIZ.LJIIIIZZ(), gradientColors.LIZIZ), this.LJJIII);
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.BaseStrokeShape, X.C0EUF
    public final void LJIJJLI(InterfaceC388360F4l drawScope, float[] parentMatrix, float f, C0EV2 state) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        LJJII().LJIIIZ(C369300ETd.LIZ(this.LJJIII, this.LJIL, this.LJJ, this.LJJII, state, C0EUV.LIZJ, this.LJIIL));
        super.LJIJJLI(drawScope, parentMatrix, f, state);
    }

    public GradientStrokeShape(String str, String str2, boolean z, byte b, byte b2, float f, AnimatedNumber opacity, AnimatedNumber strokeWidth, List list, AnimatedVector2 startPoint, AnimatedVector2 endPoint, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2, GradientColors colors, byte b3) {
        Intrinsics.checkNotNullParameter(opacity, "opacity");
        Intrinsics.checkNotNullParameter(strokeWidth, "strokeWidth");
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.LJIILIIL = str;
        this.LJIILJJIL = str2;
        this.LJIILL = z;
        this.LJIILLIIL = b;
        this.LJIIZILJ = b2;
        this.LJIJ = f;
        this.LJIJI = opacity;
        this.LJIJJ = strokeWidth;
        this.LJIJJLI = list;
        this.LJIL = startPoint;
        this.LJJ = endPoint;
        this.LJJI = animatedNumber;
        this.LJJIFFI = animatedNumber2;
        this.LJJII = colors;
        this.LJJIII = b3;
    }

    public GradientStrokeShape(int i, String str, String str2, boolean z, LineCap lineCap, LineJoin lineJoin, float f, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2, List list, AnimatedVector2 animatedVector2, AnimatedVector2 animatedVector22, AnimatedNumber animatedNumber3, AnimatedNumber animatedNumber4, GradientColors gradientColors, GradientType gradientType) {
        byte b;
        byte b2;
        byte b3;
        if (9856 != (i & 9856)) {
            PluginExceptionsKt.throwMissingFieldException(i, 9856, GradientStrokeShape$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = str;
        }
        if ((i & 2) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = str2;
        }
        this.LJIILL = (i & 4) == 0 ? false : z;
        if ((i & 8) == 0) {
            LineCap.Companion.getClass();
            b = LineCap.LIZJ;
        } else {
            b = lineCap.LIZ;
        }
        this.LJIILLIIL = b;
        if ((i & 16) == 0) {
            LineJoin.Companion.getClass();
            b2 = LineJoin.LIZJ;
        } else {
            b2 = lineJoin.LIZ;
        }
        this.LJIIZILJ = b2;
        this.LJIJ = (i & 32) == 0 ? 0.0f : f;
        this.LJIJI = (i & 64) == 0 ? C0EU7.LIZ(AnimatedNumber.Companion) : animatedNumber;
        this.LJIJJ = animatedNumber2;
        if ((i & 256) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = list;
        }
        this.LJIL = animatedVector2;
        this.LJJ = animatedVector22;
        if ((i & 2048) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = animatedNumber3;
        }
        if ((i & 4096) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = animatedNumber4;
        }
        this.LJJII = gradientColors;
        if ((i & 16384) == 0) {
            GradientType.Companion.getClass();
            b3 = GradientType.LIZIZ;
        } else {
            b3 = gradientType.LIZ;
        }
        this.LJJIII = b3;
    }
}
