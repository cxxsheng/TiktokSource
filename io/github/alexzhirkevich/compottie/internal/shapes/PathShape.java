package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ETO;
import X.C0ETQ;
import X.C0ETR;
import X.C0EUG;
import X.C0EUO;
import X.C0EUZ;
import X.C0EV2;
import X.C0F8Q;
import X.C0F8Z;
import X.C369490ETw;
import X.C370240EWt;
import X.InterfaceC369390ETm;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PathShape implements Shape, InterfaceC369390ETm {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, null, null, null, null, new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(C0F8Q.class), new Annotation[0])};
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Boolean LIZLLL;
    public final AnimatedShape LJ;
    public C0ETO LJFF;
    public final C0F8Q LJI;

    public static final class Companion {
        public final KSerializer<PathShape> serializer() {
            return PathShape$$serializer.LIZ;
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
        return new PathShape(this.LIZ, this.LIZIZ, this.LIZJ, this.LJ.copy());
    }

    @Override // X.InterfaceC369390ETm
    public final C0F8Q LIZJ(C0EV2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJI.reset();
        if (((Boolean) C370240EWt.LIZ(null, state, Boolean.valueOf(this.LIZJ))).booleanValue()) {
            return this.LJI;
        }
        C0ETR.LIZ(this.LJI, this.LJ.LIZIZ(state));
        this.LJI.LJI(1);
        C0ETO c0eto = this.LJFF;
        if (c0eto != null) {
            c0eto.LIZ(this.LJI, state);
        }
        return this.LJI;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final void LJ(String str, C0EUO c0euo) {
        String str2 = this.LIZIZ;
        if (str2 != null && c0euo != null) {
            c0euo.LIZ(C0EUZ.LIZ(str, str2), Reflection.getOrCreateKotlinClass(C369490ETw.class));
        }
    }

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
        this.LJFF = C0ETQ.LIZ(contentsBefore);
    }

    public PathShape(String str, String str2, boolean z, AnimatedShape shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = null;
        this.LJ = shape;
        this.LJI = C0F8Z.LIZ();
    }

    public PathShape(int i, String str, String str2, boolean z, Boolean bool, AnimatedShape animatedShape, C0F8Q c0f8q) {
        if (16 != (i & 16)) {
            PluginExceptionsKt.throwMissingFieldException(i, 16, PathShape$$serializer.LIZIZ);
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
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool;
        }
        this.LJ = animatedShape;
        Boolean bool2 = this.LIZLLL;
        if (bool2 != null) {
            animatedShape.LJ(bool2.booleanValue());
        }
        this.LJFF = null;
        if ((i & 32) == 0) {
            this.LJI = C0F8Z.LIZ();
        } else {
            this.LJI = c0f8q;
        }
    }
}
