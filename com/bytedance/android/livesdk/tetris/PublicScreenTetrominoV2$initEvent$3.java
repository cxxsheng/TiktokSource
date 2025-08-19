package com.bytedance.android.livesdk.tetris;

import X.C1483980obx;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class PublicScreenTetrominoV2$initEvent$3 extends FunctionReferenceImpl implements Function1<C1483980obx, Unit> {
    public PublicScreenTetrominoV2$initEvent$3(Object obj) {
        super(1, obj, PublicScreenTetrominoV2.class, "onWelfareProjectCardLoadEvent", "onWelfareProjectCardLoadEvent(Lcom/bytedance/android/livesdk/chatroom/viewmodule/welfare/WelfareProjectCardLoadEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1483980obx c1483980obx) {
        invoke2(c1483980obx);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1483980obx p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PublicScreenTetrominoV2) this.receiver).onWelfareProjectCardLoadEvent(p0);
    }
}
