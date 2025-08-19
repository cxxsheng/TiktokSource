package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C0SPE;
import X.C1G59;
import X.C718060RzN;
import X.InterfaceC725530SRg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class ADVEditorEffectPanelComponent$uiAction$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public ADVEditorEffectPanelComponent$uiAction$2$1(Object obj) {
        super(0, obj, ADVEditorEffectPanelComponent.class, "save", "save()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String name;
        String name2;
        String effectId;
        ADVEditorEffectPanelComponent aDVEditorEffectPanelComponent = (ADVEditorEffectPanelComponent) this.receiver;
        Effect effectNi1 = aDVEditorEffectPanelComponent.z0().ni1();
        InterfaceC725530SRg interfaceC725530SRgA0 = aDVEditorEffectPanelComponent.A0();
        GenericEffectCategoryModel currentCategoryModel = aDVEditorEffectPanelComponent.x0().fp0().getCurrentCategoryModel();
        if (currentCategoryModel != null) {
            name = currentCategoryModel.getName();
        } else {
            name = null;
        }
        interfaceC725530SRgA0.mO0(effectNi1, name);
        C718060RzN c718060RzN = C718060RzN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[save] current name:");
        if (effectNi1 != null) {
            name2 = effectNi1.getName();
        } else {
            name2 = null;
        }
        sb.append(name2);
        sb.append(" id:");
        if (effectNi1 != null) {
            effectId = effectNi1.getEffectId();
        } else {
            effectId = null;
        }
        sb.append(effectId);
        C1G59.LJIILJJIL(c718060RzN, "effect", StringBuilderCache.release(sb));
        if (effectNi1 == null) {
            aDVEditorEffectPanelComponent.u0().Pr(BottomBarMenu.EFFECT, null);
            C0SPE c0speT0 = aDVEditorEffectPanelComponent.t0();
            if (c0speT0 != null) {
                c0speT0.oh1(EditMode.EFFECT);
            }
            aDVEditorEffectPanelComponent.we(true);
            return;
        }
        aDVEditorEffectPanelComponent.we(true);
        C0SPE c0speT02 = aDVEditorEffectPanelComponent.t0();
        if (c0speT02 != null) {
            c0speT02.oh1(EditMode.EFFECT);
        }
        if (aDVEditorEffectPanelComponent.x0().fp0().getCurrentEffect() != null) {
            return;
        }
        aDVEditorEffectPanelComponent.x0().z().LIZLLL(null);
    }
}
