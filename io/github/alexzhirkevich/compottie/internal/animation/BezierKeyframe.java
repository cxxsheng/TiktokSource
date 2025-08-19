package io.github.alexzhirkevich.compottie.internal.animation;

import X.C0ESE;
import X.C369130ESm;
import X.C369250ESy;
import X.InterfaceC370470EXq;
import io.github.alexzhirkevich.compottie.internal.helpers.Bezier;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonTransformingSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class BezierKeyframe implements InterfaceC370470EXq<Bezier> {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {new JsonTransformingSerializer<Bezier>() { // from class: X.0ESF
        {
            Bezier.Companion.serializer();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.serialization.json.JsonTransformingSerializer
        public final JsonElement transformDeserialize(JsonElement element) {
            Intrinsics.checkNotNullParameter(element, "element");
            if (element instanceof JsonArray) {
                return (JsonElement) CollectionsKt___CollectionsKt.first((List) element);
            }
            return element;
        }
    }, new JsonTransformingSerializer<Bezier>() { // from class: X.0ESF
        {
            Bezier.Companion.serializer();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.serialization.json.JsonTransformingSerializer
        public final JsonElement transformDeserialize(JsonElement element) {
            Intrinsics.checkNotNullParameter(element, "element");
            if (element instanceof JsonArray) {
                return (JsonElement) CollectionsKt___CollectionsKt.first((List) element);
            }
            return element;
        }
    }, null, new C369130ESm(), null, null};
    public final /* synthetic */ C369250ESy<Bezier> LIZ;
    public final Bezier LIZIZ;
    public final Bezier LIZJ;
    public final float LIZLLL;
    public final boolean LJ;
    public final BezierInterpolation LJFF;
    public final BezierInterpolation LJI;

    public static final class Companion {
        public final KSerializer<BezierKeyframe> serializer() {
            return C0ESE.LIZ;
        }
    }

    @Override // X.InterfaceC370470EXq
    public final Bezier getEnd() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC370470EXq
    public final Bezier getStart() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC370470EXq
    public final float getTime() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC370470EXq
    public final Bezier LIZ() {
        return this.LIZ.LIZ();
    }

    public BezierKeyframe(int i, Bezier bezier, Bezier bezier2, float f, boolean z, BezierInterpolation bezierInterpolation, BezierInterpolation bezierInterpolation2) {
        boolean z2 = z;
        if (4 != (i & 4)) {
            PluginExceptionsKt.throwMissingFieldException(i, 4, C0ESE.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bezier;
        }
        if ((i & 2) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bezier2;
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
        this.LIZ = new C369250ESy<>(this.LIZIZ, this.LIZJ, f, z2, this.LJFF, this.LJI);
    }
}
