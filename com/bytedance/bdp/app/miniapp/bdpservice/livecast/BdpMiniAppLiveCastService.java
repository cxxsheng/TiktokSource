package com.bytedance.bdp.app.miniapp.bdpservice.livecast;

import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpMiniAppLiveCastService extends IBdpService {
    MiniAppLiveCastWrapper obtainScreenCaster(Context context, int i, String str, String str2, JSONObject jSONObject);
}
