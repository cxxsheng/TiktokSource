package com.ss.android.ugc.aweme.tools.infini.text;

import X.C0SPH;
import X.C692300Qyv;
import X.C740530SuW;
import X.C762210ToO;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelBottomAreaComponent$sceneActions$1$17 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniEditTextPanelBottomAreaComponent$sceneActions$1$17(Object obj) {
        super(0, obj, InfiniEditTextPanelBottomAreaComponent.class, "mobTextTemplateEdit", "mobTextTemplateEdit()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String str;
        String effectId;
        Effect effect;
        C692300Qyv c692300QyvY6;
        InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent = (InfiniEditTextPanelBottomAreaComponent) this.receiver;
        C0SPH c0sphB0 = infiniEditTextPanelBottomAreaComponent.B0();
        boolean zLIZ = false;
        if (c0sphB0 != null && (c692300QyvY6 = c0sphB0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
            str = "clip_edit_page";
        } else {
            str = "video_edit_page";
        }
        CreationData creationData = infiniEditTextPanelBottomAreaComponent.getCreationData();
        C740530SuW c740530SuW = infiniEditTextPanelBottomAreaComponent.E;
        String str2 = "";
        if (c740530SuW == null || (effect = c740530SuW.LIZ) == null || (effectId = effect.getEffectId()) == null) {
            effectId = "";
        }
        C740530SuW c740530SuW2 = infiniEditTextPanelBottomAreaComponent.E;
        if (c740530SuW2 != null) {
            String str3 = c740530SuW2.LJI;
            if (str3 != null) {
                str2 = str3;
            }
            Effect effect2 = c740530SuW2.LIZ;
            if (effect2 != null) {
                zLIZ = C762210ToO.LIZ(effect2);
            }
        }
        TextMobUtilKt.LJIJ(creationData, str, effectId, str2, zLIZ);
    }
}
