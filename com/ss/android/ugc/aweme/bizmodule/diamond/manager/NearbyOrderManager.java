package com.ss.android.ugc.aweme.bizmodule.diamond.manager;

import X.C959690ayK;
import X.C989140bjp;
import X.InterfaceC990440blv;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.refresh.experiment.NearbyByteSyncRefreshSettings;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyOrderManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(336));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(337));
    public static final CopyOnWriteArrayList<InterfaceC990440blv> LIZJ = new CopyOnWriteArrayList<>();

    public static void LIZIZ() {
        C989140bjp.LIZ.getClass();
        SettingsManager settingsManager = SettingsManager.getInstance();
        C959690ayK c959690ayK = C989140bjp.LIZIZ;
        C959690ayK c959690ayK2 = (C959690ayK) settingsManager.getValueSafely("nearby_order_service_config", C959690ayK.class, c959690ayK);
        if (c959690ayK2 != null) {
            c959690ayK = c959690ayK2;
        }
        if (c959690ayK.LIZIZ() == 1) {
            NearbyByteSyncRefreshSettings.LIZ.getClass();
            if (!NearbyByteSyncRefreshSettings.LIZLLL) {
                WsServiceManager wsServiceManager = WsServiceManager.INSTANCE;
                WsChannelBridgeService wsChannelBridgeService = wsServiceManager.getWsChannelBridgeService();
                Lazy lazy = LIZ;
                PsmIdentifier psmIdentifier = (PsmIdentifier) lazy.getValue();
                Lazy lazy2 = LIZIZ;
                wsChannelBridgeService.unregisterDataReceiveListener(psmIdentifier, (WsDataReceiveListener) lazy2.getValue());
                wsServiceManager.getWsChannelBridgeService().registerDataReceiveListenerForTargetData((PsmIdentifier) lazy.getValue(), (WsDataReceiveListener) lazy2.getValue());
            }
        }
    }

    public static void LIZ(InterfaceC990440blv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<InterfaceC990440blv> copyOnWriteArrayList = LIZJ;
        if (!copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.add(listener);
        }
    }
}
