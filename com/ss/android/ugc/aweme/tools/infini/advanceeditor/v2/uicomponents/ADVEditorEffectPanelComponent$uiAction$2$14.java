package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class ADVEditorEffectPanelComponent$uiAction$2$14 extends FunctionReferenceImpl implements Function1<GenericEffectPanelModel, Boolean> {
    public ADVEditorEffectPanelComponent$uiAction$2$14(Object obj) {
        super(1, obj, ADVEditorEffectPanelComponent.class, "isUseCurrentData", "isUseCurrentData(Lcom/ss/android/ugc/aweme/sticker/generic/model/GenericEffectPanelModel;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(GenericEffectPanelModel p0) {
        String effectId;
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ADVEditorEffectPanelComponent aDVEditorEffectPanelComponent = (ADVEditorEffectPanelComponent) this.receiver;
        aDVEditorEffectPanelComponent.getClass();
        Effect effect = GenericEffectPanelModelKt.getEffect(p0);
        if (effect == null) {
            zAreEqual = false;
        } else {
            String effectId2 = effect.getEffectId();
            Effect effectNi1 = aDVEditorEffectPanelComponent.z0().ni1();
            if (effectNi1 != null) {
                effectId = effectNi1.getEffectId();
            } else {
                effectId = null;
            }
            zAreEqual = Intrinsics.areEqual(effectId2, effectId);
        }
        return Boolean.valueOf(zAreEqual);
    }
}
