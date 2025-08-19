package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import java.util.List;

/* loaded from: classes34.dex */
public interface IPaidLiveRefreshStreamListener {

    public static final class DefaultImpls {
        public static void requestStream4TempWatch(IPaidLiveRefreshStreamListener iPaidLiveRefreshStreamListener, IRoom iRoom, List<? extends VSCameraInfo> list) {
        }
    }

    void LIZ(int i, String str);

    void requestStream4BuyTicket(IRoom iRoom, List<? extends VSCameraInfo> list);

    void requestStream4TempWatch(IRoom iRoom, List<? extends VSCameraInfo> list);
}
