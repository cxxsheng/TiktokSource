package com.bytedance.android.livesdk.widget;

import X.InterfaceC1162304Zu;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes34.dex */
public /* synthetic */ class CountdownTaskWidget$startCountDown$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public CountdownTaskWidget$startCountDown$1(Object obj) {
        super(1, obj, CountdownTaskWidget.class, "onCountdown", "onCountdown(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        RoomContext roomContext = ((RoomRecyclableWidget) this.receiver).getRoomContext();
        if (roomContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContext.d6.LIZ(roomContext, MiddlewareRoomContext.z8[178])) != null) {
            interfaceC1162304Zu.setValue(Long.valueOf(MathKt__MathJVMKt.roundToLong(j / 1000.0d)));
        }
    }
}
