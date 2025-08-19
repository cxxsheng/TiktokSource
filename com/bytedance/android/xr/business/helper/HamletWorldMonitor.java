package com.bytedance.android.xr.business.helper;

import X.C1442905e4;
import X.C1813710xBm;
import X.C1814930xDk;
import X.InterfaceC1813980xCD;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.statemachine.RoomState;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class HamletWorldMonitor implements InterfaceC1813980xCD {
    @Override // X.InterfaceC1813980xCD
    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
    }

    public final void LIZ(RoomState roomState) {
        int i = C1813710xBm.LIZ[roomState.ordinal()];
        if (i != 1 && i != 2) {
            return;
        }
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS867S0100000_36(roomState, 54));
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJFF(XrRoomInfo roomInfo, RoomState fromState, RoomState toState, Object obj) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        C1442905e4.LIZ(roomInfo, fromState, toState);
        LIZ(toState);
        RoomState.Companion.getClass();
        if (C1814930xDk.LIZ(toState)) {
            roomInfo.LJJJJJ(this);
        }
    }
}
