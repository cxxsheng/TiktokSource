package io.github.alexzhirkevich.compottie.internal.animation;

import X.C0EQO;
import X.C0ES4;
import X.C0ES9;
import X.C0ESA;
import X.C0ESM;
import X.C0ET4;
import X.C0ET5;
import X.C0EU8;
import X.C0EUE;
import X.C0EV2;
import X.C0EX1;
import X.C0EX3;
import X.C0EYM;
import X.C0F8Q;
import X.C0F8Z;
import X.C368960ERv;
import X.C369550EUc;
import X.C370460EXp;
import X.InterfaceC369020ESb;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import io.github.alexzhirkevich.compottie.internal.animation.VectorKeyframe;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable(with = C0ES4.class)
/* loaded from: classes54.dex */
public abstract class AnimatedVector2 extends C0ET5<C0EYM> {
    public static final Companion Companion = new Companion();

    @Serializable
    public static final class Animated extends AnimatedVector2 implements C0EX1 {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LJII = {new ArrayListSerializer(C0ESM.LIZ), null, null, new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(C0F8Q.class), new Annotation[0]), new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(InterfaceC369020ESb.class), new Annotation[0])};
        public final List<VectorKeyframe> LIZIZ;
        public final String LIZJ;
        public final Integer LIZLLL;
        public final C0F8Q LJ;
        public final InterfaceC369020ESb LJFF;
        public final C370460EXp<C0EYM, List<Float>, VectorKeyframe> LJI;

        public static final class Companion {
            public final KSerializer<Animated> serializer() {
                return C0ESA.LIZ;
            }
        }

        @Override // X.C0EX1
        public final List<VectorKeyframe> LIZLLL() {
            return this.LIZIZ;
        }

        @Override // X.C0ET4
        public final String LJFF() {
            return this.LIZJ;
        }

        @Override // X.C0ET8
        public final Integer getIndex() {
            return this.LIZLLL;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2
        public final AnimatedVector2 LJIIIIZZ() {
            return new Animated(this.LIZIZ, this.LIZJ, this.LIZLLL);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new C0EYM(this.LJI.LIZ(state).LIZ);
        }

        public Animated(List<VectorKeyframe> keyframes, String str, Integer num) {
            Intrinsics.checkNotNullParameter(keyframes, "keyframes");
            this.LIZIZ = keyframes;
            this.LIZJ = str;
            this.LIZLLL = num;
            LJI();
            this.LJ = C0F8Z.LIZ();
            this.LJFF = C0EU8.LIZ();
            this.LJI = new C370460EXp<>(num, keyframes, new C0EYM(C0EYM.LIZIZ), new Function4() { // from class: X.0ESa
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    long jLIZ;
                    AnimatedVector2.Animated animated = this.a;
                    VectorKeyframe BaseKeyframeAnimation = (VectorKeyframe) obj;
                    List s = (List) obj2;
                    List e = (List) obj3;
                    float fFloatValue = ((Float) obj4).floatValue();
                    Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
                    Intrinsics.checkNotNullParameter(s, "s");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (BaseKeyframeAnimation.LJII != null && BaseKeyframeAnimation.LJIIIIZZ != null && !Intrinsics.areEqual(s, e)) {
                        animated.LJ.reset();
                        C0EUE.LIZ(animated.LJ, s, e, BaseKeyframeAnimation.LJIIIIZZ, BaseKeyframeAnimation.LJII);
                        animated.LJFF.LIZIZ(animated.LJ);
                        float length = animated.LJFF.getLength();
                        float fLIZ = BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue) * length;
                        jLIZ = animated.LJFF.LIZLLL(fLIZ);
                        long jLJ = animated.LJFF.LJ(fLIZ);
                        if (fLIZ < 0.0f) {
                            jLIZ = C0EYM.LJII(jLIZ, C0EYM.LJIIIIZZ(fLIZ, jLJ));
                        } else if (fLIZ > length) {
                            jLIZ = C0EYM.LJII(jLIZ, C0EYM.LJIIIIZZ(fLIZ - length, jLJ));
                        }
                    } else {
                        jLIZ = C0EX3.LIZ(C0ESY.LIZ(((Number) s.get(0)).floatValue(), ((Number) e.get(0)).floatValue(), BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue)), C0ESY.LIZ(((Number) s.get(1)).floatValue(), ((Number) e.get(1)).floatValue(), BaseKeyframeAnimation.LIZ.LJFF.LIZ(fFloatValue)));
                    }
                    return new C0EYM(jLIZ);
                }
            });
        }

        public Animated(int i, List list, String str, Integer num, C0F8Q c0f8q, InterfaceC369020ESb interfaceC369020ESb) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C0ESA.LIZIZ);
            }
            this.LIZIZ = list;
            if ((i & 2) == 0) {
                this.LIZJ = null;
            } else {
                this.LIZJ = str;
            }
            if ((i & 4) == 0) {
                this.LIZLLL = null;
            } else {
                this.LIZLLL = num;
            }
            LJI();
            if ((i & 8) == 0) {
                this.LJ = C0F8Z.LIZ();
            } else {
                this.LJ = c0f8q;
            }
            if ((i & 16) == 0) {
                this.LJFF = C0EU8.LIZ();
            } else {
                this.LJFF = interfaceC369020ESb;
            }
            this.LJI = new C370460EXp<>(this.LIZLLL, list, new C0EYM(C0EYM.LIZIZ), new Function4() { // from class: X.0ESZ
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    long jLIZ;
                    AnimatedVector2.Animated animated = this.a;
                    VectorKeyframe BaseKeyframeAnimation = (VectorKeyframe) obj;
                    List s = (List) obj2;
                    List e = (List) obj3;
                    float fFloatValue = ((Float) obj4).floatValue();
                    Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
                    Intrinsics.checkNotNullParameter(s, "s");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (BaseKeyframeAnimation.LJII != null && BaseKeyframeAnimation.LJIIIIZZ != null && !Intrinsics.areEqual(s, e)) {
                        animated.LJ.reset();
                        C0EUE.LIZ(animated.LJ, s, e, BaseKeyframeAnimation.LJIIIIZZ, BaseKeyframeAnimation.LJII);
                        animated.LJFF.LIZIZ(animated.LJ);
                        float length = animated.LJFF.getLength();
                        float fLIZ = BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue) * length;
                        jLIZ = animated.LJFF.LIZLLL(fLIZ);
                        long jLJ = animated.LJFF.LJ(fLIZ);
                        if (fLIZ < 0.0f) {
                            jLIZ = C0EYM.LJII(jLIZ, C0EYM.LJIIIIZZ(fLIZ, jLJ));
                        } else if (fLIZ > length) {
                            jLIZ = C0EYM.LJII(jLIZ, C0EYM.LJIIIIZZ(fLIZ - length, jLJ));
                        }
                    } else {
                        jLIZ = C0EX3.LIZ(C0ESY.LIZ(((Number) s.get(0)).floatValue(), ((Number) e.get(0)).floatValue(), BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue)), C0ESY.LIZ(((Number) s.get(1)).floatValue(), ((Number) e.get(1)).floatValue(), BaseKeyframeAnimation.LIZ.LJFF.LIZ(fFloatValue)));
                    }
                    return new C0EYM(jLIZ);
                }
            });
        }
    }

    @Serializable
    public static final class Default extends AnimatedVector2 {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LJFF = {new ArrayListSerializer(FloatSerializer.INSTANCE), null, null};
        public final List<Float> LIZIZ;
        public final String LIZJ;
        public final Integer LIZLLL;
        public final long LJ;

        public static final class Companion {
            public final KSerializer<Default> serializer() {
                return C368960ERv.LIZ;
            }
        }

        @Override // X.C0ET4
        public final String LJFF() {
            return this.LIZJ;
        }

        @Override // X.C0ET8
        public final Integer getIndex() {
            return this.LIZLLL;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2
        public final AnimatedVector2 LJIIIIZZ() {
            return new Default(this.LIZIZ, this.LIZJ, this.LIZLLL);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new C0EYM(this.LJ);
        }

        public Default(List<Float> value, String str, Integer num) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.LIZIZ = value;
            this.LIZJ = str;
            this.LIZLLL = num;
            LJI();
            float fFloatValue = value.get(0).floatValue();
            float fFloatValue2 = value.get(1).floatValue();
            List<Float> list = C0EUE.LIZ;
            this.LJ = C0EX3.LIZ(fFloatValue, fFloatValue2);
        }

        public Default(int i, Integer num, String str, List list) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C368960ERv.LIZIZ);
            }
            this.LIZIZ = list;
            if ((i & 2) == 0) {
                this.LIZJ = null;
            } else {
                this.LIZJ = str;
            }
            if ((i & 4) == 0) {
                this.LIZLLL = null;
            } else {
                this.LIZLLL = num;
            }
            LJI();
            float fFloatValue = ((Number) list.get(0)).floatValue();
            float fFloatValue2 = ((Number) list.get(1)).floatValue();
            List<Float> list2 = C0EUE.LIZ;
            this.LJ = C0EX3.LIZ(fFloatValue, fFloatValue2);
        }
    }

    @Serializable
    public static final class Slottable extends AnimatedVector2 {
        public static final Companion Companion = new Companion();
        public final String LIZIZ;
        public final String LIZJ;
        public final Integer LIZLLL;

        public static final class Companion {
            public final KSerializer<Slottable> serializer() {
                return C0EQO.LIZ;
            }
        }

        @Override // X.C0ET4
        public final String LJFF() {
            return this.LIZJ;
        }

        @Override // X.C0ET8
        public final Integer getIndex() {
            return this.LIZLLL;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2
        public final AnimatedVector2 LJIIIIZZ() {
            return new Slottable(this.LIZIZ, this.LIZJ, this.LIZLLL);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            long j;
            Intrinsics.checkNotNullParameter(state, "state");
            C369550EUc c369550EUc = state.LIZ.LIZ.LJIIL;
            String sid = this.LIZIZ;
            c369550EUc.getClass();
            Intrinsics.checkNotNullParameter(sid, "sid");
            C0ET4 c0et4 = (C0ET4) c369550EUc.LIZ(AnimatedVector2.Companion.serializer(), sid);
            if (c0et4 != null) {
                j = ((C0EYM) c0et4.LIZIZ(state)).LIZ;
            } else {
                j = C0EYM.LIZIZ;
            }
            return new C0EYM(j);
        }

        public Slottable(String sid, String str, Integer num) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            this.LIZIZ = sid;
            this.LIZJ = str;
            this.LIZLLL = num;
        }

        public Slottable(int i, Integer num, String str, String str2) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C0EQO.LIZIZ);
            }
            this.LIZIZ = str;
            if ((i & 2) == 0) {
                this.LIZJ = null;
            } else {
                this.LIZJ = str2;
            }
            if ((i & 4) == 0) {
                this.LIZLLL = null;
            } else {
                this.LIZLLL = num;
            }
        }
    }

    @Serializable
    public static final class Split extends AnimatedVector2 {
        public static final Companion Companion = new Companion();
        public final AnimatedNumber LIZIZ;
        public final AnimatedNumber LIZJ;
        public final Integer LIZLLL;

        @Override // X.C0ET4
        public final String LJFF() {
            return null;
        }

        public static final class Companion {
            public final KSerializer<Split> serializer() {
                return C0ES9.LIZ;
            }
        }

        @Override // X.C0ET8
        public final Integer getIndex() {
            return this.LIZLLL;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2
        public final AnimatedVector2 LJIIIIZZ() {
            return new Split(this.LIZIZ.LJIIIIZZ(), this.LIZJ.LJIIIIZZ());
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            float fFloatValue = this.LIZIZ.LIZIZ(state).floatValue();
            float fFloatValue2 = this.LIZJ.LIZIZ(state).floatValue();
            List<Float> list = C0EUE.LIZ;
            return new C0EYM(C0EX3.LIZ(fFloatValue, fFloatValue2));
        }

        public Split(AnimatedNumber x, AnimatedNumber y) {
            Intrinsics.checkNotNullParameter(x, "x");
            Intrinsics.checkNotNullParameter(y, "y");
            this.LIZIZ = x;
            this.LIZJ = y;
            LJI();
        }

        public Split(int i, AnimatedNumber animatedNumber, AnimatedNumber animatedNumber2, Integer num) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, C0ES9.LIZIZ);
            }
            this.LIZIZ = animatedNumber;
            this.LIZJ = animatedNumber2;
            LJI();
            if ((i & 4) == 0) {
                this.LIZLLL = null;
            } else {
                this.LIZLLL = num;
            }
        }
    }

    public abstract AnimatedVector2 LJIIIIZZ();

    public static final class Companion {
        public final KSerializer<AnimatedVector2> serializer() {
            return C0ES4.LIZ;
        }
    }

    @Override // X.C0ET4
    public final Object LJII(Object e) {
        long jLIZ;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof C0EYM) {
            jLIZ = ((C0EYM) e).LIZ;
        } else if (e instanceof List) {
            List list = (List) e;
            Object obj = list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
            float fFloatValue = ((Number) obj).floatValue();
            Object obj2 = list.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Number");
            float fFloatValue2 = ((Number) obj2).floatValue();
            List<Float> list2 = C0EUE.LIZ;
            jLIZ = C0EX3.LIZ(fFloatValue, fFloatValue2);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to cast ");
            sb.append(e);
            sb.append(" to Vec2");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return new C0EYM(jLIZ);
    }
}
