package io.github.alexzhirkevich.compottie.internal.effects;

import X.C0ET0;
import X.C0ET1;
import X.C0ET8;
import X.C0EV2;
import X.C0FBA;
import X.C0FD8;
import X.C0FJR;
import X.C369130ESm;
import X.C369200ESt;
import X.C369230ESw;
import X.C369240ESx;
import X.C369260ESz;
import X.InterfaceC369350ETi;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor;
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
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FillEffect extends LayerEffect {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {new ArrayListSerializer(new SealedClassSerializer("io.github.alexzhirkevich.compottie.internal.effects.EffectValue", Reflection.getOrCreateKotlinClass(EffectValue.class), new KClass[]{Reflection.getOrCreateKotlinClass(EffectValue.Angle.class), Reflection.getOrCreateKotlinClass(EffectValue.CheckBox.class), Reflection.getOrCreateKotlinClass(EffectValue.Color.class), Reflection.getOrCreateKotlinClass(EffectValue.Slider.class), Reflection.getOrCreateKotlinClass(EffectValue.Unsupported.class)}, new KSerializer[]{C369260ESz.LIZ, C0ET0.LIZ, C369230ESw.LIZ, EffectValue$Slider$$serializer.LIZ, C369240ESx.LIZ}, new Annotation[]{new FillEffect$Companion$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0("ty")})), null, null, new C369130ESm()};
    public final List<EffectValue<C0ET8<Object>>> LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final boolean LJI;

    public static final class Companion {
        public final KSerializer<FillEffect> serializer() {
            return C369200ESt.LIZ;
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
        return new FillEffect(arrayList);
    }

    public FillEffect(List values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.LIZLLL = values;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = true;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.effects.LayerEffect
    public final void LIZ(InterfaceC369350ETi paint, C0EV2 animationState, C0ET1 effectState) {
        C0FBA c0fba;
        AnimatedColor animatedColor;
        AnimatedNumber animatedNumber;
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(animationState, "animationState");
        Intrinsics.checkNotNullParameter(effectState, "effectState");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, 2);
        C0FD8 c0fd8LIZ = null;
        if (!(orNull instanceof EffectValue.Color)) {
            orNull = null;
        }
        EffectValue.Color color = (EffectValue.Color) orNull;
        if (color != null && (animatedColor = color.LIZ) != null) {
            long j = animatedColor.LIZIZ(animationState).LIZ;
            float fLIZJ = C0FBA.LIZJ(j);
            Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, 6);
            if (!(orNull2 instanceof EffectValue.Slider)) {
                orNull2 = null;
            }
            EffectValue.Slider slider = (EffectValue.Slider) orNull2;
            if (slider != null) {
                animatedNumber = slider.LIZ;
            } else {
                animatedNumber = null;
            }
            float fCoerceIn = 1.0f;
            if (animatedNumber != null) {
                fCoerceIn = RangesKt___RangesKt.coerceIn(animatedNumber.LIZIZ(animationState).floatValue(), 0.0f, 1.0f);
            }
            c0fba = new C0FBA(C0FBA.LIZIZ(j, fCoerceIn * fLIZJ));
        } else {
            c0fba = null;
        }
        if (paint == effectState.LIZIZ && Intrinsics.areEqual(effectState.LIZJ, c0fba)) {
            paint.LJFF(effectState.LIZLLL);
            return;
        }
        if (c0fba != null) {
            c0fd8LIZ = C0FJR.LIZ(5, c0fba.LIZ);
        }
        paint.LJFF(c0fd8LIZ);
        effectState.LIZLLL = paint.getColorFilter();
        effectState.LIZJ = c0fba;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FillEffect(int i, List list, String str, Integer num, boolean z) {
        super(0);
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, C369200ESt.LIZIZ);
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
