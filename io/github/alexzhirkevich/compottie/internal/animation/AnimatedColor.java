package io.github.alexzhirkevich.compottie.internal.animation;

import X.C0EQL;
import X.C0ES1;
import X.C0ESM;
import X.C0ESP;
import X.C0ET4;
import X.C0ETW;
import X.C0EV2;
import X.C0EX1;
import X.C0FB9;
import X.C0FBA;
import X.C368890ERo;
import X.C368900ERp;
import X.C369550EUc;
import X.C370460EXp;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable(with = C0ES1.class)
/* loaded from: classes54.dex */
public abstract class AnimatedColor extends C0ET4<C0FBA> {
    public static final Companion Companion = new Companion();

    @Serializable
    public static final class Animated extends AnimatedColor implements C0EX1<C0FBA, VectorKeyframe> {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LJFF = {new ArrayListSerializer(C0ESM.LIZ), null, null};
        public final /* synthetic */ C370460EXp<C0FBA, List<Float>, VectorKeyframe> LIZIZ;
        public final List<VectorKeyframe> LIZJ;
        public final String LIZLLL;
        public final Integer LJ;

        public static final class Companion {
            public final KSerializer<Animated> serializer() {
                return C368890ERo.LIZ;
            }
        }

        @Override // X.C0ET4
        public final String LJFF() {
            return this.LIZLLL;
        }

        @Override // X.C0ET8
        public final Integer getIndex() {
            return this.LJ;
        }

        @Override // X.C0EX1
        public final List<VectorKeyframe> LIZLLL() {
            return this.LIZIZ.LIZIZ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor
        public final AnimatedColor LJIIIIZZ() {
            return new Animated(this.LIZJ, this.LIZLLL, this.LJ);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new C0FBA(this.LIZIZ.LIZ(state).LIZ);
        }

        public Animated(List<VectorKeyframe> value, String str, Integer num) {
            Intrinsics.checkNotNullParameter(value, "value");
            int i = C0FBA.LJIIIIZZ;
            this.LIZIZ = new C370460EXp<>(num, value, new C0FBA(C0FBA.LJI), C0ESP.a);
            this.LIZJ = value;
            this.LIZLLL = str;
            this.LJ = num;
            LJI();
        }

        public Animated(int i, Integer num, String str, List list) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C368890ERo.LIZIZ);
            }
            this.LIZJ = list;
            if ((i & 2) == 0) {
                this.LIZLLL = null;
            } else {
                this.LIZLLL = str;
            }
            if ((i & 4) == 0) {
                this.LJ = null;
            } else {
                this.LJ = num;
            }
            LJI();
            this.LIZIZ = new C370460EXp<>(this.LJ, list, new C0FBA(C0FBA.LJI), C0ESP.a);
        }
    }

    @Serializable
    public static final class Default extends AnimatedColor {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LJFF = {new ArrayListSerializer(FloatSerializer.INSTANCE), null, null};
        public final List<Float> LIZIZ;
        public final String LIZJ;
        public final Integer LIZLLL;
        public final long LJ;

        public static final class Companion {
            public final KSerializer<Default> serializer() {
                return C368900ERp.LIZ;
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

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor
        public final AnimatedColor LJIIIIZZ() {
            return new Default(this.LIZIZ, this.LIZJ, this.LIZLLL);
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new C0FBA(this.LJ);
        }

        public Default(List<Float> value, String str, Integer num) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.LIZIZ = value;
            this.LIZJ = str;
            this.LIZLLL = num;
            LJI();
            this.LJ = C0ETW.LIZ(value);
        }

        public Default(int i, Integer num, String str, List list) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C368900ERp.LIZIZ);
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
            this.LJ = C0ETW.LIZ(list);
        }
    }

    @Serializable
    public static final class Slottable extends AnimatedColor {
        public static final Companion Companion = new Companion();
        public final String LIZIZ;
        public final String LIZJ;
        public final Integer LIZLLL;

        public static final class Companion {
            public final KSerializer<Slottable> serializer() {
                return C0EQL.LIZ;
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

        @Override // io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor
        public final AnimatedColor LJIIIIZZ() {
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
            C0ET4 c0et4 = (C0ET4) c369550EUc.LIZ(AnimatedColor.Companion.serializer(), sid);
            if (c0et4 != null) {
                j = ((C0FBA) c0et4.LIZIZ(state)).LIZ;
            } else {
                j = C0FBA.LJI;
            }
            return new C0FBA(j);
        }

        public Slottable(String sid, String str, Integer num) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            this.LIZIZ = sid;
            this.LIZJ = str;
            this.LIZLLL = num;
        }

        public Slottable(int i, Integer num, String str, String str2) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C0EQL.LIZIZ);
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

    public abstract AnimatedColor LJIIIIZZ();

    public static final class Companion {
        public final KSerializer<AnimatedColor> serializer() {
            return C0ES1.LIZ;
        }
    }

    @Override // X.C0ET4
    public final C0FBA LJII(Object e) {
        float fLIZIZ;
        long jLJ;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof C0FBA) {
            jLJ = ((C0FBA) e).LIZ;
        } else if (e instanceof List) {
            List list = (List) e;
            Intrinsics.checkNotNullParameter(list, "<this>");
            float fLIZIZ2 = C0ETW.LIZIZ(((Number) list.get(0)).floatValue());
            float fLIZIZ3 = C0ETW.LIZIZ(((Number) list.get(1)).floatValue());
            float fLIZIZ4 = C0ETW.LIZIZ(((Number) list.get(2)).floatValue());
            Number number = (Number) CollectionsKt___CollectionsKt.getOrNull(list, 3);
            if (number != null) {
                fLIZIZ = C0ETW.LIZIZ(number.floatValue());
            } else {
                fLIZIZ = 1.0f;
            }
            jLJ = C0FB9.LJ(fLIZIZ2, fLIZIZ3, fLIZIZ4, fLIZIZ, 16);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't convert ");
            sb.append(e);
            sb.append(" to color");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return new C0FBA(jLJ);
    }
}
