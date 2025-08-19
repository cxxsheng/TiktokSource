package com.tt.miniapp.service.netconfig;

import android.content.Context;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface AppbrandNetConfigService extends IBdpService {
    String getEngineRequestType(Context context, String str);

    BdpRequestType getTTRequestType(Context context, String str);
}
