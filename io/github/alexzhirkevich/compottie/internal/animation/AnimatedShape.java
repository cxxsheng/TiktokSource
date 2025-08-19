package io.github.alexzhirkevich.compottie.internal.animation;

import X.C0EQK;
import X.C0ES6;
import X.C0ES7;
import X.C0ES8;
import X.C0ESE;
import X.C0ET6;
import X.C0EV2;
import X.C0EX1;
import X.C0F8Q;
import X.C0F8Z;
import X.C0FJY;
import X.C368950ERu;
import X.C369550EUc;
import X.C370460EXp;
import Y.AObjectS17S0000000_8;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape;
import io.github.alexzhirkevich.compottie.internal.animation.BezierKeyframe;
import io.github.alexzhirkevich.compottie.internal.helpers.Bezier;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable(with = C0ES6.class)
/* loaded from: classes54.dex */
public interface AnimatedShape extends C0ET6<C0F8Q> {
    public static final Companion Companion = Companion.LIZ;

    @Serializable
    public static final class Animated implements AnimatedShape, C0ET6, C0EX1 {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LJII = {null, null, new ArrayListSerializer(C0ESE.LIZ)};
        public final String LIZ;
        public final Integer LIZIZ;
        public final List<BezierKeyframe> LIZJ;
        public final C0FJY LIZLLL;
        public final Bezier LJ;
        public final C370460EXp<Bezier, Bezier, BezierKeyframe> LJFF;
        public final C370460EXp<C0F8Q, Bezier, BezierKeyframe> LJI;

        public static final class Companion {
            public final KSerializer<Animated> serializer() {
                return C368950ERu.LIZ;
            }
        }

        @Override // X.C0EX1
        public final List<BezierKeyframe> LIZLLL() {
            return this.LIZJ;
        }

        @Override // X.C0ET8
        public final Integer getIndex() {
            return this.LIZIZ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape
        public final AnimatedShape copy() {
            return new Animated(this.LIZIZ, this.LIZ, this.LIZJ);
        }

        @Override // X.C0ET6
        public final C0F8Q LIZIZ(C0EV2 c0ev2) {
            return C0ES7.LIZ(this, c0ev2);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return this.LJI.LIZ(state);
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape
        public final Bezier LIZJ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return this.LJFF.LIZ(state);
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape
        public final void LJ(boolean z) {
            List<BezierKeyframe> list = this.LIZJ;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                BezierKeyframe bezierKeyframe = list.get(i);
                Bezier bezier = bezierKeyframe.LIZIZ;
                if (bezier != null) {
                    bezier.LIZLLL(z);
                }
                Bezier bezier2 = bezierKeyframe.LIZJ;
                if (bezier2 != null) {
                    bezier2.LIZLLL(z);
                }
            }
        }

        public Animated(Integer num, String str, List keyframes) {
            Intrinsics.checkNotNullParameter(keyframes, "keyframes");
            this.LIZ = str;
            this.LIZIZ = num;
            this.LIZJ = keyframes;
            C0FJY c0fjyLIZ = C0F8Z.LIZ();
            this.LIZLLL = c0fjyLIZ;
            Bezier bezier = new Bezier(0);
            this.LJ = bezier;
            this.LJFF = new C370460EXp<>(num, keyframes, bezier, new Function4() { // from class: X.0ESW
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    AnimatedShape.Animated animated = this.a;
                    BezierKeyframe BaseKeyframeAnimation = (BezierKeyframe) obj;
                    Bezier s = (Bezier) obj2;
                    Bezier e = (Bezier) obj3;
                    float fFloatValue = ((Float) obj4).floatValue();
                    Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
                    Intrinsics.checkNotNullParameter(s, "s");
                    Intrinsics.checkNotNullParameter(e, "e");
                    animated.LJ.LIZIZ(s, e, BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue));
                    return animated.LJ;
                }
            });
            this.LJI = new C370460EXp<>(num, keyframes, c0fjyLIZ, new Function4() { // from class: X.0ESR
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    AnimatedShape.Animated animated = this.a;
                    BezierKeyframe BaseKeyframeAnimation = (BezierKeyframe) obj;
                    Bezier s = (Bezier) obj2;
                    Bezier e = (Bezier) obj3;
                    float fFloatValue = ((Float) obj4).floatValue();
                    Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
                    Intrinsics.checkNotNullParameter(s, "s");
                    Intrinsics.checkNotNullParameter(e, "e");
                    animated.LJ.LIZIZ(s, e, BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue));
                    animated.LJ.LIZJ(animated.LIZLLL);
                    return animated.LIZLLL;
                }
            });
        }

        public Animated(int i, Integer num, String str, List list) {
            if (4 != (i & 4)) {
                PluginExceptionsKt.throwMissingFieldException(i, 4, C368950ERu.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = null;
            } else {
                this.LIZ = str;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = null;
            } else {
                this.LIZIZ = num;
            }
            this.LIZJ = list;
            C0FJY c0fjyLIZ = C0F8Z.LIZ();
            this.LIZLLL = c0fjyLIZ;
            Bezier bezier = new Bezier(0);
            this.LJ = bezier;
            this.LJFF = new C370460EXp<>(this.LIZIZ, list, bezier, new Function4() { // from class: X.0ESV
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    AnimatedShape.Animated animated = this.a;
                    BezierKeyframe BaseKeyframeAnimation = (BezierKeyframe) obj;
                    Bezier s = (Bezier) obj2;
                    Bezier e = (Bezier) obj3;
                    float fFloatValue = ((Float) obj4).floatValue();
                    Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
                    Intrinsics.checkNotNullParameter(s, "s");
                    Intrinsics.checkNotNullParameter(e, "e");
                    animated.LJ.LIZIZ(s, e, BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue));
                    return animated.LJ;
                }
            });
            this.LJI = new C370460EXp<>(this.LIZIZ, list, c0fjyLIZ, new Function4() { // from class: X.0ESQ
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    AnimatedShape.Animated animated = this.a;
                    BezierKeyframe BaseKeyframeAnimation = (BezierKeyframe) obj;
                    Bezier s = (Bezier) obj2;
                    Bezier e = (Bezier) obj3;
                    float fFloatValue = ((Float) obj4).floatValue();
                    Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
                    Intrinsics.checkNotNullParameter(s, "s");
                    Intrinsics.checkNotNullParameter(e, "e");
                    animated.LJ.LIZIZ(s, e, BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue));
                    animated.LJ.LIZJ(animated.LIZLLL);
                    return animated.LIZLLL;
                }
            });
        }
    }

    @Serializable
    public static final class Default implements AnimatedShape {
        public static final Companion Companion = new Companion();
        public final String LIZ;
        public final Integer LIZIZ;
        public final Bezier LIZJ;
        public final C0FJY LIZLLL;

        public static final class Companion {
            public final KSerializer<Default> serializer() {
                return C0ES8.LIZ;
            }
        }

        @Override // X.C0ET8
        public final Integer getIndex() {
            return this.LIZIZ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape
        public final AnimatedShape copy() {
            return new Default(this.LIZ, this.LIZIZ, this.LIZJ);
        }

        @Override // X.C0ET6
        public final C0F8Q LIZIZ(C0EV2 c0ev2) {
            return C0ES7.LIZ(this, c0ev2);
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape
        public final Bezier LIZJ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return this.LIZJ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape
        public final void LJ(boolean z) {
            this.LIZJ.LIZLLL(z);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.LIZJ.LIZJ(this.LIZLLL);
            return this.LIZLLL;
        }

        public Default(String str, Integer num, Bezier bezier) {
            Intrinsics.checkNotNullParameter(bezier, "bezier");
            this.LIZ = str;
            this.LIZIZ = num;
            this.LIZJ = bezier;
            this.LIZLLL = C0F8Z.LIZ();
        }

        public Default(int i, String str, Integer num, Bezier bezier) {
            if (4 != (i & 4)) {
                PluginExceptionsKt.throwMissingFieldException(i, 4, C0ES8.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = null;
            } else {
                this.LIZ = str;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = null;
            } else {
                this.LIZIZ = num;
            }
            this.LIZJ = bezier;
            this.LIZLLL = C0F8Z.LIZ();
        }
    }

    @Serializable
    public static final class Slottable implements AnimatedShape {
        public static final Companion Companion = new Companion();
        public final String LIZ;
        public final Integer LIZIZ;
        public final Bezier LIZJ;
        public final Lazy LIZLLL;

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape
        public final void LJ(boolean z) {
        }

        public static final class Companion {
            public final KSerializer<Slottable> serializer() {
                return C0EQK.LIZ;
            }
        }

        @Override // X.C0ET8
        public final Integer getIndex() {
            return this.LIZIZ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape
        public final AnimatedShape copy() {
            return new Slottable(this.LIZ, this.LIZIZ);
        }

        @Override // X.C0ET6
        public final C0F8Q LIZIZ(C0EV2 c0ev2) {
            return C0ES7.LIZ(this, c0ev2);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Object objLIZIZ;
            Intrinsics.checkNotNullParameter(state, "state");
            C369550EUc c369550EUc = state.LIZ.LIZ.LJIIL;
            String sid = this.LIZ;
            c369550EUc.getClass();
            Intrinsics.checkNotNullParameter(sid, "sid");
            C0ET6 c0et6 = (C0ET6) c369550EUc.LIZ(AnimatedShape.Companion.serializer(), sid);
            if (c0et6 == null || (objLIZIZ = c0et6.LIZIZ(state)) == null) {
                C0F8Q c0f8q = (C0F8Q) this.LIZLLL.getValue();
                c0f8q.reset();
                return c0f8q;
            }
            return objLIZIZ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape
        public final Bezier LIZJ(C0EV2 state) {
            Bezier bezierLIZJ;
            Intrinsics.checkNotNullParameter(state, "state");
            C369550EUc c369550EUc = state.LIZ.LIZ.LJIIL;
            String sid = this.LIZ;
            c369550EUc.getClass();
            Intrinsics.checkNotNullParameter(sid, "sid");
            AnimatedShape animatedShape = (AnimatedShape) c369550EUc.LIZ(AnimatedShape.Companion.serializer(), sid);
            if (animatedShape == null || (bezierLIZJ = animatedShape.LIZJ(state)) == null) {
                return this.LIZJ;
            }
            return bezierLIZJ;
        }

        public Slottable(String sid, Integer num) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            this.LIZ = sid;
            this.LIZIZ = num;
            this.LIZJ = new Bezier(0);
            this.LIZLLL = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(53));
        }

        public Slottable(int i, Integer num, String str) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C0EQK.LIZIZ);
            }
            this.LIZ = str;
            if ((i & 2) == 0) {
                this.LIZIZ = null;
            } else {
                this.LIZIZ = num;
            }
            this.LIZJ = new Bezier(0);
            this.LIZLLL = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(52));
        }
    }

    Bezier LIZJ(C0EV2 c0ev2);

    void LJ(boolean z);

    AnimatedShape copy();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public final KSerializer<AnimatedShape> serializer() {
            return C0ES6.LIZ;
        }
    }
}
