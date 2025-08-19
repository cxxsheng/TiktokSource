package io.github.alexzhirkevich.compottie.internal.effects;

import X.C0ET0;
import X.C0ET1;
import X.C0ET8;
import X.C0EV2;
import X.C369220ESv;
import X.C369230ESw;
import X.C369240ESx;
import X.C369260ESz;
import X.InterfaceC369350ETi;
import Y.AObjectS17S0000000_8;
import Y.AObjectS490S0100000_8;
import io.github.alexzhirkevich.compottie.internal.effects.EffectValue;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.json.JsonClassDiscriminator;

@JsonClassDiscriminator(discriminator = "ty")
@Serializable
/* loaded from: classes54.dex */
public abstract class LayerEffect {
    public static final Companion Companion = new Companion();
    public static final Lazy<KSerializer<Object>> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AObjectS17S0000000_8(0));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 4));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 5));

    @Serializable
    public static final class UnsupportedEffect extends LayerEffect {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LJII = {new ArrayListSerializer(new SealedClassSerializer("io.github.alexzhirkevich.compottie.internal.effects.EffectValue", Reflection.getOrCreateKotlinClass(EffectValue.class), new KClass[]{Reflection.getOrCreateKotlinClass(EffectValue.Angle.class), Reflection.getOrCreateKotlinClass(EffectValue.CheckBox.class), Reflection.getOrCreateKotlinClass(EffectValue.Color.class), Reflection.getOrCreateKotlinClass(EffectValue.Slider.class), Reflection.getOrCreateKotlinClass(EffectValue.Unsupported.class)}, new KSerializer[]{C369260ESz.LIZ, C0ET0.LIZ, C369230ESw.LIZ, EffectValue$Slider$$serializer.LIZ, C369240ESx.LIZ}, new Annotation[]{new LayerEffect$UnsupportedEffect$Companion$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0("ty")})), null, null, null};
        public final List<EffectValue<C0ET8<Object>>> LIZLLL;
        public final String LJ;
        public final Integer LJFF;
        public final boolean LJI;

        @Override // io.github.alexzhirkevich.compottie.internal.effects.LayerEffect
        public final void LIZ(InterfaceC369350ETi paint, C0EV2 animationState, C0ET1 effectState) {
            Intrinsics.checkNotNullParameter(paint, "paint");
            Intrinsics.checkNotNullParameter(animationState, "animationState");
            Intrinsics.checkNotNullParameter(effectState, "effectState");
        }

        public static final class Companion {
            public final KSerializer<UnsupportedEffect> serializer() {
                return C369220ESv.LIZ;
            }
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.LayerEffect
        public final boolean LIZJ() {
            return this.LJI;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.LayerEffect
        public final Integer LIZLLL() {
            return this.LJFF;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.LayerEffect
        public final String LJ() {
            return this.LJ;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.LayerEffect
        public final List<EffectValue<C0ET8<Object>>> LJFF() {
            return this.LIZLLL;
        }

        @Override // io.github.alexzhirkevich.compottie.internal.effects.LayerEffect
        public final LayerEffect LIZIZ() {
            return new UnsupportedEffect();
        }

        public UnsupportedEffect() {
            this.LIZLLL = CollectionsKt__CollectionsKt.emptyList();
            this.LJI = true;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public UnsupportedEffect(int i, List list, String str, Integer num, boolean z) {
            int i2 = 0;
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C369220ESv.LIZIZ);
            }
            super(i2);
            this.LIZLLL = (i & 1) == 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
            if ((i & 2) == 0) {
                this.LJ = null;
            } else {
                this.LJ = str;
            }
            if ((i & 4) == 0) {
                this.LJFF = null;
            } else {
                this.LJFF = num;
            }
            if ((i & 8) == 0) {
                this.LJI = true;
            } else {
                this.LJI = z;
            }
        }
    }

    public abstract void LIZ(InterfaceC369350ETi interfaceC369350ETi, C0EV2 c0ev2, C0ET1 c0et1);

    public abstract LayerEffect LIZIZ();

    public abstract boolean LIZJ();

    public abstract Integer LIZLLL();

    public abstract String LJ();

    public abstract List<EffectValue<?>> LJFF();

    public static final class Companion {
        public final KSerializer<LayerEffect> serializer() {
            return (KSerializer) LayerEffect.LIZJ.getValue();
        }
    }

    public LayerEffect() {
    }

    public /* synthetic */ LayerEffect(int i) {
    }
}
