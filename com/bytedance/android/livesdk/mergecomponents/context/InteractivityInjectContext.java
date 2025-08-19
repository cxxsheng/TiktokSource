package com.bytedance.android.livesdk.mergecomponents.context;

import X.AnonymousClass0691;
import X.AnonymousClass0692;
import android.content.Context;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.ALambdaS278S0300000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class InteractivityInjectContext implements IInjectBusinessContext {
    @Override // com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext
    public final void injectPreviewBusinessDataCenter(DataCenter dataCenter, Room room) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext
    public final void injectPreviewRoomController(DataCenter dataCenter, Room room) {
        IInjectBusinessContext.DefaultImpls.injectPreviewRoomController(this, dataCenter, room);
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext
    public final void injectPreviewBusinessRoomContext(Context context, CommonRoomContext commonRoomContext, DataCenter dataCenter) {
        RoomContext roomContext;
        Intrinsics.checkNotNullParameter(context, "context");
        if ((AnonymousClass0691.LIZ.getValue().getEnable() || AnonymousClass0692.LIZ().LJFF()) && dataCenter != null && (commonRoomContext instanceof RoomContext) && (roomContext = (RoomContext) commonRoomContext) != null) {
            roomContext.Sl1().LIZJ(new ALambdaS278S0300000_3(context, roomContext, dataCenter, 9));
        }
    }
}
