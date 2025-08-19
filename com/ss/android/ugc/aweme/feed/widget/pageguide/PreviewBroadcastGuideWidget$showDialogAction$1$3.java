package com.ss.android.ugc.aweme.feed.widget.pageguide;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes16.dex */
public /* synthetic */ class PreviewBroadcastGuideWidget$showDialogAction$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public PreviewBroadcastGuideWidget$showDialogAction$1$3(Object obj) {
        super(0, obj, PreviewBroadcastGuideWidget.class, "closeDiaogByUser", "closeDiaogByUser()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((PreviewBroadcastGuideWidget) this.receiver).ui();
    }
}
