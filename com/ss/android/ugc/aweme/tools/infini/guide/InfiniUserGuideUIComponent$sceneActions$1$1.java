package com.ss.android.ugc.aweme.tools.infini.guide;

import X.C0TDG;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniUserGuideUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniUserGuideUIComponent$sceneActions$1$1(Object obj) {
        super(1, obj, InfiniUserGuideUIComponent.class, "quickPublishPromptVisibleChanged", "quickPublishPromptVisibleChanged(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InfiniUserGuideUIComponent infiniUserGuideUIComponent = (InfiniUserGuideUIComponent) this.receiver;
        infiniUserGuideUIComponent.l.setValue(Boolean.valueOf(z));
        if (z) {
            C0TDG.LIZ.storeLong("key_last_edit_page_guide_style_2_time", System.currentTimeMillis());
            CreativeMonitorExperiment.LJII("fast_shoot_bubble_show", new ALambdaS900S0100000_16(infiniUserGuideUIComponent, 1059));
        } else {
            if (!infiniUserGuideUIComponent.u0()) {
                return;
            }
            infiniUserGuideUIComponent.show();
            infiniUserGuideUIComponent.setState(new ALambdaS900S0100000_16(infiniUserGuideUIComponent, 1060));
        }
    }
}
