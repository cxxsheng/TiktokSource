package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ETP;
import X.C0EUA;
import X.C0EUG;
import X.C0EUO;
import X.C0EUU;
import X.C0EUZ;
import X.C0EV2;
import X.C0F8Q;
import X.C369490ETw;
import X.C369590EUg;
import X.InterfaceC369460ETt;
import X.InterfaceC388360F4l;
import Y.AObjectS490S0100000_8;
import io.github.alexzhirkevich.compottie.internal.shapes.Shape;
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
public final class GroupShape implements Shape, InterfaceC369460ETt {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {null, null, null, new ArrayListSerializer(new SealedClassSerializer("io.github.alexzhirkevich.compottie.internal.shapes.Shape", Reflection.getOrCreateKotlinClass(Shape.class), new KClass[]{Reflection.getOrCreateKotlinClass(EllipseShape.class), Reflection.getOrCreateKotlinClass(FillShape.class), Reflection.getOrCreateKotlinClass(GradientFillShape.class), Reflection.getOrCreateKotlinClass(GradientStrokeShape.class), Reflection.getOrCreateKotlinClass(GroupShape.class), Reflection.getOrCreateKotlinClass(MergePathsShape.class), Reflection.getOrCreateKotlinClass(PathShape.class), Reflection.getOrCreateKotlinClass(PolystarShape.class), Reflection.getOrCreateKotlinClass(RectShape.class), Reflection.getOrCreateKotlinClass(RepeaterShape.class), Reflection.getOrCreateKotlinClass(RoundShape.class), Reflection.getOrCreateKotlinClass(Shape.UnsupportedShape.class), Reflection.getOrCreateKotlinClass(SolidStrokeShape.class), Reflection.getOrCreateKotlinClass(TransformShape.class), Reflection.getOrCreateKotlinClass(TrimPathShape.class)}, new KSerializer[]{EllipseShape$$serializer.LIZ, FillShape$$serializer.LIZ, GradientFillShape$$serializer.LIZ, GradientStrokeShape$$serializer.LIZ, C0ETP.LIZ, MergePathsShape$$serializer.LIZ, PathShape$$serializer.LIZ, PolystarShape$$serializer.LIZ, RectShape$$serializer.LIZ, RepeaterShape$$serializer.LIZ, RoundShape$$serializer.LIZ, Shape$UnsupportedShape$$serializer.LIZ, SolidStrokeShape$$serializer.LIZ, TransformShape$$serializer.LIZ, TrimPathShape$$serializer.LIZ}, new Annotation[]{new GroupShape$Companion$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0("ty")}))};
    public final /* synthetic */ C0EUA LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final List<Shape> LJ;
    public final Lazy LJFF;

    public GroupShape() {
        this(null, 15);
    }

    @Override // X.InterfaceC369390ETm
    public final C0F8Q LIZJ(C0EV2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return this.LIZ.LIZJ(state);
    }

    @Override // X.C0EUF
    public final void LJIILLIIL(InterfaceC388360F4l drawScope, float[] parentMatrix, boolean z, C0EV2 state, C369590EUg outBounds) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        this.LIZ.LJIILLIIL(drawScope, parentMatrix, z, state, outBounds);
    }

    @Override // X.C0EUF
    public final void LJIJJLI(InterfaceC388360F4l drawScope, float[] parentMatrix, float f, C0EV2 state) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ.LJIJJLI(drawScope, parentMatrix, f, state);
    }

    @Override // X.InterfaceC369460ETt
    public final boolean isEmpty() {
        return this.LIZ.isEmpty();
    }

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
        this.LIZ.setContents(contentsBefore, contentsAfter);
    }

    public static final class Companion {
        public final KSerializer<GroupShape> serializer() {
            return C0ETP.LIZ;
        }
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final boolean LIZ() {
        return this.LIZLLL;
    }

    @Override // X.C0EUG
    public final String getName() {
        return this.LIZJ;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final Shape LIZIZ() {
        String str = this.LIZIZ;
        String str2 = this.LIZJ;
        boolean z = this.LIZLLL;
        List<Shape> list = this.LJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Shape) it.next()).LIZIZ());
        }
        return new GroupShape(str, str2, arrayList, z);
    }

    public /* synthetic */ GroupShape(List list, int i) {
        this(null, null, (i & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, false);
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final void LJ(String str, C0EUO c0euo) {
        String str2 = this.LIZJ;
        if (str2 != null) {
            String strLIZ = C0EUZ.LIZ(str, str2);
            if (c0euo != null) {
                c0euo.LIZ(strLIZ, Reflection.getOrCreateKotlinClass(C369490ETw.class));
            }
            Iterator<T> it = this.LJ.iterator();
            while (it.hasNext()) {
                ((Shape) it.next()).LJ(strLIZ, c0euo);
            }
        }
    }

    public GroupShape(String str, String str2, List items, boolean z) {
        Object next;
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator it = items.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0EUU)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.LIZ = new C0EUA(items, null, (C0EUU) (next instanceof C0EUU ? next : null));
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = items;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 31));
    }

    public GroupShape(int i, String str, String str2, boolean z, List list) {
        Object next;
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ETP.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZLLL = false;
        } else {
            this.LIZLLL = z;
        }
        if ((i & 8) == 0) {
            this.LJ = CollectionsKt__CollectionsKt.emptyList();
        } else {
            this.LJ = list;
        }
        this.LJFF = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 30));
        Iterator<T> it = this.LJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0EUU)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.LIZ = new C0EUA(this.LJ, null, (C0EUU) (next instanceof C0EUU ? next : null));
    }
}
