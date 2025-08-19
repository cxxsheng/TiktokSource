package io.github.alexzhirkevich.compottie.internal.effects;

import X.C0ET0;
import X.C0ET1;
import X.C0ET8;
import X.C0EU7;
import X.C0EV2;
import X.C0FBA;
import X.C0FD8;
import X.C0FD9;
import X.C0FJR;
import X.C369130ESm;
import X.C369210ESu;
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
public final class TintEffect extends LayerEffect {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {new ArrayListSerializer(new SealedClassSerializer("io.github.alexzhirkevich.compottie.internal.effects.EffectValue", Reflection.getOrCreateKotlinClass(EffectValue.class), new KClass[]{Reflection.getOrCreateKotlinClass(EffectValue.Angle.class), Reflection.getOrCreateKotlinClass(EffectValue.CheckBox.class), Reflection.getOrCreateKotlinClass(EffectValue.Color.class), Reflection.getOrCreateKotlinClass(EffectValue.Slider.class), Reflection.getOrCreateKotlinClass(EffectValue.Unsupported.class)}, new KSerializer[]{C369260ESz.LIZ, C0ET0.LIZ, C369230ESw.LIZ, EffectValue$Slider$$serializer.LIZ, C369240ESx.LIZ}, new Annotation[]{new TintEffect$Companion$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0("ty")})), null, null, new C369130ESm()};
    public final List<EffectValue<C0ET8<Object>>> LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final boolean LJI;

    public static final class Companion {
        public final KSerializer<TintEffect> serializer() {
            return C369210ESu.LIZ;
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
        return new TintEffect(arrayList);
    }

    public TintEffect(List values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.LIZLLL = values;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = true;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.effects.LayerEffect
    public final void LIZ(InterfaceC369350ETi paint, C0EV2 animationState, C0ET1 effectState) {
        AnimatedNumber animatedNumber;
        long jLIZIZ;
        C0FBA c0fba;
        Integer num;
        C0FD9 c0fd9;
        AnimatedColor animatedColor;
        AnimatedColor animatedColor2;
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(animationState, "animationState");
        Intrinsics.checkNotNullParameter(effectState, "effectState");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, 2);
        C0FD8 c0fd8LIZ = null;
        if (!(orNull instanceof EffectValue.Slider)) {
            orNull = null;
        }
        EffectValue.Slider slider = (EffectValue.Slider) orNull;
        if (slider != null) {
            animatedNumber = slider.LIZ;
        } else {
            animatedNumber = null;
        }
        float fCoerceIn = 1.0f;
        if (animatedNumber != null) {
            fCoerceIn = RangesKt___RangesKt.coerceIn(C0EU7.LJI(animatedNumber, animationState), 0.0f, 1.0f);
        }
        int iHashCode = 0;
        Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, 0);
        if (!(orNull2 instanceof EffectValue.Color)) {
            orNull2 = null;
        }
        EffectValue.Color color = (EffectValue.Color) orNull2;
        if (color != null && (animatedColor2 = color.LIZ) != null) {
            long j = animatedColor2.LIZIZ(animationState).LIZ;
            jLIZIZ = C0FBA.LIZIZ(j, C0FBA.LIZJ(j) * fCoerceIn);
        } else {
            jLIZIZ = C0FBA.LIZIZ;
        }
        Object orNull3 = CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, 1);
        if (!(orNull3 instanceof EffectValue.Color)) {
            orNull3 = null;
        }
        EffectValue.Color color2 = (EffectValue.Color) orNull3;
        if (color2 != null && (animatedColor = color2.LIZ) != null) {
            long j2 = animatedColor.LIZIZ(animationState).LIZ;
            c0fba = new C0FBA(C0FBA.LIZIZ(j2, C0FBA.LIZJ(j2) * fCoerceIn));
        } else {
            c0fba = null;
        }
        if (C0FBA.LJI(jLIZIZ) == 0.0f && C0FBA.LJFF(jLIZIZ) == 0.0f && C0FBA.LIZLLL(jLIZIZ) == 0.0f) {
            if (c0fba != null) {
                iHashCode = c0fba.hashCode();
            }
            if (paint == effectState.LIZIZ && (num = effectState.LJ) != null && iHashCode == num.intValue() && (c0fd9 = effectState.LJFF) != null) {
                paint.LJFF(c0fd9);
                return;
            }
            if (c0fba != null) {
                c0fd8LIZ = C0FJR.LIZ(13, c0fba.LIZ);
            }
            paint.LJFF(c0fd8LIZ);
            effectState.LJ = Integer.valueOf(iHashCode);
            effectState.LJFF = paint.getColorFilter();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TintEffect(int i, List list, String str, Integer num, boolean z) {
        super(0);
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, C369210ESu.LIZIZ);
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
