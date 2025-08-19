package com.bytedance.android.livesdk.revenue.service.microom;

import X.AbstractC1487150oh4;
import X.InterfaceC1642270sjG;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class RevMicRoomServiceImpl extends AbstractC1487150oh4<IMicRoomService> implements InterfaceC1642270sjG {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public RevMicRoomServiceImpl() {
        super(AFLambdaS328S0000000_30.get$arr$(453));
    }

    @Override // X.InterfaceC1642270sjG
    public final boolean isLoyalAudience() {
        return LJIIIZ().isLoyalAudience();
    }

    @Override // X.InterfaceC1642270sjG
    public final boolean isMicRoom(IRoom iRoom) {
        return LJIIIZ().isMicRoom(iRoom);
    }

    @Override // X.InterfaceC1642270sjG
    public final boolean willNext(IRoom iRoom) {
        return LJIIIZ().willNext(iRoom);
    }
}
