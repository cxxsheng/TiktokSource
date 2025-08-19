package com.ss.android.ugc.aweme.feed.widget.pageguide;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes16.dex */
public /* synthetic */ class PreviewBroadcastGuideWidget$showDialogAction$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public PreviewBroadcastGuideWidget$showDialogAction$1$2(Object obj) {
        super(0, obj, PreviewBroadcastGuideWidget.class, "onButtonClick", "onButtonClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        PreviewBroadcastGuideWidget previewBroadcastGuideWidget = (PreviewBroadcastGuideWidget) this.receiver;
        previewBroadcastGuideWidget.vi("onButtonClick", false);
        previewBroadcastGuideWidget.ui();
        PreviewBroadcastKevaUtils.LIZ().storeLong("PREVIEW_BROAD_CAST_GUIDE_NOT_CLICK_LEVEL", 0L);
    }
}
