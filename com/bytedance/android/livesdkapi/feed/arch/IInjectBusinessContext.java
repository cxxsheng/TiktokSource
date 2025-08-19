package com.bytedance.android.livesdkapi.feed.arch;

import android.content.Context;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* loaded from: classes34.dex */
public interface IInjectBusinessContext {

    public static final class DefaultImpls {
        public static void injectPreviewRoomController(IInjectBusinessContext iInjectBusinessContext, DataCenter dataCenter, Room room) {
        }
    }

    void injectPreviewBusinessDataCenter(DataCenter dataCenter, Room room);

    void injectPreviewBusinessRoomContext(Context context, CommonRoomContext commonRoomContext, DataCenter dataCenter);

    void injectPreviewRoomController(DataCenter dataCenter, Room room);
}
