package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0EUG;
import X.C0EUO;
import X.C0EUZ;
import X.C369490ETw;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RoundShape implements Shape {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final AnimatedNumber LIZLLL;

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
    }

    public static final class Companion {
        public final KSerializer<RoundShape> serializer() {
            return RoundShape$$serializer.LIZ;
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
        return new RoundShape(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL.LJIIIIZZ());
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final void LJ(String str, C0EUO c0euo) {
        String str2 = this.LIZIZ;
        if (str2 != null && c0euo != null) {
            c0euo.LIZ(C0EUZ.LIZ(str, str2), Reflection.getOrCreateKotlinClass(C369490ETw.class));
        }
    }

    public RoundShape(String str, String str2, boolean z, AnimatedNumber radius) {
        Intrinsics.checkNotNullParameter(radius, "radius");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = radius;
    }

    public RoundShape(int i, String str, String str2, boolean z, AnimatedNumber animatedNumber) {
        if (8 != (i & 8)) {
            PluginExceptionsKt.throwMissingFieldException(i, 8, RoundShape$$serializer.LIZIZ);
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
    }
}
