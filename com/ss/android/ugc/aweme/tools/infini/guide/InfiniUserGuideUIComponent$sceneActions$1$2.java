package com.ss.android.ugc.aweme.tools.infini.guide;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniUserGuideUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniUserGuideUIComponent$sceneActions$1$2(Object obj) {
        super(1, obj, InfiniUserGuideUIComponent.class, "slidesPromptVisibleChanged", "slidesPromptVisibleChanged(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InfiniUserGuideUIComponent infiniUserGuideUIComponent = (InfiniUserGuideUIComponent) this.receiver;
        infiniUserGuideUIComponent.getClass();
        if (z) {
            CreativeMonitorExperiment.LJII("camera_photo_slide_popup_show", new ALambdaS900S0100000_16(infiniUserGuideUIComponent, 1061));
            ((Keva) infiniUserGuideUIComponent.j.getValue()).storeInt("slide_show_tips_show_count", ((Keva) infiniUserGuideUIComponent.j.getValue()).getInt("slide_show_tips_show_count", 0) + 1);
        }
    }
}
