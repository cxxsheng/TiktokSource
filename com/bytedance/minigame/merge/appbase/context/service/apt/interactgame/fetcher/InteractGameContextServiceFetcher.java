package com.bytedance.minigame.merge.appbase.context.service.apt.interactgame.fetcher;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.service.protocol.account.AccountService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberService;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.interactgame.business.account.AccountServiceImpl;
import com.minigame.merge.interactgame.business.account.InteractPlatformServiceImpl;
import com.minigame.merge.interactgame.business.account.InteractUserInfoManager;
import com.minigame.merge.interactgame.business.ad.AdSiteServiceImpl;
import com.minigame.merge.interactgame.business.phonenumber.PhoneNumberServiceImpl;
import com.minigame.merge.interactgame.storage.InteractStorageServiceImpl;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class InteractGameContextServiceFetcher extends AbsContextServiceFetcher {
    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public Class<ContextService<?>> getContextServiceImplClass(String str) {
        return null;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public HashMap<Class<?>, Class<ContextService<?>>> getContextServiceImplClassMap() {
        HashMap<Class<?>, Class<ContextService<?>>> map = new HashMap<>();
        map.put(PhoneNumberService.class, PhoneNumberServiceImpl.class);
        map.put(PlatformService.class, InteractPlatformServiceImpl.class);
        map.put(AccountService.class, AccountServiceImpl.class);
        map.put(UserInfoManager.class, InteractUserInfoManager.class);
        map.put(AdSiteService.class, AdSiteServiceImpl.class);
        map.put(StorageService.class, InteractStorageServiceImpl.class);
        return map;
    }

    public static void preloadClass() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PhoneNumberServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractPlatformServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AccountServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractUserInfoManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AdSiteServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractStorageServiceImpl.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.app.con5.se.apt.int4.fet.int80", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
