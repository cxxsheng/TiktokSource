package com.bytedance.android.livesdkapi.service.floatwindow.platform.model;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveBizWindowAbilityEnv {
    public Room LIZ;
    public Function1<? super Integer, Boolean> LIZIZ;

    public final void clear() {
        this.LIZ = null;
    }

    public final void setRequestPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
    }

    public final Room getRoom() {
        return this.LIZ;
    }

    public final Function1<Integer, Boolean> isShowingOnToolbar() {
        return this.LIZIZ;
    }

    public final void setRoom(Room room) {
        this.LIZ = room;
    }

    public final void setShowingOnToolbar(Function1<? super Integer, Boolean> function1) {
        this.LIZIZ = function1;
    }
}
