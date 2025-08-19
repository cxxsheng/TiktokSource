package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0EU7;
import X.C0EV2;
import X.C369290ETc;
import X.InterfaceC388360F4l;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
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
public final class SolidStrokeShape extends BaseStrokeShape {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJ = {null, null, null, null, null, null, null, null, new ArrayListSerializer(C369290ETc.LIZ), null};
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final boolean LJIILL;
    public final byte LJIILLIIL;
    public final byte LJIIZILJ;
    public final float LJIJ;
    public final AnimatedNumber LJIJI;
    public final AnimatedNumber LJIJJ;
    public final List<StrokeDash> LJIJJLI;
    public final AnimatedColor LJIL;

    public SolidStrokeShape() {
        throw null;
    }

    public static final class Companion {
        public final KSerializer<SolidStrokeShape> serializer() {
            return SolidStrokeShape$$serializer.LIZ;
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
        String str = this.LJIILIIL;
        String str2 = this.LJIILJJIL;
        boolean z = this.LJIILL;
        byte b = this.LJIILLIIL;
        byte b2 = this.LJIIZILJ;
        float f = this.LJIJ;
        AnimatedNumber animatedNumberLJIIIIZZ = this.LJIJI.LJIIIIZZ();
        AnimatedNumber animatedNumberLJIIIIZZ2 = this.LJIJJ.LJIIIIZZ();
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
        return new SolidStrokeShape(str, str2, z, b, b2, f, animatedNumberLJIIIIZZ, animatedNumberLJIIIIZZ2, arrayList, this.LJIL.LJIIIIZZ());
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.BaseStrokeShape, X.C0EUF
    public final void LJIJJLI(InterfaceC388360F4l drawScope, float[] parentMatrix, float f, C0EV2 state) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        LJJII().LJII(this.LJIL.LIZIZ(state).LIZ);
        super.LJIJJLI(drawScope, parentMatrix, f, state);
    }

    public SolidStrokeShape(String str, String str2, boolean z, byte b, byte b2, float f, AnimatedNumber opacity, AnimatedNumber strokeWidth, List list, AnimatedColor color) {
        Intrinsics.checkNotNullParameter(opacity, "opacity");
        Intrinsics.checkNotNullParameter(strokeWidth, "strokeWidth");
        Intrinsics.checkNotNullParameter(color, "color");
        this.LJIILIIL = str;
        this.LJIILJJIL = str2;
        this.LJIILL = z;
        this.LJIILLIIL = b;
        this.LJIIZILJ = b2;
        this.LJIJ = f;
        this.LJIJI = opacity;
        this.LJIJJ = strokeWidth;
        this.LJIJJLI = list;
        this.LJIL = color;
    }

    public SolidStrokeShape(int i, String str, String str2, boolean z, LineCap lineCap, LineJoin lineJoin, float f, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2, List list, AnimatedColor animatedColor) {
        byte b;
        byte b2;
        if (640 != (i & 640)) {
            PluginExceptionsKt.throwMissingFieldException(i, 640, SolidStrokeShape$$serializer.LIZIZ);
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
        if ((i & 4) == 0) {
            this.LJIILL = false;
        } else {
            this.LJIILL = z;
        }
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
        if ((i & 32) == 0) {
            this.LJIJ = 0.0f;
        } else {
            this.LJIJ = f;
        }
        if ((i & 64) == 0) {
            this.LJIJI = C0EU7.LIZ(AnimatedNumber.Companion);
        } else {
            this.LJIJI = animatedNumber;
        }
        this.LJIJJ = animatedNumber2;
        if ((i & 256) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = list;
        }
        this.LJIL = animatedColor;
    }
}
