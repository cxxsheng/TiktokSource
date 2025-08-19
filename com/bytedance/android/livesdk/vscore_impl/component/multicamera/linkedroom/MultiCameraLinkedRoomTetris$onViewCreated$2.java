package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom;

import X.C1483580obJ;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class MultiCameraLinkedRoomTetris$onViewCreated$2 extends FunctionReferenceImpl implements Function1<C1483580obJ, Unit> {
    public MultiCameraLinkedRoomTetris$onViewCreated$2(Object obj) {
        super(1, obj, MultiCameraLinkedRoomTetris.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/chatroom/event/LiveInputEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1483580obJ c1483580obJ) {
        invoke2(c1483580obJ);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1483580obJ p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MultiCameraLinkedRoomTetris) this.receiver).onEvent(p0);
    }
}
