package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C1826230xVy;
import X.C700680RTr;
import X.InterfaceC691960QyN;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class InfiniGenericEffectPanelComponent$_sceneActions$2$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniGenericEffectPanelComponent$_sceneActions$2$2(Object obj) {
        super(0, obj, C1826230xVy.class, "save", "save()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Effect effect;
        String name;
        InterfaceC691960QyN interfaceC691960QyNO0;
        C1826230xVy c1826230xVy = (C1826230xVy) this.receiver;
        c1826230xVy.hidePanel();
        CreationData creationData = c1826230xVy.getCreationData();
        GenericEffectPanelModel currentEffect = c1826230xVy.A0().getCurrentEffect();
        if (currentEffect != null) {
            effect = GenericEffectPanelModelKt.getEffect(currentEffect);
        } else {
            effect = null;
        }
        GenericEffectCategoryModel currentCategoryModel = c1826230xVy.A0().getCurrentCategoryModel();
        if (currentCategoryModel != null) {
            name = currentCategoryModel.getName();
        } else {
            name = null;
        }
        GenericEffectPanelMob.LIZJ(effect, creationData, name, "");
        C700680RTr c700680RTr = c1826230xVy.v;
        if (c700680RTr != null) {
            c1826230xVy.u = c700680RTr;
        }
        if (c1826230xVy.A0().getCurrentEffect() == null && (interfaceC691960QyNO0 = c1826230xVy.O0()) != null) {
            interfaceC691960QyNO0.LIZLLL(null);
        }
    }
}
