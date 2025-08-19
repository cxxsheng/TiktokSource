package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0EUG;
import X.C0EUO;
import X.C0EUZ;
import X.C369490ETw;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.helpers.TrimPathType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TrimPathShape implements Shape {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final AnimatedNumber LIZLLL;
    public final AnimatedNumber LJ;
    public final AnimatedNumber LJFF;
    public final byte LJI;

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
    }

    public static final class Companion {
        public final KSerializer<TrimPathShape> serializer() {
            return TrimPathShape$$serializer.LIZ;
        }
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final boolean LIZ() {
        return this.LIZJ;
    }

    @Override // X.C0EUG
    public final String getName() {
        return this.LIZ;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final Shape LIZIZ() {
        return new TrimPathShape(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL.LJIIIIZZ(), this.LJ.LJIIIIZZ(), this.LJFF.LJIIIIZZ(), this.LJI);
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final void LJ(String str, C0EUO c0euo) {
        String str2 = this.LIZ;
        if (str2 != null && c0euo != null) {
            c0euo.LIZ(C0EUZ.LIZ(str, str2), Reflection.getOrCreateKotlinClass(C369490ETw.class));
        }
    }

    public TrimPathShape(String str, String str2, boolean z, AnimatedNumber start, AnimatedNumber end, AnimatedNumber offset, byte b) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(offset, "offset");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = start;
        this.LJ = end;
        this.LJFF = offset;
        this.LJI = b;
    }

    public TrimPathShape(int i, String str, String str2, boolean z, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2, AnimatedNumber animatedNumber3, TrimPathType trimPathType) {
        byte b;
        if (56 != (i & 56)) {
            PluginExceptionsKt.throwMissingFieldException(i, 56, TrimPathShape$$serializer.LIZIZ);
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
        this.LIZLLL = animatedNumber;
        this.LJ = animatedNumber2;
        this.LJFF = animatedNumber3;
        if ((i & 64) == 0) {
            TrimPathType.Companion.getClass();
            b = TrimPathType.LIZIZ;
        } else {
            b = trimPathType.LIZ;
        }
        this.LJI = b;
    }
}
