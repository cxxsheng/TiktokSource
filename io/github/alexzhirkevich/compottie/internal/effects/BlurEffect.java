package io.github.alexzhirkevich.compottie.internal.effects;

import X.C0ET0;
import X.C0ET1;
import X.C0ET3;
import X.C0ET8;
import X.C0EV2;
import X.C369130ESm;
import X.C369180ESr;
import X.C369230ESw;
import X.C369240ESx;
import X.C369260ESz;
import X.InterfaceC369350ETi;
import android.graphics.BlurMaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.effects.EffectValue;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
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
public final class BlurEffect extends LayerEffect {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {new ArrayListSerializer(new SealedClassSerializer("io.github.alexzhirkevich.compottie.internal.effects.EffectValue", Reflection.getOrCreateKotlinClass(EffectValue.class), new KClass[]{Reflection.getOrCreateKotlinClass(EffectValue.Angle.class), Reflection.getOrCreateKotlinClass(EffectValue.CheckBox.class), Reflection.getOrCreateKotlinClass(EffectValue.Color.class), Reflection.getOrCreateKotlinClass(EffectValue.Slider.class), Reflection.getOrCreateKotlinClass(EffectValue.Unsupported.class)}, new KSerializer[]{C369260ESz.LIZ, C0ET0.LIZ, C369230ESw.LIZ, EffectValue$Slider$$serializer.LIZ, C369240ESx.LIZ}, new Annotation[]{new BlurEffect$Companion$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0("ty")})), null, null, new C369130ESm()};
    public final List<EffectValue<C0ET8<Object>>> LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final boolean LJI;

    public static final class Companion {
        public final KSerializer<BlurEffect> serializer() {
            return C369180ESr.LIZ;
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
        List<EffectValue<C0ET8<Object>>> list = this.LIZLLL;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((EffectValue) it.next()).copy());
        }
        return new BlurEffect(arrayList);
    }

    public BlurEffect(List values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.LIZLLL = values;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = true;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.effects.LayerEffect
    public final void LIZ(InterfaceC369350ETi paint, C0EV2 animationState, C0ET1 effectState) {
        AnimatedNumber animatedNumber;
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(animationState, "animationState");
        Intrinsics.checkNotNullParameter(effectState, "effectState");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, 0);
        if (!(orNull instanceof EffectValue.Slider)) {
            orNull = null;
        }
        EffectValue.Slider slider = (EffectValue.Slider) orNull;
        if (slider != null && (animatedNumber = slider.LIZ) != null) {
            Float fValueOf = Float.valueOf(animatedNumber.LIZIZ(animationState).floatValue());
            if (fValueOf.floatValue() > 0.0f) {
                float fFloatValue = fValueOf.floatValue();
                if (paint != effectState.LIZIZ || !Intrinsics.areEqual(fFloatValue, effectState.LIZ)) {
                    Matrix matrix = C0ET3.LIZ;
                    Paint paintLJIIIIZZ = paint.LJIIIIZZ();
                    if (fFloatValue > 0.0f) {
                        paintLJIIIIZZ.setMaskFilter(new BlurMaskFilter(C0ET3.LIZIZ * fFloatValue, BlurMaskFilter.Blur.NORMAL));
                    } else {
                        paintLJIIIIZZ.setMaskFilter(null);
                    }
                    effectState.LIZ = Float.valueOf(fFloatValue);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlurEffect(int i, List list, String str, Integer num, boolean z) {
        super(0);
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, C369180ESr.LIZIZ);
        }
        this.LIZLLL = list;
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
