package com.ss.android.ugc.aweme.tools.infini.generictemplate.panel;

import X.C772590UCg;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS32S0200100_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class GenericTemplateUIComponent$sceneActions$1$12 extends FunctionReferenceImpl implements Function0<Unit> {
    public GenericTemplateUIComponent$sceneActions$1$12(Object obj) {
        super(0, obj, GenericTemplateUIComponent.class, "onShowAnimComplete", "onShowAnimComplete()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        GenericTemplateUIComponent genericTemplateUIComponent = (GenericTemplateUIComponent) this.receiver;
        C772590UCg c772590UCg = genericTemplateUIComponent.D;
        if (c772590UCg != null) {
            CreativeMonitorExperiment.LJII("tool_performance_edit_template_panel_enter", new ALambdaS32S0200100_18(SystemClock.elapsedRealtime(), c772590UCg, genericTemplateUIComponent, 5));
        }
    }
}
