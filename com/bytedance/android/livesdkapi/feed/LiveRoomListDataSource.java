package com.bytedance.android.livesdkapi.feed;

import X.AbstractC272200Aet;
import X.C2284491ENg;
import X.InterfaceC275120Ajb;

/* loaded from: classes52.dex */
public class LiveRoomListDataSource implements InterfaceC275120Ajb {
    public static final LiveRoomListDataSource LIZIZ = new LiveRoomListDataSource();
    public AbstractC272200Aet LIZ;

    @Override // X.InterfaceC275120Ajb
    public AbstractC272200Aet getLiveRoomListProvider() {
        return this.LIZ;
    }

    @Override // X.InterfaceC275120Ajb
    public final void LIZ(C2284491ENg c2284491ENg) {
        this.LIZ = c2284491ENg;
    }
}
