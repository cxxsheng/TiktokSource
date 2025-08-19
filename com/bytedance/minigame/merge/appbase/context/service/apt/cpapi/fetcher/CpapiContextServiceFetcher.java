package com.bytedance.minigame.merge.appbase.context.service.apt.cpapi.fetcher;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.address.conetextservice.AddressService;
import com.bytedance.minigame.merge.appbase.cpapi.impl.CpApiServiceImpl;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.minigame.merge.appbase.route.contextservice.RouterService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class CpapiContextServiceFetcher extends AbsContextServiceFetcher {
    public static void preloadClass() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RouterService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CpApiServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AddressService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LaunchInfoService.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.app.con5.se.apt.cp.fet.cpa3", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(RouterService.class, RouterService.class);
        map.put(CpApiService.class, CpApiServiceImpl.class);
        map.put(AddressService.class, AddressService.class);
        map.put(LaunchInfoService.class, LaunchInfoService.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public Class getContextServiceImplClass(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1682088624:
                if (!str.equals("com.bytedance.minigame.merge.appbase.route.contextservice.RouterService")) {
                    return null;
                }
                return RouterService.class;
            case 914761643:
                if (!str.equals("com.bytedance.minigame.merge.appbase.address.conetextservice.AddressService")) {
                    return null;
                }
                return AddressService.class;
            case 1668983470:
                if (!str.equals("com.bytedance.minigame.merge.appbase.cpapi.impl.CpApiServiceImpl")) {
                    return null;
                }
                return CpApiServiceImpl.class;
            case 1912419563:
                if (!str.equals("com.bytedance.minigame.merge.appbase.launchoption.contextservice.LaunchInfoService")) {
                    return null;
                }
                return LaunchInfoService.class;
            default:
                return null;
        }
    }
}
