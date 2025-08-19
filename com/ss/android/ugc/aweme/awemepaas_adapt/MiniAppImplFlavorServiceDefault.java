package com.ss.android.ugc.aweme.awemepaas_adapt;

import X.C1D5U;
import Y.AObjectS105S0000000_10;
import Y.AObjectS137S0000000_46;
import Y.AObjectS138S0000000_48;
import android.os.Build;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.view.ShortcutProxyActivity;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.m;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.UserService_extension;
import com.ss.android.ugc.aweme.services.MiniappLauncherServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* loaded from: classes47.dex */
public final class MiniAppImplFlavorServiceDefault implements IMiniAppImplFlavorService {
    public static volatile MiniAppImplFlavorServiceDefault LIZ;

    public static MiniAppImplFlavorServiceDefault LIZJ() {
        if (LIZ == null) {
            synchronized (MiniAppImplFlavorServiceDefault.class) {
                if (LIZ == null) {
                    LIZ = new MiniAppImplFlavorServiceDefault();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMiniAppImplFlavorService
    public final void adEnableHost() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMiniAppImplFlavorService
    public final void distrustABIsOpen() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMiniAppImplFlavorService
    public final void douyinAuthABIsOpen() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1D5U] */
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMiniAppImplFlavorService
    public final C1D5U getHostInfo() {
        return new BdpHostInfo() { // from class: X.1D5U
            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final SparseArray<String> extraInfo() {
                return null;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getDevicePlatform() {
                return "Android";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getUaName() {
                return "aweme";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final boolean isDebugMode() {
                return false;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getOsVersion() {
                return Build.VERSION.RELEASE;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getAppId() {
                return String.valueOf(C1271920j5v.LIZ);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getChannel() {
                return AppContextManager.INSTANCE.getChannel();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final long getHostStartUpElapsedRealtime() {
                return C997103oM.LIZ.LJIIIIZZ;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getInstallId() {
                return DeviceidManager.INSTANCE.tryGetInstallId();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getShortcutClassName() {
                return ShortcutProxyActivity.class.getName();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getVersionName() {
                return AppContextManager.INSTANCE.getVersionName();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getAppName() {
                return (String) AwemePaasTargetUtilsKt.call(new AObjectS138S0000000_48(10));
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getFeedbackKey() {
                return (String) AwemePaasTargetUtilsKt.call(new AObjectS137S0000000_46(5));
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getFileProvider() {
                return (String) AwemePaasTargetUtilsKt.call(new AObjectS105S0000000_10(3));
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getHostAbi() {
                return MiniappLauncherServiceImpl.createMiniappLauncherServicebyMonsterPlugin(false).getHostAbi();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getUpdateVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getVersionCode());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getPluginVersion() {
                MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
                BizType bizType = BizType.MINI_APP;
                miniAppPluginSelector.getClass();
                return String.valueOf(MiniAppPluginSelector.LIZ(bizType).getPluginVersionInCurrentProcess());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getDeviceId(String str) {
                try {
                    return UserService_extension.getServerDeviceId(new OfgAppIdToken(ClientKey.MicroApp, str));
                } catch (OfgException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.inf7.mo.dou45", "gdevid", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return "";
                }
            }
        };
    }

    public static IMiniAppImplFlavorService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppImplFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IMiniAppImplFlavorService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMiniAppImplFlavorService
    public final boolean LIZ(boolean z) {
        if (z) {
            MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
            BizType bizType = BizType.MINI_GAME;
            miniAppPluginSelector.getClass();
            MiniAppPluginSelector.LIZ(bizType).getClass();
            if (((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).canPreDownloadResourceByHost("plugin")) {
                m.LIZ(MiniAppPluginSelector.LIZ(bizType).LIZJ(), false, null);
                return false;
            }
        }
        return z;
    }
}
