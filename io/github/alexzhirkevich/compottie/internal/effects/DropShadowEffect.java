package io.github.alexzhirkevich.compottie.internal.effects;

import X.C0ET0;
import X.C0ET1;
import X.C0ET8;
import X.C0EV2;
import X.C369130ESm;
import X.C369190ESs;
import X.C369230ESw;
import X.C369240ESx;
import X.C369260ESz;
import X.InterfaceC369350ETi;
import io.github.alexzhirkevich.compottie.internal.effects.EffectValue;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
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
public final class DropShadowEffect extends LayerEffect {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {new ArrayListSerializer(new SealedClassSerializer("io.github.alexzhirkevich.compottie.internal.effects.EffectValue", Reflection.getOrCreateKotlinClass(EffectValue.class), new KClass[]{Reflection.getOrCreateKotlinClass(EffectValue.Angle.class), Reflection.getOrCreateKotlinClass(EffectValue.CheckBox.class), Reflection.getOrCreateKotlinClass(EffectValue.Color.class), Reflection.getOrCreateKotlinClass(EffectValue.Slider.class), Reflection.getOrCreateKotlinClass(EffectValue.Unsupported.class)}, new KSerializer[]{C369260ESz.LIZ, C0ET0.LIZ, C369230ESw.LIZ, EffectValue$Slider$$serializer.LIZ, C369240ESx.LIZ}, new Annotation[]{new DropShadowEffect$Companion$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0("ty")})), null, null, new C369130ESm()};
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
        public final KSerializer<DropShadowEffect> serializer() {
            return C369190ESs.LIZ;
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
        return new DropShadowEffect(arrayList);
    }

    public DropShadowEffect(List values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.LIZLLL = values;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropShadowEffect(int i, List list, String str, Integer num, boolean z) {
        super(0);
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, C369190ESs.LIZIZ);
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
