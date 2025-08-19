package com.ss.android.ugc.aweme.lancet.refact;

import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.IPOIDebugTrackInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.IMobClickDebugInvoker;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class MobClickDebugInvoker implements IMobClickDebugInvoker {
    public static volatile MobClickDebugInvoker singletonServiceImplInstanceOfSPI;

    public static MobClickDebugInvoker createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (MobClickDebugInvoker.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new MobClickDebugInvoker();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static IMobClickDebugInvoker createIMobClickDebugInvokerbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMobClickDebugInvoker.class, z);
        if (serviceFromMap != null) {
            return (IMobClickDebugInvoker) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.common.IMobClickDebugInvoker
    public void invokeDebugOnEvent(String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.common.IMobClickDebugInvoker
    public void invokeDebugOnEvent(String str, Map<String, String> map) {
    }

    public void invokeDebugOnEventForTracker(String str, JSONObject jSONObject) {
        IPOIDebugTrackInterceptor iPOIDebugTrackInterceptor;
        if (!TextUtils.isEmpty(str) && (iPOIDebugTrackInterceptor = (IPOIDebugTrackInterceptor) ServiceManager.get().getService(IPOIDebugTrackInterceptor.class)) != null) {
            iPOIDebugTrackInterceptor.invokeDebugOnEvent(str, jSONObject, true);
        }
    }
}
