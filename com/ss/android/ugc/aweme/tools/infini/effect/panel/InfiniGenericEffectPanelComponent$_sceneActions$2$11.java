package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C1826230xVy;
import X.C772060UAf;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniGenericEffectPanelComponent$_sceneActions$2$11 extends FunctionReferenceImpl implements Function1<GenericEffectPanelModel, Boolean> {
    public InfiniGenericEffectPanelComponent$_sceneActions$2$11(Object obj) {
        super(1, obj, C1826230xVy.class, "filter", "filter(Lcom/ss/android/ugc/aweme/sticker/generic/model/GenericEffectPanelModel;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(GenericEffectPanelModel p0) {
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C1826230xVy c1826230xVy = (C1826230xVy) this.receiver;
        c1826230xVy.getClass();
        Effect effect = GenericEffectPanelModelKt.getEffect(p0);
        if (effect == null) {
            zLIZ = true;
        } else {
            zLIZ = new EffectFilterRegistry(c1826230xVy.getCreationData().getRecordPropModel().getAllRecordShowPropIds(), CollectionsKt__CollectionsJVMKt.listOf(new C772060UAf(c1826230xVy.f3783Y)), null, 4).LIZ(effect);
        }
        return Boolean.valueOf(zLIZ);
    }
}
