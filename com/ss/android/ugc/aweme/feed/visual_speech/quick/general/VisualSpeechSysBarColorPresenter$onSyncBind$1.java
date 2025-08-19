package com.ss.android.ugc.aweme.feed.visual_speech.quick.general;

import com.ss.android.ugc.aweme.feed.visual_speech.constant.VisualSpeechPanelLifecycle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public /* synthetic */ class VisualSpeechSysBarColorPresenter$onSyncBind$1 extends FunctionReferenceImpl implements Function1<VisualSpeechPanelLifecycle, Unit> {
    public VisualSpeechSysBarColorPresenter$onSyncBind$1(Object obj) {
        super(1, obj, VisualSpeechSysBarColorPresenter.class, "onPanelVisibleChange", "onPanelVisibleChange(Lcom/ss/android/ugc/aweme/feed/visual_speech/constant/VisualSpeechPanelLifecycle;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(VisualSpeechPanelLifecycle visualSpeechPanelLifecycle) {
        invoke2(visualSpeechPanelLifecycle);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(VisualSpeechPanelLifecycle p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
    }
}
