package com.bytedance.bdp.app.miniapp.lynx.env;

import X.C0JN2;
import android.app.Activity;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.service.IAnnieXActivityResult;
import com.bytedance.android.anniex.ability.service.IAnnieXCustomActivityService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.lynx.BdpBulletService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpAnnieXCustomActivityService implements IAnnieXCustomActivityService {
    @Override // com.bytedance.android.anniex.ability.service.IAnnieXCustomActivityService
    public final IAnnieXActivityResult outerOnActivityResult() {
        return new C0JN2();
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXCustomActivityService
    public final Class<? extends Activity> LJJIFFI(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (!Intrinsics.areEqual(Uri.parse(schema).getHost(), SchemaInfo.Host.MICROAPP.getValue())) {
            return ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).getBulletContainerActivityClass();
        }
        String shortcutClassName = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getShortcutClassName();
        Class<? extends Activity> clsAsSubclass = null;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(shortcutClassName);
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                clsAsSubclass = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.asSubclass(Activity.class);
                return clsAsSubclass;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ly.env.bdp82", "gxsho8staccla3", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can not find ");
            sb.append(shortcutClassName);
            BdpLogger.e("BdpAnnieXCustomActivityService", StringBuilderCache.release(sb));
        }
        return clsAsSubclass;
    }
}
