package com.bytedance.android.livesdk.mergecomponents.context;

import X.C1622200sCt;
import X.C1627510sLS;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnimationCenterScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarInjectContext implements IInjectBusinessContext {
    @Override // com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext
    public final void injectPreviewBusinessDataCenter(DataCenter dataCenter, Room room) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext
    public final void injectPreviewRoomController(DataCenter dataCenter, Room room) {
        IInjectBusinessContext.DefaultImpls.injectPreviewRoomController(this, dataCenter, room);
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext
    public final void injectPreviewBusinessRoomContext(Context context, CommonRoomContext commonRoomContext, DataCenter dataCenter) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        String str;
        IGameCpLiveService gameCpLiveService;
        MiddlewareRoomContext middlewareRoomContext;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epKl1;
        InterfaceC1702506eq interfaceC1702506eq;
        Intrinsics.checkNotNullParameter(context, "context");
        if (dataCenter != null) {
            boolean z = commonRoomContext instanceof RoomContext;
            C1627510sLS c1627510sLSInitTbContext = null;
            if (z) {
                RoomContext roomContext = (RoomContext) commonRoomContext;
                if (roomContext != null) {
                    if (C1622200sCt.LIZ(dataCenter)) {
                        InterfaceC1702406ep<ViewModel> interfaceC1702406epWm1 = roomContext.Wm1();
                        IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
                        if (iToolbarService != null) {
                            c1627510sLSInitTbContext = iToolbarService.initTbContext(context, roomContext, dataCenter);
                        }
                        interfaceC1702406epWm1.LIZLLL(c1627510sLSInitTbContext);
                        roomContext.nl1().LIZJ(new ALambdaS834S0100000_3(roomContext, 356));
                        roomContext.Vm1().LIZJ(new ALambdaS834S0100000_3(roomContext, 357));
                    } else {
                        roomContext.ml1().LIZLLL(new BottomToolbarViewModel(context, dataCenter, false));
                        roomContext.nl1().LIZJ(new ALambdaS834S0100000_3(roomContext, 358));
                        roomContext.Vm1().LIZJ(new ALambdaS834S0100000_3(roomContext, 359));
                    }
                }
                if (z) {
                    MiddlewareRoomContext middlewareRoomContext2 = (MiddlewareRoomContext) commonRoomContext;
                    if (middlewareRoomContext2 != null && (interfaceC1702506eq = (InterfaceC1702506eq) middlewareRoomContext2.H2.LIZ(middlewareRoomContext2, MiddlewareRoomContext.z8[67])) != null) {
                        interfaceC1702506eq.LIZLLL(new AnimationCenterScheduler(dataCenter));
                    }
                    if (z && (middlewareRoomContext = (MiddlewareRoomContext) commonRoomContext) != null && (interfaceC1702406epKl1 = middlewareRoomContext.kl1()) != null) {
                        interfaceC1702406epKl1.LIZJ(new ALambdaS528S0200000_3(dataCenter, commonRoomContext, 31));
                    }
                }
            }
            if (commonRoomContext != null && (room = commonRoomContext.getRoom()) != null && (value = room.getValue()) != null && value.isGameCPRoom()) {
                if (DataCenterMiddlewareExKt.isInPreview(dataCenter)) {
                    str = "PREVIEW";
                } else {
                    str = "DEFAULT";
                }
                IMiddlewareHostGameCP iMiddlewareHostGameCP = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
                if (iMiddlewareHostGameCP != null && (gameCpLiveService = iMiddlewareHostGameCP.getGameCpLiveService()) != null) {
                    gameCpLiveService.LIZIZ(value.getRoomId(), DataCenterExtensionsKt.LIZ(Long.valueOf(value.getRoomId()), dataCenter), str);
                }
            }
        }
    }
}
