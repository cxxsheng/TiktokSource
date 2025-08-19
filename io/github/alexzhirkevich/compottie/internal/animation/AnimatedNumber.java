package io.github.alexzhirkevich.compottie.internal.animation;

import X.C0EQN;
import X.C0ES2;
import X.C0ESK;
import X.C0ET4;
import X.C0ET5;
import X.C0EV2;
import X.C0EX1;
import X.C368910ERq;
import X.C369000ERz;
import X.C369550EUc;
import X.C370460EXp;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.ValueKeyframe;
import java.util.List;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable(with = C0ES2.class)
/* loaded from: classes54.dex */
public abstract class AnimatedNumber extends C0ET5<Float> {
    public static final Companion Companion = new Companion();

    @Serializable
    public static final class Animated extends AnimatedNumber implements C0EX1 {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LJFF = {new ArrayListSerializer(C0ESK.LIZ), null, null};
        public final List<ValueKeyframe> LIZIZ;
        public final String LIZJ;
        public final Integer LIZLLL;
        public final C370460EXp<Float, List<Float>, ValueKeyframe> LJ;

        public static final class Companion {
            public final KSerializer<Animated> serializer() {
                return C368910ERq.LIZ;
            }
        }

        @Override // X.C0EX1
        public final List<ValueKeyframe> LIZLLL() {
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

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber
        public final AnimatedNumber LJIIIIZZ() {
            return new Animated(this.LIZIZ, this.LIZJ, this.LIZLLL);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return this.LJ.LIZ(state);
        }

        public Animated(List<ValueKeyframe> keyframes, String str, Integer num) {
            Intrinsics.checkNotNullParameter(keyframes, "keyframes");
            this.LIZIZ = keyframes;
            this.LIZJ = str;
            this.LIZLLL = num;
            LJI();
            this.LJ = new C370460EXp<>(num, keyframes, Float.valueOf(1.0f), new Function4() { // from class: X.0ESU
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    ValueKeyframe BaseKeyframeAnimation = (ValueKeyframe) obj;
                    List s = (List) obj2;
                    List e = (List) obj3;
                    float fFloatValue = ((Float) obj4).floatValue();
                    Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
                    Intrinsics.checkNotNullParameter(s, "s");
                    Intrinsics.checkNotNullParameter(e, "e");
                    return Float.valueOf(C0ESY.LIZ(((Number) s.get(0)).floatValue(), ((Number) e.get(0)).floatValue(), BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue)));
                }
            });
        }

        public Animated(int i, Integer num, String str, List list) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C368910ERq.LIZIZ);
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
            this.LJ = new C370460EXp<>(this.LIZLLL, list, Float.valueOf(1.0f), new Function4() { // from class: X.0ESS
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    ValueKeyframe BaseKeyframeAnimation = (ValueKeyframe) obj;
                    List s = (List) obj2;
                    List e = (List) obj3;
                    float fFloatValue = ((Float) obj4).floatValue();
                    Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
                    Intrinsics.checkNotNullParameter(s, "s");
                    Intrinsics.checkNotNullParameter(e, "e");
                    return Float.valueOf(C0ESY.LIZ(((Number) s.get(0)).floatValue(), ((Number) e.get(0)).floatValue(), BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue)));
                }
            });
        }
    }

    @Serializable
    public static final class Default extends AnimatedNumber {
        public static final Companion Companion = new Companion();
        public final float LIZIZ;
        public final String LIZJ;
        public final Integer LIZLLL;

        public static final class Companion {
            public final KSerializer<Default> serializer() {
                return C369000ERz.LIZ;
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

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber
        public final AnimatedNumber LJIIIIZZ() {
            return new Default(this.LIZIZ, this.LIZLLL, this.LIZJ);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return Float.valueOf(this.LIZIZ);
        }

        public Default(float f, Integer num, String str) {
            this.LIZIZ = f;
            this.LIZJ = str;
            this.LIZLLL = num;
            LJI();
        }

        public Default(int i, float f, String str, Integer num) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C369000ERz.LIZIZ);
            }
            this.LIZIZ = f;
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
        }
    }

    @Serializable
    public static final class Slottable extends AnimatedNumber {
        public static final Companion Companion = new Companion();
        public final String LIZIZ;
        public final String LIZJ;
        public final Integer LIZLLL;

        public static final class Companion {
            public final KSerializer<Slottable> serializer() {
                return C0EQN.LIZ;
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

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber
        public final AnimatedNumber LJIIIIZZ() {
            return new Slottable(this.LIZIZ, this.LIZJ, this.LIZLLL);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            float fFloatValue;
            Intrinsics.checkNotNullParameter(state, "state");
            C369550EUc c369550EUc = state.LIZ.LIZ.LJIIL;
            String sid = this.LIZIZ;
            c369550EUc.getClass();
            Intrinsics.checkNotNullParameter(sid, "sid");
            C0ET4 c0et4 = (C0ET4) c369550EUc.LIZ(AnimatedNumber.Companion.serializer(), sid);
            if (c0et4 != null) {
                fFloatValue = ((Number) c0et4.LIZIZ(state)).floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }

        public Slottable(String sid, String str, Integer num) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            this.LIZIZ = sid;
            this.LIZJ = str;
            this.LIZLLL = num;
        }

        public Slottable(int i, Integer num, String str, String str2) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C0EQN.LIZIZ);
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

    public abstract AnimatedNumber LJIIIIZZ();

    public static final class Companion {
        public final KSerializer<AnimatedNumber> serializer() {
            return C0ES2.LIZ;
        }
    }

    @Override // X.C0ET4
    public final Object LJII(Object e) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof Number) {
            fFloatValue = ((Number) e).floatValue();
        } else if (e instanceof List) {
            Object obj = ((List) e).get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
            fFloatValue = ((Number) obj).floatValue();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to cast ");
            sb.append(e);
            sb.append(" to number");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return Float.valueOf(fFloatValue);
    }
}
