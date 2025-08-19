package com.ss.android.ugc.aweme.miniluna.wsservice;

import X.C21713119ra;
import X.C2191691AjM;
import X.C2197391AsY;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MiniLunaWsService implements WsDataReceiveListener, WsStateListener {
    public static MiniLunaWsService b;
    public static final C2191691AjM a = new C2191691AjM();
    public static final PsmIdentifier c = new PsmIdentifier(33554657, 1);

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener
    public void onReceiveConnectEvent(WsConnectState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public MiniLunaWsService() throws JSONException {
        WsServiceManager wsServiceManager = WsServiceManager.INSTANCE;
        wsServiceManager.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(c, this);
        wsServiceManager.getWsChannelBridgeService().registerConnectStateListener(this);
        EventBusWrapper.register(this);
        C21713119ra.LIZIZ.LJ("MiniLunaWsService", AFLambdaS344S0000000_46.get$arr$(401));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNoMoreLunaActivity(C2197391AsY c2197391AsY) throws JSONException {
        if (c2197391AsY != null) {
            C21713119ra.LIZIZ.LJ("MiniLunaWsService", AFLambdaS336S0000000_38.get$arr$(448));
            EventBusWrapper.unregister(this);
            WsServiceManager wsServiceManager = WsServiceManager.INSTANCE;
            wsServiceManager.getWsChannelBridgeService().unregisterDataReceiveListener(c, this);
            wsServiceManager.getWsChannelBridgeService().unRegisterConnectStateListener(this);
            b = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00e6  */
    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceiveMsg(com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.wsservice.MiniLunaWsService.onReceiveMsg(com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder):void");
    }
}
