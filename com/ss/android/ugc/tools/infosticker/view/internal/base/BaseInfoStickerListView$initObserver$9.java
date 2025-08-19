package com.ss.android.ugc.tools.infosticker.view.internal.base;

import X.InterfaceC1354430lF0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class BaseInfoStickerListView$initObserver$9 extends FunctionReferenceImpl implements Function0<Unit> {
    public BaseInfoStickerListView$initObserver$9(Object obj) {
        super(0, obj, BaseInfoStickerListView.class, "onLoadMoreTriggered", "onLoadMoreTriggered()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        BaseInfoStickerListView baseInfoStickerListView = (BaseInfoStickerListView) this.receiver;
        InterfaceC1354430lF0<DATA> interfaceC1354430lF0 = baseInfoStickerListView.LIZJ;
        if (interfaceC1354430lF0 != 0) {
            interfaceC1354430lF0.Z81();
        }
        baseInfoStickerListView.LJJIFFI.onNext(Long.valueOf(System.currentTimeMillis()));
    }
}
