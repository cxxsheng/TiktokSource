package com.bytedance.android.xr.group.room;

import X.C1442905e4;
import X.C1814930xDk;
import X.InterfaceC1813980xCD;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrNoFrameAutoTerminalOpt implements InterfaceC1813980xCD {
    public final XrRoomInfo a;
    public final long b;
    public final Lazy c;

    public XrNoFrameAutoTerminalOpt(XrRoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.a = roomInfo;
        this.b = 30000L;
        this.c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS867S0100000_36(this, 186));
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        if (toState == RoomState.ONTHECALL) {
            XQContext.INSTANCE.getMainHandler().postDelayed((Runnable) this.c.getValue(), this.b);
            return;
        }
        RoomState.Companion.getClass();
        if (!C1814930xDk.LIZIZ(toState)) {
            return;
        }
        QmiHandler.removeCallbacks2(XQContext.INSTANCE.getMainHandler(), (Runnable) this.c.getValue());
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
        C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
    }
}
