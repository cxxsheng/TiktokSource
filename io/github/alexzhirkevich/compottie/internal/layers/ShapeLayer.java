package io.github.alexzhirkevich.compottie.internal.layers;

import X.C0ETP;
import X.C0EU1;
import X.C0EUA;
import X.C0EUM;
import X.C0EUN;
import X.C0EUO;
import X.C0EUP;
import X.C0EUU;
import X.C0EUW;
import X.C0EV2;
import X.C369130ESm;
import X.C369370ETk;
import X.C369590EUg;
import X.InterfaceC388360F4l;
import Y.AObjectS490S0100000_8;
import io.github.alexzhirkevich.compottie.internal.effects.LayerEffect;
import io.github.alexzhirkevich.compottie.internal.helpers.LottieBlendMode;
import io.github.alexzhirkevich.compottie.internal.helpers.Mask;
import io.github.alexzhirkevich.compottie.internal.helpers.MatteMode;
import io.github.alexzhirkevich.compottie.internal.helpers.Transform;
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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ShapeLayer extends C0EUN {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJIZ = {null, new C369130ESm(), null, null, null, null, null, null, new ArrayListSerializer(LayerEffect.Companion.serializer()), null, null, null, null, new C369130ESm(), null, new ArrayListSerializer(C0EUP.LIZ), null, new ArrayListSerializer(new SealedClassSerializer("io.github.alexzhirkevich.compottie.internal.shapes.Shape", Reflection.getOrCreateKotlinClass(Shape.class), new KClass[]{Reflection.getOrCreateKotlinClass(EllipseShape.class), Reflection.getOrCreateKotlinClass(FillShape.class), Reflection.getOrCreateKotlinClass(GradientFillShape.class), Reflection.getOrCreateKotlinClass(GradientStrokeShape.class), Reflection.getOrCreateKotlinClass(GroupShape.class), Reflection.getOrCreateKotlinClass(MergePathsShape.class), Reflection.getOrCreateKotlinClass(PathShape.class), Reflection.getOrCreateKotlinClass(PolystarShape.class), Reflection.getOrCreateKotlinClass(RectShape.class), Reflection.getOrCreateKotlinClass(RepeaterShape.class), Reflection.getOrCreateKotlinClass(RoundShape.class), Reflection.getOrCreateKotlinClass(Shape.UnsupportedShape.class), Reflection.getOrCreateKotlinClass(SolidStrokeShape.class), Reflection.getOrCreateKotlinClass(TransformShape.class), Reflection.getOrCreateKotlinClass(TrimPathShape.class)}, new KSerializer[]{EllipseShape$$serializer.LIZ, FillShape$$serializer.LIZ, GradientFillShape$$serializer.LIZ, GradientStrokeShape$$serializer.LIZ, C0ETP.LIZ, MergePathsShape$$serializer.LIZ, PathShape$$serializer.LIZ, PolystarShape$$serializer.LIZ, RectShape$$serializer.LIZ, RepeaterShape$$serializer.LIZ, RoundShape$$serializer.LIZ, Shape$UnsupportedShape$$serializer.LIZ, SolidStrokeShape$$serializer.LIZ, TransformShape$$serializer.LIZ, TrimPathShape$$serializer.LIZ}, new Annotation[]{new ShapeLayer$Companion$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0("ty")}))};
    public final Transform LJIJI;
    public final boolean LJIJJ;
    public final Integer LJIJJLI;
    public final byte LJIL;
    public final Float LJJ;
    public final Float LJJI;
    public final Float LJJIFFI;
    public final String LJJII;
    public List<? extends LayerEffect> LJJIII;
    public final float LJJIIJ;
    public final Integer LJJIIJZLJL;
    public final MatteMode LJJIIZ;
    public final Integer LJJIIZI;
    public final Boolean LJJIJ;
    public final boolean LJJIJIIJI;
    public final List<Mask> LJJIJIIJIL;
    public final Boolean LJJIJIL;
    public final List<Shape> LJJIJL;
    public final Lazy LJJIJLIJ;
    public final C0EUA LJJIL;

    public ShapeLayer() {
        throw null;
    }

    public static final class Companion {
        public final KSerializer<ShapeLayer> serializer() {
            return C369370ETk.LIZ;
        }
    }

    @Override // X.C0EUM
    public final boolean LIZ() {
        return this.LJJIJIIJI;
    }

    @Override // X.C0EUM
    public final boolean LJI() {
        return this.LJIJJ;
    }

    @Override // X.C0EUM
    public final float LJIIIIZZ() {
        return this.LJJIIJ;
    }

    @Override // X.C0EUM
    public final MatteMode LJIIIZ() {
        return this.LJJIIZ;
    }

    @Override // X.C0EUM
    public final Integer LJIIJ() {
        return this.LJJIIZI;
    }

    @Override // X.C0EUM
    public final Float LJIIJJI() {
        return this.LJJI;
    }

    @Override // X.C0EUM
    public final Boolean LJIILIIL() {
        return this.LJJIJ;
    }

    @Override // X.C0EUM
    public final List<Mask> LJIILL() {
        return this.LJJIJIIJIL;
    }

    @Override // X.C0EUM
    public final Transform LJIIZILJ() {
        return this.LJIJI;
    }

    @Override // X.C0EUM
    public final Boolean LJIJI() {
        return this.LJJIJIL;
    }

    @Override // X.C0EUM
    public final byte LJIJJ() {
        return this.LJIL;
    }

    @Override // X.C0EUM
    public final Float LJIL() {
        return this.LJJ;
    }

    @Override // X.C0EUM
    public final List<LayerEffect> getEffects() {
        return this.LJJIII;
    }

    @Override // X.C0EUM
    public final Integer getIndex() {
        return this.LJIJJLI;
    }

    @Override // X.C0EUG
    public final String getName() {
        return this.LJJII;
    }

    @Override // X.C0EUM
    public final Integer getParent() {
        return this.LJJIIJZLJL;
    }

    @Override // X.C0EUM
    public final Float getStartTime() {
        return this.LJJIFFI;
    }

    @Override // X.C0EUM
    public final C0EUM LIZIZ() {
        ArrayList arrayList;
        Transform transformLJJIJIIJI = this.LJIJI.LJJIJIIJI();
        boolean z = this.LJIJJ;
        Integer num = this.LJIJJLI;
        byte b = this.LJIL;
        Float f = this.LJJ;
        Float f2 = this.LJJI;
        Float f3 = this.LJJIFFI;
        String str = this.LJJII;
        List<? extends LayerEffect> list = this.LJJIII;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((LayerEffect) it.next()).LIZIZ());
        }
        float f4 = this.LJJIIJ;
        Integer num2 = this.LJJIIJZLJL;
        MatteMode matteMode = this.LJJIIZ;
        Integer num3 = this.LJJIIZI;
        Boolean bool = this.LJJIJ;
        boolean z2 = this.LJJIJIIJI;
        List<Mask> list2 = this.LJJIJIIJIL;
        if (list2 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(((Mask) it2.next()).LIZ());
            }
        } else {
            arrayList = null;
        }
        Boolean bool2 = this.LJJIJIL;
        List<Shape> list3 = this.LJJIJL;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Shape) it3.next()).LIZIZ());
        }
        return new ShapeLayer(transformLJJIJIIJI, z, num, b, f, f2, f3, str, arrayList2, f4, num2, matteMode, num3, bool, z2, arrayList, bool2, arrayList3);
    }

    @Override // X.C0EUM
    public final void setEffects(List<? extends LayerEffect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJJIII = list;
    }

    @Override // X.C0EUN, X.C0EUM
    public final C0EU1 LJII(C0EUW c0euw, C0EV2 state) {
        C0EUO c0euo;
        Intrinsics.checkNotNullParameter(state, "state");
        C0EU1 c0eu1LJII = super.LJII(c0euw, state);
        List<Shape> list = this.LJJIJL;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Shape shape = list.get(i);
            if (c0eu1LJII instanceof C0EUO) {
                c0euo = (C0EUO) c0eu1LJII;
            } else {
                c0euo = null;
            }
            shape.LJ(null, c0euo);
        }
        return c0eu1LJII;
    }

    @Override // X.C0EUN
    public final void LJJIFFI(InterfaceC388360F4l drawScope, float[] parentMatrix, float f, C0EV2 state) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJJIL.LJIJJLI(drawScope, parentMatrix, f, state);
    }

    @Override // X.C0EUN, X.C0EUF
    public final void LJIILLIIL(InterfaceC388360F4l drawScope, float[] parentMatrix, boolean z, C0EV2 state, C369590EUg outBounds) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        super.LJIILLIIL(drawScope, parentMatrix, z, state, outBounds);
        this.LJJIL.LJIILLIIL(drawScope, this.LIZIZ, z, state, outBounds);
    }

    public ShapeLayer(Transform transform, boolean z, Integer num, byte b, Float f, Float f2, Float f3, String str, List effects, float f4, Integer num2, MatteMode matteMode, Integer num3, Boolean bool, boolean z2, List list, Boolean bool2, List shapes) {
        Object next;
        Intrinsics.checkNotNullParameter(transform, "transform");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(shapes, "shapes");
        this.LJIJI = transform;
        this.LJIJJ = z;
        this.LJIJJLI = num;
        this.LJIL = b;
        this.LJJ = f;
        this.LJJI = f2;
        this.LJJIFFI = f3;
        this.LJJII = str;
        this.LJJIII = effects;
        this.LJJIIJ = f4;
        this.LJJIIJZLJL = num2;
        this.LJJIIZ = matteMode;
        this.LJJIIZI = num3;
        this.LJJIJ = bool;
        this.LJJIJIIJI = z2;
        this.LJJIJIIJIL = list;
        this.LJJIJIL = bool2;
        this.LJJIJL = shapes;
        this.LJJIJLIJ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 25));
        Iterator it = shapes.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof TransformShape) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0EUA c0eua = new C0EUA(shapes, null, (C0EUU) (next instanceof TransformShape ? next : null));
        c0eua.setContents(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        this.LJJIL = c0eua;
    }

    public ShapeLayer(int i, Transform transform, boolean z, Integer num, LottieBlendMode lottieBlendMode, Float f, Float f2, Float f3, String str, List list, float f4, Integer num2, MatteMode matteMode, Integer num3, Boolean bool, boolean z2, List list2, Boolean bool2, List list3) {
        Object next;
        float f5 = f4;
        List listEmptyList = list3;
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C369370ETk.LIZIZ);
        }
        this.LJIJI = (i & 1) == 0 ? new Transform(0) : transform;
        if ((i & 2) == 0) {
            this.LJIJJ = false;
        } else {
            this.LJIJJ = z;
        }
        if ((i & 4) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = num;
        }
        if ((i & 8) == 0) {
            LottieBlendMode.Companion.getClass();
            this.LJIL = (byte) 0;
        } else {
            this.LJIL = lottieBlendMode.LIZ;
        }
        if ((i & 16) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = f;
        }
        if ((i & 32) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = f2;
        }
        if ((i & 64) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = f3;
        }
        if ((i & 128) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = str;
        }
        this.LJJIII = (i & 256) == 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        this.LJJIIJ = (i & 512) == 0 ? 1.0f : f5;
        if ((i & 1024) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = num2;
        }
        if ((i & 2048) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = matteMode;
        }
        if ((i & 4096) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = num3;
        }
        if ((i & 8192) == 0) {
            this.LJJIJ = null;
        } else {
            this.LJJIJ = bool;
        }
        if ((i & 16384) == 0) {
            this.LJJIJIIJI = false;
        } else {
            this.LJJIJIIJI = z2;
        }
        if ((32768 & i) == 0) {
            this.LJJIJIIJIL = null;
        } else {
            this.LJJIJIIJIL = list2;
        }
        if ((65536 & i) == 0) {
            this.LJJIJIL = null;
        } else {
            this.LJJIJIL = bool2;
        }
        listEmptyList = (i & 131072) == 0 ? CollectionsKt__CollectionsKt.emptyList() : listEmptyList;
        this.LJJIJL = listEmptyList;
        this.LJJIJLIJ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 24));
        Iterator it = listEmptyList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof TransformShape) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0EUA c0eua = new C0EUA(listEmptyList, null, (C0EUU) (next instanceof TransformShape ? next : null));
        c0eua.setContents(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        this.LJJIL = c0eua;
    }
}
