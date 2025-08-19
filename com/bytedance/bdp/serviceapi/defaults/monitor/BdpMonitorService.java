package com.bytedance.bdp.serviceapi.defaults.monitor;

import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpMonitorService extends IBdpService {
    BdpMonitor createMonitor(Context context, String str, JSONObject jSONObject, List<String> list);
}
