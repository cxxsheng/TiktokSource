package com.bytedance.bdp.app.miniapp.module;

import X.C0J6A;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.app.miniapp.se.security.censor.InfoCensorServiceImpl;
import com.bytedance.bdp.app.miniapp.se.security.image.ImageDetectionServiceImpl;
import com.bytedance.bdp.app.miniapp.temp.ReverseDepsContextService;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.miniapp.business.download.DownloadServiceImpl;
import com.tt.miniapp.about.AboutService;
import com.tt.miniapp.business.device.DeviceServiceImpl;
import com.tt.miniapp.event.ApiInvokeInfoService;
import com.tt.miniapp.event.origin.OriginHelper;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.monitor.DeviceMonitorService;
import com.tt.miniapp.net.NetBus;
import com.tt.miniapp.secrecy.MiniAppSecrecyService;
import com.tt.miniapp.secrecy.ui.SecrecyUIHelper;
import com.tt.miniapp.websocket.mgr.SocketManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class CommonBasicModule extends AppBaseModule {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS307S0000000_11.get$arr$(92));

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public final AbsContextServiceFetcher getContextServiceFetcher() {
        return (AbsContextServiceFetcher) this.LIZ.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public final void preloadClass() {
        int i = C0J6A.LIZ;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InfoCensorServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImageDetectionServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReverseDepsContextService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DeviceServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiInvokeInfoService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DeviceMonitorService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniAppSecrecyService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DownloadServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SwitchManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(NetBus.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AboutService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SecrecyUIHelper.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DiversionTool.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SocketManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OriginHelper.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.con5.se.apt.com163.fet.com367", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
