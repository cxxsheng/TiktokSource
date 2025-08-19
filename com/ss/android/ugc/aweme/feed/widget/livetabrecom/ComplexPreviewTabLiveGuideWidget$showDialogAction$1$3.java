package com.ss.android.ugc.aweme.feed.widget.livetabrecom;

import X.C925390a50;
import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes16.dex */
public /* synthetic */ class ComplexPreviewTabLiveGuideWidget$showDialogAction$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public ComplexPreviewTabLiveGuideWidget$showDialogAction$1$3(Object obj) {
        super(0, obj, ComplexPreviewTabLiveGuideWidget.class, "onOtherAreaClick", "onOtherAreaClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ComplexPreviewTabLiveGuideWidget complexPreviewTabLiveGuideWidget = (ComplexPreviewTabLiveGuideWidget) this.receiver;
        ViewGroup viewGroup = complexPreviewTabLiveGuideWidget.containerView;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            return;
        }
        C925390a50.LIZ(complexPreviewTabLiveGuideWidget);
    }
}
