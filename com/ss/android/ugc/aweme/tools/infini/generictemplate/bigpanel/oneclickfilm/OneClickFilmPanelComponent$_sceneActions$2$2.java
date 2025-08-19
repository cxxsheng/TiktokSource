package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm;

import X.C0UD0;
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
public /* synthetic */ class OneClickFilmPanelComponent$_sceneActions$2$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public OneClickFilmPanelComponent$_sceneActions$2$2(Object obj) {
        super(0, obj, OneClickFilmPanelComponent.class, "save", "save()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Effect effect;
        OneClickFilmPanelComponent oneClickFilmPanelComponent = (OneClickFilmPanelComponent) this.receiver;
        oneClickFilmPanelComponent.hidePanel();
        CreationData creationData = oneClickFilmPanelComponent.getCreationData();
        GenericEffectPanelModel currentEffect = oneClickFilmPanelComponent.z0().getCurrentEffect();
        String name = null;
        if (currentEffect != null) {
            effect = GenericEffectPanelModelKt.getEffect(currentEffect);
        } else {
            effect = null;
        }
        GenericEffectCategoryModel currentCategoryModel = oneClickFilmPanelComponent.z0().getCurrentCategoryModel();
        if (currentCategoryModel != null) {
            name = currentCategoryModel.getName();
        }
        GenericEffectPanelMob.LIZJ(effect, creationData, name, oneClickFilmPanelComponent.B0());
        Effect effect2 = oneClickFilmPanelComponent.w;
        if (effect2 != null) {
            oneClickFilmPanelComponent.v = effect2;
        }
        C0UD0 c0ud0E0 = oneClickFilmPanelComponent.E0();
        if (c0ud0E0 != null) {
            c0ud0E0.TY();
        }
    }
}
