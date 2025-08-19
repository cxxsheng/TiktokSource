package io.github.alexzhirkevich.compottie.internal.animation;

import X.C0EQM;
import X.C0ES0;
import X.C0ESM;
import X.C0ET4;
import X.C0ETT;
import X.C0EV2;
import X.C0EX1;
import X.C368940ERt;
import X.C368970ERw;
import X.C369550EUc;
import X.C370460EXp;
import Y.AObjectS490S0100000_8;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedGradient;
import io.github.alexzhirkevich.compottie.internal.animation.VectorKeyframe;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable(with = C0ES0.class)
/* loaded from: classes54.dex */
public abstract class AnimatedGradient extends C0ET4<C0ETT> {
    public static final Companion Companion = new Companion();
    public int LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 46));

    @Serializable
    public static final class Animated extends AnimatedGradient implements C0EX1 {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LJIIJ = {new ArrayListSerializer(C0ESM.LIZ), null, null};
        public final List<VectorKeyframe> LIZLLL;
        public final Integer LJ;
        public final String LJFF;
        public final Lazy LJI;
        public final Lazy LJII;
        public final Lazy LJIIIIZZ;
        public final C370460EXp<C0ETT, List<Float>, VectorKeyframe> LJIIIZ;

        public static final class Companion {
            public final KSerializer<Animated> serializer() {
                return C368940ERt.LIZ;
            }
        }

        @Override // X.C0EX1
        public final List<VectorKeyframe> LIZLLL() {
            return this.LIZLLL;
        }

        @Override // X.C0ET4
        public final String LJFF() {
            return this.LJFF;
        }

        @Override // X.C0ET8
        public final Integer getIndex() {
            return this.LJ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedGradient
        public final AnimatedGradient LJIIIIZZ() {
            return new Animated(this.LIZLLL, this.LJ, this.LJFF);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return this.LJIIIZ.LIZ(state);
        }

        public Animated(List<VectorKeyframe> keyframes, Integer num, String str) {
            Intrinsics.checkNotNullParameter(keyframes, "keyframes");
            this.LIZLLL = keyframes;
            this.LJ = num;
            this.LJFF = str;
            Lazy lazy = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 50));
            this.LJI = lazy;
            this.LJII = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 51));
            this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 52));
            this.LJIIIZ = new C370460EXp<>(num, keyframes, lazy.getValue(), new Function4() { // from class: X.0ESO
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    AnimatedGradient.Animated animated = this.a;
                    VectorKeyframe BaseKeyframeAnimation = (VectorKeyframe) obj;
                    List s = (List) obj2;
                    List e = (List) obj3;
                    float fFloatValue = ((Float) obj4).floatValue();
                    Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
                    Intrinsics.checkNotNullParameter(s, "s");
                    Intrinsics.checkNotNullParameter(e, "e");
                    float fLIZ = BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue);
                    ((C0ETT) animated.LJII.getValue()).LIZ(animated.LIZIZ, s);
                    ((C0ETT) animated.LJIIIIZZ.getValue()).LIZ(animated.LIZIZ, e);
                    C0ETT c0ett = (C0ETT) animated.LJI.getValue();
                    c0ett.LIZIZ((C0ETT) animated.LJII.getValue(), (C0ETT) animated.LJIIIIZZ.getValue(), fLIZ);
                    return c0ett;
                }
            });
        }

        public Animated(int i, Integer num, String str, List list) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C368940ERt.LIZIZ);
            }
            this.LIZLLL = list;
            if ((i & 2) == 0) {
                this.LJ = null;
            } else {
                this.LJ = num;
            }
            if ((i & 4) == 0) {
                this.LJFF = null;
            } else {
                this.LJFF = str;
            }
            Lazy lazy = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 47));
            this.LJI = lazy;
            this.LJII = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 48));
            this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 49));
            this.LJIIIZ = new C370460EXp<>(this.LJ, list, lazy.getValue(), new Function4() { // from class: X.0ESN
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    AnimatedGradient.Animated animated = this.a;
                    VectorKeyframe BaseKeyframeAnimation = (VectorKeyframe) obj;
                    List s = (List) obj2;
                    List e = (List) obj3;
                    float fFloatValue = ((Float) obj4).floatValue();
                    Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
                    Intrinsics.checkNotNullParameter(s, "s");
                    Intrinsics.checkNotNullParameter(e, "e");
                    float fLIZ = BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue);
                    ((C0ETT) animated.LJII.getValue()).LIZ(animated.LIZIZ, s);
                    ((C0ETT) animated.LJIIIIZZ.getValue()).LIZ(animated.LIZIZ, e);
                    C0ETT c0ett = (C0ETT) animated.LJI.getValue();
                    c0ett.LIZIZ((C0ETT) animated.LJII.getValue(), (C0ETT) animated.LJIIIIZZ.getValue(), fLIZ);
                    return c0ett;
                }
            });
        }
    }

    @Serializable
    public static final class Default extends AnimatedGradient {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LJII = {new ArrayListSerializer(FloatSerializer.INSTANCE), null, null};
        public final List<Float> LIZLLL;
        public final Integer LJ;
        public final String LJFF;
        public final Lazy LJI;

        public static final class Companion {
            public final KSerializer<Default> serializer() {
                return C368970ERw.LIZ;
            }
        }

        @Override // X.C0ET4
        public final String LJFF() {
            return this.LJFF;
        }

        @Override // X.C0ET8
        public final Integer getIndex() {
            return this.LJ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedGradient
        public final AnimatedGradient LJIIIIZZ() {
            return new Default(this.LIZLLL, this.LJ, this.LJFF);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return this.LJI.getValue();
        }

        public Default(List<Float> colorsVector, Integer num, String str) {
            Intrinsics.checkNotNullParameter(colorsVector, "colorsVector");
            this.LIZLLL = colorsVector;
            this.LJ = num;
            this.LJFF = str;
            this.LJI = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 55));
        }

        public Default(int i, Integer num, String str, List list) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C368970ERw.LIZIZ);
            }
            this.LIZLLL = list;
            if ((i & 2) == 0) {
                this.LJ = null;
            } else {
                this.LJ = num;
            }
            if ((i & 4) == 0) {
                this.LJFF = null;
            } else {
                this.LJFF = str;
            }
            this.LJI = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 53));
        }
    }

    @Serializable
    public static final class Slottable extends AnimatedGradient {
        public static final Companion Companion = new Companion();
        public final String LIZLLL;
        public final Integer LJ;
        public final String LJFF;
        public final C0ETT LJI;

        public static final class Companion {
            public final KSerializer<Slottable> serializer() {
                return C0EQM.LIZ;
            }
        }

        @Override // X.C0ET4
        public final String LJFF() {
            return this.LJFF;
        }

        @Override // X.C0ET8
        public final Integer getIndex() {
            return this.LJ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedGradient
        public final AnimatedGradient LJIIIIZZ() {
            return new Slottable(this.LIZLLL, this.LJ, this.LJFF);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Object objLIZIZ;
            Intrinsics.checkNotNullParameter(state, "state");
            C369550EUc c369550EUc = state.LIZ.LIZ.LJIIL;
            String sid = this.LIZLLL;
            c369550EUc.getClass();
            Intrinsics.checkNotNullParameter(sid, "sid");
            C0ET4 c0et4 = (C0ET4) c369550EUc.LIZ(AnimatedGradient.Companion.serializer(), sid);
            if (c0et4 == null || (objLIZIZ = c0et4.LIZIZ(state)) == null) {
                return this.LJI;
            }
            return objLIZIZ;
        }

        public Slottable(String sid, Integer num, String str) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            this.LIZLLL = sid;
            this.LJ = num;
            this.LJFF = str;
            this.LJI = new C0ETT(0);
        }

        public Slottable(int i, Integer num, String str, String str2) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C0EQM.LIZIZ);
            }
            this.LIZLLL = str;
            if ((i & 2) == 0) {
                this.LJ = null;
            } else {
                this.LJ = num;
            }
            if ((i & 4) == 0) {
                this.LJFF = null;
            } else {
                this.LJFF = str2;
            }
            this.LJI = new C0ETT(0);
        }
    }

    public abstract AnimatedGradient LJIIIIZZ();

    public static final class Companion {
        public final KSerializer<AnimatedGradient> serializer() {
            return C0ES0.LIZ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.0ETT, java.lang.Object] */
    @Override // X.C0ET4
    public final C0ETT LJII(Object e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!(e instanceof C0ETT)) {
            if (e instanceof List) {
                C0ETT c0ett = (C0ETT) this.LIZJ.getValue();
                List list = (List) e;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(Float.valueOf(((Number) list.get(i)).floatValue()));
                }
                c0ett.LIZ(this.LIZIZ, arrayList);
                return this.LIZJ.getValue();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to cast ");
            sb.append(e);
            sb.append(" to gradient vector");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return e;
    }
}
