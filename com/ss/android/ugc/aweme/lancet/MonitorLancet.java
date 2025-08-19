package com.ss.android.ugc.aweme.lancet;

import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.timon.network.api.service.INetTransDetectService;
import com.bytedance.timon.network.trans.detect.service.NetTransDetectServiceImpl;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.HashMap;
import me.ele.lancet.base.Origin;

/* loaded from: classes21.dex */
public class MonitorLancet {
    public static INetTransDetectService iNetTransDetectService;

    static {
        INetTransDetectService iNetTransDetectServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetTransDetectService.class, false);
        if (serviceFromMap != null) {
            iNetTransDetectServiceLIZJ = (INetTransDetectService) serviceFromMap;
        } else {
            iNetTransDetectServiceLIZJ = NetTransDetectServiceImpl.LIZJ();
        }
        iNetTransDetectService = iNetTransDetectServiceLIZJ;
    }

    public boolean sendLog(byte[] bArr) {
        detectMonitor("https://mon.snssdk.com/monitor/collect/batch/", bArr, null);
        return ((Boolean) Origin.call()).booleanValue();
    }

    public HttpResponse sendLog(String str, byte[] bArr) {
        HttpResponse httpResponse = (HttpResponse) Origin.call();
        detectMonitor(str, bArr, httpResponse);
        return httpResponse;
    }

    public static void detectMonitor(String str, byte[] bArr, HttpResponse httpResponse) {
        if (httpResponse == null) {
            iNetTransDetectService.LIZIZ(str, new HashMap<String, String>() { // from class: com.ss.android.ugc.aweme.lancet.MonitorLancet.1
            }, bArr);
        } else {
            iNetTransDetectService.LIZIZ(str, httpResponse.getHeaders(), bArr);
        }
    }
}
