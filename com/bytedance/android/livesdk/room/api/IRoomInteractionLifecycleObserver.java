package com.bytedance.android.livesdk.room.api;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.logsdk.collect.data.ITrackData;

/* loaded from: classes34.dex */
public interface IRoomInteractionLifecycleObserver extends ITrackData {
    void onInteractionCreated(Room room);
}
