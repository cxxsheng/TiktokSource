package io.github.alexzhirkevich.compottie.internal.animation;

import X.C0ESM;
import X.C369130ESm;
import X.C369250ESy;
import X.InterfaceC370470EXq;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VectorKeyframe implements InterfaceC370470EXq<List<? extends Float>> {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ;
    public final /* synthetic */ C369250ESy<List<Float>> LIZ;
    public final List<Float> LIZIZ;
    public final List<Float> LIZJ;
    public final float LIZLLL;
    public final boolean LJ;
    public final BezierInterpolation LJFF;
    public final BezierInterpolation LJI;
    public final List<Float> LJII;
    public final List<Float> LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<VectorKeyframe> serializer() {
            return C0ESM.LIZ;
        }
    }

    @Override // X.InterfaceC370470EXq
    public final List<? extends Float> getEnd() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC370470EXq
    public final List<? extends Float> getStart() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC370470EXq
    public final float getTime() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC370470EXq
    public final List<? extends Float> LIZ() {
        return this.LIZ.LIZ();
    }

    static {
        FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
        LJIIIZ = new KSerializer[]{new ArrayListSerializer(floatSerializer), new ArrayListSerializer(floatSerializer), null, new C369130ESm(), null, null, new ArrayListSerializer(floatSerializer), new ArrayListSerializer(floatSerializer)};
    }

    public VectorKeyframe(int i, List list, List list2, float f, boolean z, BezierInterpolation bezierInterpolation, BezierInterpolation bezierInterpolation2, List list3, List list4) {
        boolean z2 = z;
        if (4 != (i & 4)) {
            PluginExceptionsKt.throwMissingFieldException(i, 4, C0ESM.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list2;
        }
        this.LIZLLL = f;
        z2 = (i & 8) == 0 ? false : z2;
        this.LJ = z2;
        if ((i & 16) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = bezierInterpolation;
        }
        if ((i & 32) == 0) {
            this.LJI = null;
        } else {
            this.LJI = bezierInterpolation2;
        }
        if ((i & 64) == 0) {
            this.LJII = null;
        } else {
            this.LJII = list3;
        }
        if ((i & 128) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = list4;
        }
        this.LIZ = new C369250ESy<>(this.LIZIZ, this.LIZJ, f, z2, this.LJFF, this.LJI);
    }
}
