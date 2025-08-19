package com.bytedance.bdp.bdpbase.core;

import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface BdpPluginAdapterService extends IBdpService {
    boolean isPluginInstalled(String str);

    boolean isPluginInstalled(String str, String str2, String str3);

    boolean isPluginReady(String str);

    Class loadPluginClass(String str, String str2);
}
