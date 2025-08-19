package com.bytedance.android.livesdkapi.feed.data;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FeedViewRoomInfoStore {
    public List<ILinkPlayerInfoBridge> LIZ = new ArrayList();
    public IRoom LIZIZ = null;

    public final List<ILinkPlayerInfoBridge> getOnlineList() {
        return this.LIZ;
    }

    public final IRoom getRoom() {
        return this.LIZIZ;
    }

    public final String toString() {
        String ownerUserIdString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.size());
        sb.append(" ;; ");
        IRoom iRoom = this.LIZIZ;
        if (iRoom != null) {
            ownerUserIdString = iRoom.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        sb.append(ownerUserIdString);
        return StringBuilderCache.release(sb);
    }

    public final void setRoom(IRoom iRoom) {
        this.LIZIZ = iRoom;
    }

    public final void setOnlineList(List<ILinkPlayerInfoBridge> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZ = list;
    }
}
