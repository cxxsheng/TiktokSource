package com.ss.android.ugc.aweme.miniapp.ad;

import X.C19HY;
import android.content.Context;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AdEventImpl implements C19HY {
    @Override // com.ss.android.excitingvideo.IAdEventListener
    public final void onAdEventV3(Context context, String str, JSONObject jSONObject) {
        IMonitorDepend monitorDepend = MiniAppService.inst().getMonitorDepend();
        if (monitorDepend != null) {
            monitorDepend.onEventV3(str, jSONObject);
        }
    }

    @Override // com.ss.android.excitingvideo.IAdEventListener
    public void onAdEvent(Context context, String str, String str2, long j, long j2, String str3, JSONObject jSONObject, int i) {
        IMonitorDepend monitorDepend = MiniAppService.inst().getMonitorDepend();
        if (monitorDepend != null) {
            monitorDepend.mobClick(context, "umeng", str, str2, j, j2, jSONObject);
        }
    }
}
