package com.bytedance.minigame.merge.appbase.context.service.apt.miniprogram.fetcher;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class MiniprogramContextServiceFetcher extends AbsContextServiceFetcher {
    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(ShortcutService.class, ShortcutServiceImpl.class);
        return map;
    }

    public static void preloadClass() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShortcutServiceImpl.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.app.con5.se.apt.min35.fet.min105", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public Class getContextServiceImplClass(String str) {
        str.getClass();
        if (!str.equals("com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl")) {
            return null;
        }
        return ShortcutServiceImpl.class;
    }
}
