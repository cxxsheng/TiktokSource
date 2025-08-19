package com.bytedance.android.livesdk.utils;

import X.C1747906mA;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class LiveAdTrackUtil {
    static {
        new LiveAdTrackUtil();
    }

    @JvmStatic
    public static final void trackAutoEnterAdClickEvent(DataCenter dataCenter, JSONObject adExtra) {
        Intrinsics.checkNotNullParameter(adExtra, "adExtra");
        if (dataCenter != null && DouPlusUtil.enterRoomNeedClick(dataCenter)) {
            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
            C1747906mA c1747906mA = new C1747906mA();
            ((HashMap) c1747906mA.LIZ).put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(adExtra));
            Map<String, String> mapLJFF = DouPlusUtil.LJFF(dataCenter);
            if (!mapLJFF.isEmpty()) {
                ((HashMap) c1747906mA.LIZ).putAll(mapLJFF);
            }
            if ("live_automatic".length() > 0) {
                ((HashMap) c1747906mA.LIZ).put("refer", "live_automatic");
            }
            iLiveDouPlusService.logEvent(true, "live_ad", "click", c1747906mA.LIZ);
        }
    }
}
