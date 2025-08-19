package io.github.alexzhirkevich.compottie.internal.effects;

import X.C0ET0;
import X.C0ET8;
import X.C369230ESw;
import X.C369240ESx;
import X.C369260ESz;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVectorN;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.json.JsonClassDiscriminator;

@JsonClassDiscriminator(discriminator = "ty")
@Serializable
/* loaded from: classes54.dex */
public interface EffectValue<T extends C0ET8<? extends Object>> {
    public static final Companion Companion = Companion.LIZ;

    @Serializable
    public static final class Angle implements EffectValue<AnimatedNumber> {
        public static final Companion Companion = new Companion();
        public final AnimatedNumber LIZ;
        public final String LIZIZ;
        public final Integer LIZJ;

        public static final class Companion {
            public final KSerializer<Angle> serializer() {
                return C369260ESz.LIZ;
            }
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final Integer getIndex() {
            return this.LIZJ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final String getName() {
            return this.LIZIZ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final C0ET8 getValue() {
            return this.LIZ;
        }

        public Angle() {
            this(null, null, null);
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final EffectValue copy() {
            AnimatedNumber animatedNumberLJIIIIZZ;
            AnimatedNumber animatedNumber = this.LIZ;
            if (animatedNumber != null) {
                animatedNumberLJIIIIZZ = animatedNumber.LJIIIIZZ();
            } else {
                animatedNumberLJIIIIZZ = null;
            }
            return new Angle(animatedNumberLJIIIIZZ, this.LIZIZ, this.LIZJ);
        }

        public Angle(AnimatedNumber animatedNumber, String str, Integer num) {
            this.LIZ = animatedNumber;
            this.LIZIZ = str;
            this.LIZJ = num;
        }

        public Angle(int i, AnimatedNumber animatedNumber, String str, Integer num) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C369260ESz.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = null;
            } else {
                this.LIZ = animatedNumber;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = null;
            } else {
                this.LIZIZ = str;
            }
            if ((i & 4) == 0) {
                this.LIZJ = null;
            } else {
                this.LIZJ = num;
            }
        }
    }

    @Serializable
    public static final class CheckBox implements EffectValue<AnimatedNumber> {
        public static final Companion Companion = new Companion();
        public final AnimatedNumber LIZ;
        public final String LIZIZ;
        public final Integer LIZJ;

        public static final class Companion {
            public final KSerializer<CheckBox> serializer() {
                return C0ET0.LIZ;
            }
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final Integer getIndex() {
            return this.LIZJ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final String getName() {
            return this.LIZIZ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final C0ET8 getValue() {
            return this.LIZ;
        }

        public CheckBox() {
            this(null, null, null);
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final EffectValue copy() {
            AnimatedNumber animatedNumberLJIIIIZZ;
            AnimatedNumber animatedNumber = this.LIZ;
            if (animatedNumber != null) {
                animatedNumberLJIIIIZZ = animatedNumber.LJIIIIZZ();
            } else {
                animatedNumberLJIIIIZZ = null;
            }
            return new CheckBox(animatedNumberLJIIIIZZ, this.LIZIZ, this.LIZJ);
        }

        public CheckBox(AnimatedNumber animatedNumber, String str, Integer num) {
            this.LIZ = animatedNumber;
            this.LIZIZ = str;
            this.LIZJ = num;
        }

        public CheckBox(int i, AnimatedNumber animatedNumber, String str, Integer num) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C0ET0.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = null;
            } else {
                this.LIZ = animatedNumber;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = null;
            } else {
                this.LIZIZ = str;
            }
            if ((i & 4) == 0) {
                this.LIZJ = null;
            } else {
                this.LIZJ = num;
            }
        }
    }

    @Serializable
    public static final class Color implements EffectValue<AnimatedColor> {
        public static final Companion Companion = new Companion();
        public final AnimatedColor LIZ;
        public final String LIZIZ;
        public final Integer LIZJ;

        public static final class Companion {
            public final KSerializer<Color> serializer() {
                return C369230ESw.LIZ;
            }
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final Integer getIndex() {
            return this.LIZJ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final String getName() {
            return this.LIZIZ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final C0ET8 getValue() {
            return this.LIZ;
        }

        public Color() {
            this(null, null, null);
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final EffectValue copy() {
            AnimatedColor animatedColorLJIIIIZZ;
            AnimatedColor animatedColor = this.LIZ;
            if (animatedColor != null) {
                animatedColorLJIIIIZZ = animatedColor.LJIIIIZZ();
            } else {
                animatedColorLJIIIIZZ = null;
            }
            return new Color(animatedColorLJIIIIZZ, this.LIZIZ, this.LIZJ);
        }

        public Color(AnimatedColor animatedColor, String str, Integer num) {
            this.LIZ = animatedColor;
            this.LIZIZ = str;
            this.LIZJ = num;
        }

        public Color(int i, AnimatedColor animatedColor, String str, Integer num) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C369230ESw.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = null;
            } else {
                this.LIZ = animatedColor;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = null;
            } else {
                this.LIZIZ = str;
            }
            if ((i & 4) == 0) {
                this.LIZJ = null;
            } else {
                this.LIZJ = num;
            }
        }
    }

    @Serializable
    public static final class Slider implements EffectValue<AnimatedNumber> {
        public static final Companion Companion = new Companion();
        public final AnimatedNumber LIZ;
        public final String LIZIZ;
        public final Integer LIZJ;

        public static final class Companion {
            public final KSerializer<Slider> serializer() {
                return EffectValue$Slider$$serializer.LIZ;
            }
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final Integer getIndex() {
            return this.LIZJ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final String getName() {
            return this.LIZIZ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final C0ET8 getValue() {
            return this.LIZ;
        }

        public Slider() {
            this(null, null, null);
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final EffectValue copy() {
            AnimatedNumber animatedNumberLJIIIIZZ;
            AnimatedNumber animatedNumber = this.LIZ;
            if (animatedNumber != null) {
                animatedNumberLJIIIIZZ = animatedNumber.LJIIIIZZ();
            } else {
                animatedNumberLJIIIIZZ = null;
            }
            return new Slider(animatedNumberLJIIIIZZ, this.LIZIZ, this.LIZJ);
        }

        public Slider(AnimatedNumber animatedNumber, String str, Integer num) {
            this.LIZ = animatedNumber;
            this.LIZIZ = str;
            this.LIZJ = num;
        }

        public Slider(int i, AnimatedNumber animatedNumber, String str, Integer num) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, EffectValue$Slider$$serializer.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = null;
            } else {
                this.LIZ = animatedNumber;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = null;
            } else {
                this.LIZIZ = str;
            }
            if ((i & 4) == 0) {
                this.LIZJ = null;
            } else {
                this.LIZJ = num;
            }
        }
    }

    @Serializable
    public static final class Unsupported implements EffectValue<AnimatedVectorN> {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LIZLLL = {null, null, AnimatedVectorN.Companion.serializer()};
        public final String LIZ;
        public final Integer LIZIZ;
        public final AnimatedVectorN LIZJ;

        public static final class Companion {
            public final KSerializer<Unsupported> serializer() {
                return C369240ESx.LIZ;
            }
        }

        public Unsupported() {
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final Integer getIndex() {
            return this.LIZIZ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final String getName() {
            return this.LIZ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final C0ET8 getValue() {
            return this.LIZJ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.EffectValue
        public final EffectValue copy() {
            return new Unsupported();
        }

        public Unsupported(int i, String str, Integer num, AnimatedVectorN animatedVectorN) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C369240ESx.LIZIZ);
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
            if ((i & 4) == 0) {
                this.LIZJ = null;
            } else {
                this.LIZJ = animatedVectorN;
            }
        }
    }

    EffectValue<T> copy();

    Integer getIndex();

    String getName();

    T getValue();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public final <T> KSerializer<EffectValue<T>> serializer(KSerializer<T> typeSerial0) {
            Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
            return new SealedClassSerializer("io.github.alexzhirkevich.compottie.internal.effects.EffectValue", Reflection.getOrCreateKotlinClass(EffectValue.class), new KClass[]{Reflection.getOrCreateKotlinClass(Angle.class), Reflection.getOrCreateKotlinClass(CheckBox.class), Reflection.getOrCreateKotlinClass(Color.class), Reflection.getOrCreateKotlinClass(Slider.class), Reflection.getOrCreateKotlinClass(Unsupported.class)}, new KSerializer[]{C369260ESz.LIZ, C0ET0.LIZ, C369230ESw.LIZ, EffectValue$Slider$$serializer.LIZ, C369240ESx.LIZ}, new Annotation[]{new EffectValue$Slider$$serializer$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0("ty")});
        }
    }
}
