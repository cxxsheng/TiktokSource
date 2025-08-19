package io.github.alexzhirkevich.compottie.internal.assets;

import X.C0ETP;
import X.C0ETX;
import X.C0ETY;
import X.C0EV2;
import X.C0F8Q;
import X.C369520ETz;
import X.InterfaceC369350ETi;
import X.InterfaceC372460EcD;
import X.InterfaceC388360F4l;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.helpers.Transform;
import io.github.alexzhirkevich.compottie.internal.layers.PrecompositionLayer;
import io.github.alexzhirkevich.compottie.internal.shapes.EllipseShape;
import io.github.alexzhirkevich.compottie.internal.shapes.EllipseShape$$serializer;
import io.github.alexzhirkevich.compottie.internal.shapes.FillShape;
import io.github.alexzhirkevich.compottie.internal.shapes.FillShape$$serializer;
import io.github.alexzhirkevich.compottie.internal.shapes.GradientFillShape;
import io.github.alexzhirkevich.compottie.internal.shapes.GradientFillShape$$serializer;
import io.github.alexzhirkevich.compottie.internal.shapes.GradientStrokeShape;
import io.github.alexzhirkevich.compottie.internal.shapes.GradientStrokeShape$$serializer;
import io.github.alexzhirkevich.compottie.internal.shapes.GroupShape;
import io.github.alexzhirkevich.compottie.internal.shapes.MergePathsShape;
import io.github.alexzhirkevich.compottie.internal.shapes.MergePathsShape$$serializer;
import io.github.alexzhirkevich.compottie.internal.shapes.PathShape;
import io.github.alexzhirkevich.compottie.internal.shapes.PathShape$$serializer;
import io.github.alexzhirkevich.compottie.internal.shapes.PolystarShape;
import io.github.alexzhirkevich.compottie.internal.shapes.PolystarShape$$serializer;
import io.github.alexzhirkevich.compottie.internal.shapes.RectShape;
import io.github.alexzhirkevich.compottie.internal.shapes.RectShape$$serializer;
import io.github.alexzhirkevich.compottie.internal.shapes.RepeaterShape;
import io.github.alexzhirkevich.compottie.internal.shapes.RepeaterShape$$serializer;
import io.github.alexzhirkevich.compottie.internal.shapes.RoundShape;
import io.github.alexzhirkevich.compottie.internal.shapes.RoundShape$$serializer;
import io.github.alexzhirkevich.compottie.internal.shapes.Shape;
import io.github.alexzhirkevich.compottie.internal.shapes.Shape$UnsupportedShape$$serializer;
import io.github.alexzhirkevich.compottie.internal.shapes.SolidStrokeShape;
import io.github.alexzhirkevich.compottie.internal.shapes.SolidStrokeShape$$serializer;
import io.github.alexzhirkevich.compottie.internal.shapes.TransformShape;
import io.github.alexzhirkevich.compottie.internal.shapes.TransformShape$$serializer;
import io.github.alexzhirkevich.compottie.internal.shapes.TrimPathShape;
import io.github.alexzhirkevich.compottie.internal.shapes.TrimPathShape$$serializer;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.json.JsonClassDiscriminator;

@Serializable(with = C0ETY.class)
/* loaded from: classes54.dex */
public interface CharacterPath {
    public static final Companion Companion = Companion.LIZ;

    @Serializable
    public static final class Precomp implements CharacterPath {
        public static final Companion Companion = new Companion();
        public final String LIZ;
        public final Transform LIZIZ;
        public final Float LIZJ;
        public final Float LIZLLL;
        public final float LJ;
        public final PrecompositionLayer LJFF;

        public static final class Companion {
            public final KSerializer<Precomp> serializer() {
                return C369520ETz.LIZ;
            }
        }

        public Precomp() {
            this(null, new Transform(0), null, null, 1.0f);
        }

        @Override // io.github.alexzhirkevich.compottie.internal.assets.CharacterPath
        public final CharacterPath copy() {
            return new Precomp(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
        }

        public Precomp(String str, Transform transform, Float f, Float f2, float f3) {
            PrecompositionLayer precompositionLayer;
            Intrinsics.checkNotNullParameter(transform, "transform");
            this.LIZ = str;
            this.LIZIZ = transform;
            this.LIZJ = f;
            this.LIZLLL = f2;
            this.LJ = f3;
            if (str != null) {
                precompositionLayer = new PrecompositionLayer(str, f, f2, f3, transform);
            } else {
                precompositionLayer = null;
            }
            this.LJFF = precompositionLayer;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.assets.CharacterPath
        public final void LIZ(InterfaceC388360F4l scope, C0EV2 state, float[] parentMatrix, InterfaceC369350ETi strokePaint, InterfaceC369350ETi fillPaint) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
            Intrinsics.checkNotNullParameter(strokePaint, "strokePaint");
            Intrinsics.checkNotNullParameter(fillPaint, "fillPaint");
            PrecompositionLayer precompositionLayer = this.LJFF;
            if (precompositionLayer != null) {
                precompositionLayer.LJIJJLI(scope, parentMatrix, 1.0f, state);
            }
        }

        public Precomp(int i, String str, Transform transform, Float f, Float f2, float f3, PrecompositionLayer precompositionLayer) {
            float f4 = f3;
            Transform transform2 = transform;
            int i2 = 0;
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C369520ETz.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = null;
            } else {
                this.LIZ = str;
            }
            transform2 = (i & 2) == 0 ? new Transform(i2) : transform2;
            this.LIZIZ = transform2;
            if ((i & 4) == 0) {
                this.LIZJ = null;
            } else {
                this.LIZJ = f;
            }
            if ((i & 8) == 0) {
                this.LIZLLL = null;
            } else {
                this.LIZLLL = f2;
            }
            f4 = (i & 16) == 0 ? 1.0f : f4;
            this.LJ = f4;
            if ((i & 32) == 0) {
                String str2 = this.LIZ;
                this.LJFF = str2 != null ? new PrecompositionLayer(str2, this.LIZJ, this.LIZLLL, f4, transform2) : null;
            } else {
                this.LJFF = precompositionLayer;
            }
        }
    }

    @Serializable
    public static final class Shapes implements CharacterPath {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LIZJ;
        public final List<Shape> LIZ;
        public final GroupShape LIZIZ;

        public static final class Companion {
            public final KSerializer<Shapes> serializer() {
                return C0ETX.LIZ;
            }
        }

        @Override // io.github.alexzhirkevich.compottie.internal.assets.CharacterPath
        public final CharacterPath copy() {
            List<Shape> list = this.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Shape) it.next()).LIZIZ());
            }
            return new Shapes(arrayList);
        }

        static {
            final String str = "ty";
            LIZJ = new KSerializer[]{new ArrayListSerializer(new SealedClassSerializer("io.github.alexzhirkevich.compottie.internal.shapes.Shape", Reflection.getOrCreateKotlinClass(Shape.class), new KClass[]{Reflection.getOrCreateKotlinClass(EllipseShape.class), Reflection.getOrCreateKotlinClass(FillShape.class), Reflection.getOrCreateKotlinClass(GradientFillShape.class), Reflection.getOrCreateKotlinClass(GradientStrokeShape.class), Reflection.getOrCreateKotlinClass(GroupShape.class), Reflection.getOrCreateKotlinClass(MergePathsShape.class), Reflection.getOrCreateKotlinClass(PathShape.class), Reflection.getOrCreateKotlinClass(PolystarShape.class), Reflection.getOrCreateKotlinClass(RectShape.class), Reflection.getOrCreateKotlinClass(RepeaterShape.class), Reflection.getOrCreateKotlinClass(RoundShape.class), Reflection.getOrCreateKotlinClass(Shape.UnsupportedShape.class), Reflection.getOrCreateKotlinClass(SolidStrokeShape.class), Reflection.getOrCreateKotlinClass(TransformShape.class), Reflection.getOrCreateKotlinClass(TrimPathShape.class)}, new KSerializer[]{EllipseShape$$serializer.LIZ, FillShape$$serializer.LIZ, GradientFillShape$$serializer.LIZ, GradientStrokeShape$$serializer.LIZ, C0ETP.LIZ, MergePathsShape$$serializer.LIZ, PathShape$$serializer.LIZ, PolystarShape$$serializer.LIZ, RectShape$$serializer.LIZ, RepeaterShape$$serializer.LIZ, RoundShape$$serializer.LIZ, Shape$UnsupportedShape$$serializer.LIZ, SolidStrokeShape$$serializer.LIZ, TransformShape$$serializer.LIZ, TrimPathShape$$serializer.LIZ}, new Annotation[]{new JsonClassDiscriminator(str) { // from class: io.github.alexzhirkevich.compottie.internal.assets.CharacterPath$Shapes$Companion$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0
                public final /* synthetic */ String discriminator;

                {
                    Intrinsics.checkNotNullParameter(str, "discriminator");
                    this.discriminator = str;
                }

                @Override // java.lang.annotation.Annotation
                public final /* synthetic */ Class annotationType() {
                    return JsonClassDiscriminator.class;
                }

                @Override // kotlinx.serialization.json.JsonClassDiscriminator
                public final /* synthetic */ String discriminator() {
                    return this.discriminator;
                }

                @Override // java.lang.annotation.Annotation
                public final boolean equals(Object obj) {
                    return (obj instanceof JsonClassDiscriminator) && Intrinsics.areEqual(discriminator(), ((JsonClassDiscriminator) obj).discriminator());
                }

                @Override // java.lang.annotation.Annotation
                public final int hashCode() {
                    return this.discriminator.hashCode() ^ 707790692;
                }

                @Override // java.lang.annotation.Annotation
                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=");
                    sb.append(this.discriminator);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }
            }})), null};
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Shapes(List<? extends Shape> shapes) {
            Intrinsics.checkNotNullParameter(shapes, "shapes");
            this.LIZ = shapes;
            this.LIZIZ = new GroupShape(shapes, 7);
        }

        public Shapes(int i, List list, GroupShape groupShape) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C0ETX.LIZIZ);
            }
            this.LIZ = list;
            if ((i & 2) == 0) {
                this.LIZIZ = new GroupShape(list, 7);
            } else {
                this.LIZIZ = groupShape;
            }
        }

        @Override // io.github.alexzhirkevich.compottie.internal.assets.CharacterPath
        public final void LIZ(InterfaceC388360F4l scope, C0EV2 state, float[] parentMatrix, InterfaceC369350ETi strokePaint, InterfaceC369350ETi fillPaint) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
            Intrinsics.checkNotNullParameter(strokePaint, "strokePaint");
            Intrinsics.checkNotNullParameter(fillPaint, "fillPaint");
            C0F8Q c0f8qLIZJ = this.LIZIZ.LIZJ(state);
            c0f8qLIZJ.LJFF(parentMatrix);
            InterfaceC372460EcD canvas = scope.LJJIJ().getCanvas();
            canvas.LJIILLIIL(c0f8qLIZJ, fillPaint);
            if (strokePaint.getStrokeWidth() > 0.0f) {
                canvas.LJIILLIIL(c0f8qLIZJ, strokePaint);
            }
        }
    }

    void LIZ(InterfaceC388360F4l interfaceC388360F4l, C0EV2 c0ev2, float[] fArr, InterfaceC369350ETi interfaceC369350ETi, InterfaceC369350ETi interfaceC369350ETi2);

    CharacterPath copy();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public final KSerializer<CharacterPath> serializer() {
            return new C0ETY();
        }
    }
}
