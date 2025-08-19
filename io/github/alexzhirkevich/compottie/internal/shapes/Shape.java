package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ETP;
import X.C0EUG;
import X.C0EUO;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.json.JsonClassDiscriminator;

@JsonClassDiscriminator(discriminator = "ty")
@Serializable
/* loaded from: classes54.dex */
public interface Shape extends C0EUG {
    public static final Companion Companion = Companion.LIZ;

    @Serializable
    public static final class UnsupportedShape implements Shape {
        public static final Companion Companion = new Companion();

        @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
        public final void LJ(String str, C0EUO c0euo) {
        }

        @Override // X.C0EUG
        public final String getName() {
            return null;
        }

        @Override // X.C0EUG
        public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
            Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
            Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
        }

        public static final class Companion {
            public final KSerializer<UnsupportedShape> serializer() {
                return Shape$UnsupportedShape$$serializer.LIZ;
            }
        }

        public UnsupportedShape() {
        }

        @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
        public final Shape LIZIZ() {
            return new UnsupportedShape();
        }

        public UnsupportedShape(int i) {
        }
    }

    boolean LIZ();

    Shape LIZIZ();

    void LJ(String str, C0EUO c0euo);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public final KSerializer<Shape> serializer() {
            return new SealedClassSerializer("io.github.alexzhirkevich.compottie.internal.shapes.Shape", Reflection.getOrCreateKotlinClass(Shape.class), new KClass[]{Reflection.getOrCreateKotlinClass(EllipseShape.class), Reflection.getOrCreateKotlinClass(FillShape.class), Reflection.getOrCreateKotlinClass(GradientFillShape.class), Reflection.getOrCreateKotlinClass(GradientStrokeShape.class), Reflection.getOrCreateKotlinClass(GroupShape.class), Reflection.getOrCreateKotlinClass(MergePathsShape.class), Reflection.getOrCreateKotlinClass(PathShape.class), Reflection.getOrCreateKotlinClass(PolystarShape.class), Reflection.getOrCreateKotlinClass(RectShape.class), Reflection.getOrCreateKotlinClass(RepeaterShape.class), Reflection.getOrCreateKotlinClass(RoundShape.class), Reflection.getOrCreateKotlinClass(UnsupportedShape.class), Reflection.getOrCreateKotlinClass(SolidStrokeShape.class), Reflection.getOrCreateKotlinClass(TransformShape.class), Reflection.getOrCreateKotlinClass(TrimPathShape.class)}, new KSerializer[]{EllipseShape$$serializer.LIZ, FillShape$$serializer.LIZ, GradientFillShape$$serializer.LIZ, GradientStrokeShape$$serializer.LIZ, C0ETP.LIZ, MergePathsShape$$serializer.LIZ, PathShape$$serializer.LIZ, PolystarShape$$serializer.LIZ, RectShape$$serializer.LIZ, RepeaterShape$$serializer.LIZ, RoundShape$$serializer.LIZ, Shape$UnsupportedShape$$serializer.LIZ, SolidStrokeShape$$serializer.LIZ, TransformShape$$serializer.LIZ, TrimPathShape$$serializer.LIZ}, new Annotation[]{new Shape$UnsupportedShape$$serializer$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0("ty")});
        }
    }
}
