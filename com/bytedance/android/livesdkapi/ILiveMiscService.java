package com.bytedance.android.livesdkapi;

import X.C937320aOF;
import X.InterfaceC2266941DhR;
import X.InterfaceC923230a1W;
import X.InterfaceC937330aOG;
import X.InterfaceC937520aOZ;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.util.IScreenRotateMonitor;
import java.util.Map;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.livesdk.service.LiveMiscService")
/* loaded from: classes16.dex */
public interface ILiveMiscService extends IService {
    String getChannelPath(String str);

    InterfaceC937330aOG getClassLoadOptHelper();

    String getCurrentUserId();

    <T> T getLiveProperties(String str, T t2);

    C937320aOF getLogObserver();

    String getOriginalResolutionName(boolean z, String str);

    InterfaceC923230a1W getRxBus();

    InterfaceC2266941DhR getStatusBarAdapterHelper();

    InterfaceC937520aOZ getVBootHelper();

    boolean isPadABOn();

    boolean isPadInVSFullScreen();

    void monitorImageNetwork(Object obj);

    void monitorStatus(String str, int i, Map<String, ? extends Object> map);

    void monitorStatus(String str, int i, JSONObject jSONObject);

    void monitorStatusWithDuration(String str, int i, long j, Map<String, ? extends Object> map);

    void monitorStatusWithDuration(String str, int i, long j, JSONObject jSONObject);

    IScreenRotateMonitor screenRotateMonitor();

    <T> void setLiveProperties(String str, T t2);
}
