package com.bytedance.android.xrtc.host;

import com.bytedance.android.xrsdk.api.host.IXrWsAbilityService;
import com.bytedance.android.xrsdk.api.model.ws.ChatRoomWsPSM;
import com.bytedance.android.xrsdk.api.model.ws.OpWsPSM;
import com.bytedance.android.xrsdk.api.model.ws.XRtcWsPSM;
import com.bytedance.android.xrtc.setting.XRtcWebAccessOptimizeSetting;
import com.bytedance.android.xrtc.ws.XRtcWsObserver;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import java.util.List;
import java.util.Set;
import kotlin.Pair;

/* loaded from: classes31.dex */
public final class XrWsAbilityServiceImpl implements IXrWsAbilityService {
    public static volatile XrWsAbilityServiceImpl LIZ;

    public static XrWsAbilityServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (XrWsAbilityServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrWsAbilityServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrWsAbilityService
    public final Integer LJFF() {
        XRtcWsObserver xRtcWsObserver = XRtcWsObserver.a;
        return XRtcWsObserver.c;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrWsAbilityService
    public final List<Pair<Integer, Integer>> LIZ() {
        return XRtcWebAccessOptimizeSetting.INSTANCE.getValue().getSupportWsMethod();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrWsAbilityService
    public final int LIZIZ() {
        return XRtcWebAccessOptimizeSetting.INSTANCE.getValue().getHttpMaxTryCount();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrWsAbilityService
    public final long LIZJ() {
        return XRtcWebAccessOptimizeSetting.INSTANCE.getValue().getWsTimeoutMillis();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrWsAbilityService
    public final int LIZLLL() {
        return XRtcWebAccessOptimizeSetting.INSTANCE.getValue().getWsMaxTryCount();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrWsAbilityService
    public final long LJI() {
        return XRtcWebAccessOptimizeSetting.INSTANCE.getValue().getHttpTimeoutMillis();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrWsAbilityService
    public final boolean isWsConnected() {
        XRtcWsObserver xRtcWsObserver = XRtcWsObserver.a;
        return WsServiceManager.INSTANCE.getWsChannelBridgeService().isWsConnected();
    }

    public static IXrWsAbilityService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrWsAbilityService.class, false);
        if (serviceFromMap != null) {
            return (IXrWsAbilityService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrWsAbilityService
    public final boolean LJ(int i, int i2) {
        XRtcWsObserver xRtcWsObserver = XRtcWsObserver.a;
        Set<XRtcWsPSM.Method> set = XRtcWsPSM.LIZ;
        if (i == XRtcWsPSM.LIZJ) {
            return ((Set) XRtcWsPSM.LIZIZ.getValue()).contains(XRtcWsPSM.LIZJ(i2));
        }
        if (i == OpWsPSM.LIZJ) {
            Set set2 = (Set) OpWsPSM.LIZIZ.getValue();
            OpWsPSM.Method method = OpWsPSM.Method.OPERATION;
            if (i2 != method.getVALUE()) {
                method = OpWsPSM.Method.REPLY;
                if (i2 != method.getVALUE()) {
                    method = OpWsPSM.Method.UNKNOWN;
                }
            }
            return set2.contains(method);
        }
        if (i == ChatRoomWsPSM.LIZJ) {
            return ((Set) ChatRoomWsPSM.LIZIZ.getValue()).contains(ChatRoomWsPSM.LIZJ(i2));
        }
        return false;
    }
}
