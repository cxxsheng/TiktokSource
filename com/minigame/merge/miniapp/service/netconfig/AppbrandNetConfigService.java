package com.minigame.merge.miniapp.service.netconfig;

import android.content.Context;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes30.dex */
public interface AppbrandNetConfigService extends IBdpService {
    String getEngineRequestType(BdpAppContext bdpAppContext);

    BdpRequestType getTTRequestType(Context context, String str);
}
