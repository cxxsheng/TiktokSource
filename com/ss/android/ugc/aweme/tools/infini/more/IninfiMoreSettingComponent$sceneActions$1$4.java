package com.ss.android.ugc.aweme.tools.infini.more;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class IninfiMoreSettingComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public IninfiMoreSettingComponent$sceneActions$1$4(Object obj) {
        super(0, obj, IninfiMoreSettingComponent.class, "mobClickNoteEditPageMoreBtn", "mobClickNoteEditPageMoreBtn()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        IninfiMoreSettingComponent ininfiMoreSettingComponent = (IninfiMoreSettingComponent) this.receiver;
        ininfiMoreSettingComponent.getClass();
        CreativeMonitorExperiment.LJII("click_note_edit_page_more", new ALambdaS893S0100000_9(ininfiMoreSettingComponent, 968));
    }
}
