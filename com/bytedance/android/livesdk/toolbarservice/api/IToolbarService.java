package com.bytedance.android.livesdk.toolbarservice.api;

import X.AbstractC1621970sCW;
import X.AbstractC1622330sD6;
import X.C1622190sCs;
import X.C1627510sLS;
import X.InterfaceC1577440r2h;
import X.InterfaceC1616940s4P;
import X.InterfaceC1617180s4n;
import X.InterfaceC1621890sCO;
import X.InterfaceC1621920sCR;
import X.InterfaceC1621950sCU;
import X.InterfaceC1622060sCf;
import X.InterfaceC1623120sEN;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.livesdk.toolbarservice.ToolbarServiceImpl")
/* loaded from: classes27.dex */
public interface IToolbarService extends IService {
    InterfaceC1623120sEN createBottomToolbarViewModelImpl(Context context, DataCenter dataCenter);

    InterfaceC1616940s4P createDataProcessService(MiddlewareRoomContext middlewareRoomContext, DataCenter dataCenter);

    AbstractC1622330sD6 createTbComp(Context context, MiddlewareRoomContext middlewareRoomContext, DataCenter dataCenter, C1622190sCs c1622190sCs);

    InterfaceC1621950sCU<AbstractC1622330sD6> createTbContainer(AbstractC1621970sCW abstractC1621970sCW, InterfaceC1622060sCf interfaceC1622060sCf, InterfaceC1621920sCR interfaceC1621920sCR, ViewGroup viewGroup);

    InterfaceC1622060sCf getTbContext(MiddlewareRoomContext middlewareRoomContext, DataCenter dataCenter);

    InterfaceC1617180s4n getTbPreloadInPlayFragmentManager(DataCenter dataCenter);

    C1627510sLS initTbContext(Context context, MiddlewareRoomContext middlewareRoomContext, DataCenter dataCenter);

    InterfaceC1621890sCO tbMonitor();

    InterfaceC1577440r2h toolbarUtil();
}
