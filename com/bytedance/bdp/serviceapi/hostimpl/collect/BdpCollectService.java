package com.bytedance.bdp.serviceapi.hostimpl.collect;

import android.app.Activity;
import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpCollectService extends IBdpService {
    BdpCollectShowInfo getBdpCollectShowInfo(Context context, boolean z);

    boolean handleCollectResult(boolean z, boolean z2, String str, boolean z3, Activity activity, String str2, String str3, String str4, String str5, JSONObject jSONObject);
}
