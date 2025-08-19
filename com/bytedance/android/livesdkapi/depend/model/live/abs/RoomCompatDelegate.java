package com.bytedance.android.livesdkapi.depend.model.live.abs;

import X.C1695606dj;
import X.C17NH;
import X.InterfaceC1692906dI;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RoomCompatDelegate implements InterfaceC1692906dI {
    public final Room a;
    public final Lazy b;

    @Override // X.InterfaceC1593910rTG
    public final boolean isMediaRoom() {
        return false;
    }

    @Override // X.InterfaceC1712306gQ
    public final long getId() {
        return this.a.getId();
    }

    @Override // X.InterfaceC1712306gQ
    public final User getOwner() {
        return this.a.getOwner();
    }

    @Override // X.InterfaceC1712306gQ
    public final long getRoomId() {
        return this.a.getRoomId();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // X.InterfaceC1593910rTG
    public final boolean isMergeVSRoom() {
        return this.a.isMergeVSRoom();
    }

    @Override // X.InterfaceC1692906dI
    public final Long LJIILIIL() {
        EpisodeExtraInfo episodeExtraInfo = this.a.episodeExtra;
        if (episodeExtraInfo != null) {
            return Long.valueOf(episodeExtraInfo.id);
        }
        return null;
    }

    @Override // X.InterfaceC1692906dI
    public final C1695606dj LJIJJ() {
        return (C1695606dj) this.b.getValue();
    }

    @Override // X.InterfaceC1712306gQ
    public final RoomAuthStatus getRoomAuthStatus() {
        RoomAuthStatus roomAuthStatus = this.a.getRoomAuthStatus();
        Intrinsics.checkNotNullExpressionValue(roomAuthStatus, "getRoomAuthStatus(...)");
        return roomAuthStatus;
    }

    @Override // X.InterfaceC1712306gQ
    public final C17NH getStreamType() {
        LiveMode streamType = this.a.getStreamType();
        Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
        return streamType;
    }

    public final boolean equals(Object obj) {
        return Intrinsics.areEqual(this.a, obj);
    }

    public RoomCompatDelegate(Room liveRoom) {
        Intrinsics.checkNotNullParameter(liveRoom, "liveRoom");
        this.a = liveRoom;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 508));
    }
}
