package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C1G59;
import X.C708970Rki;
import X.C718060RzN;
import X.InterfaceC725530SRg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class ADVEditorEffectPanelComponent$uiAction$2$8 extends FunctionReferenceImpl implements Function0<Unit> {
    public ADVEditorEffectPanelComponent$uiAction$2$8(Object obj) {
        super(0, obj, ADVEditorEffectPanelComponent.class, "clickClearEffect", "clickClearEffect()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String effectId;
        String name;
        ADVEditorEffectPanelComponent aDVEditorEffectPanelComponent = (ADVEditorEffectPanelComponent) this.receiver;
        InterfaceC725530SRg interfaceC725530SRgA0 = aDVEditorEffectPanelComponent.A0();
        Effect effectNi1 = aDVEditorEffectPanelComponent.z0().ni1();
        if (effectNi1 != null) {
            effectId = effectNi1.getEffectId();
        } else {
            effectId = null;
        }
        Effect effectNi12 = aDVEditorEffectPanelComponent.z0().ni1();
        if (effectNi12 != null) {
            name = effectNi12.getName();
        } else {
            name = null;
        }
        interfaceC725530SRgA0.hR0(effectId, name, "click_disable_button");
        aDVEditorEffectPanelComponent.E = null;
        Effect effectNi13 = aDVEditorEffectPanelComponent.z0().ni1();
        if (effectNi13 != null) {
            C718060RzN c718060RzN = C718060RzN.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[clickClearEffect] current name:");
            sb.append(effectNi13.getName());
            sb.append(" id:");
            sb.append(effectNi13.getEffectId());
            C1G59.LJIILJJIL(c718060RzN, "effect", StringBuilderCache.release(sb));
            aDVEditorEffectPanelComponent.x0().fp0().stickerChanges().clickSticker(null);
            aDVEditorEffectPanelComponent.x0().z().LJFF(C708970Rki.LIZ(RequestSource.UI_CLICK, null, null, 6));
        }
    }
}
