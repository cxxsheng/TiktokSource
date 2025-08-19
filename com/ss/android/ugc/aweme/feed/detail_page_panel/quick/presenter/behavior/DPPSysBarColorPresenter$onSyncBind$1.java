package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.behavior;

import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public /* synthetic */ class DPPSysBarColorPresenter$onSyncBind$1 extends FunctionReferenceImpl implements Function1<DetailPagePanelLifecycle, Unit> {
    public DPPSysBarColorPresenter$onSyncBind$1(Object obj) {
        super(1, obj, DPPSysBarColorPresenter.class, "onPanelVisibleChange", "onPanelVisibleChange(Lcom/ss/android/ugc/aweme/feed/detail_page_panel/constant/DetailPagePanelLifecycle;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DetailPagePanelLifecycle detailPagePanelLifecycle) {
        invoke2(detailPagePanelLifecycle);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(DetailPagePanelLifecycle p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
    }
}
