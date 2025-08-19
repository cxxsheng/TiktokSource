package com.ss.android.ugc.aweme.cert.preload;

import X.C2219361Bmt;
import X.C2219421Bmz;
import X.C2219431Bn0;
import X.InterfaceC2219371Bmu;
import X.InterfaceC789150Uqk;
import android.content.Context;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.aliyun_verify_api.AliYunVerifyProxy;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.cert_api.AwemeCertProxy;
import com.ss.android.ugc.aweme.cert_api.preload.CertPreloadService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CertPreloadServiceImpl implements CertPreloadService {
    public static volatile CertPreloadServiceImpl LIZ;

    public static CertPreloadServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (CertPreloadServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CertPreloadServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public CertPreloadServiceImpl() {
        new HashMap();
    }

    public static CertPreloadService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(CertPreloadService.class, false);
        if (serviceFromMap != null) {
            return (CertPreloadService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.cert_api.preload.CertPreloadService
    public final boolean LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        CertPluginInstallWhenUseConfig certPluginInstallWhenUseConfig = C2219361Bmt.LIZ;
        CertPluginInstallWhenUseConfig certPluginInstallWhenUseConfig2 = (CertPluginInstallWhenUseConfig) settingsManager.getValueSafely("cert_plugin_install_when_use_settings", CertPluginInstallWhenUseConfig.class, certPluginInstallWhenUseConfig);
        if (certPluginInstallWhenUseConfig2 == null) {
            certPluginInstallWhenUseConfig2 = certPluginInstallWhenUseConfig;
        }
        boolean zOpen = certPluginInstallWhenUseConfig2.open();
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            CertPluginInstallWhenUseConfig certPluginInstallWhenUseConfig3 = (CertPluginInstallWhenUseConfig) SettingsManager.getInstance().getValueSafely("cert_plugin_install_when_use_settings", CertPluginInstallWhenUseConfig.class, certPluginInstallWhenUseConfig);
            if (certPluginInstallWhenUseConfig3 != null) {
                certPluginInstallWhenUseConfig = certPluginInstallWhenUseConfig3;
            }
            boolean zTeenModeOpen = certPluginInstallWhenUseConfig.teenModeOpen();
            if (zOpen && zTeenModeOpen) {
                return true;
            }
            return false;
        }
        return zOpen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.cert_api.preload.CertPreloadService
    public final boolean LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled("com.ss.android.ugc.aweme.cert_plugin"));
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        if (zBooleanValue) {
            if (AwemeCertProxy.INSTANCE.getCert() == null) {
                return false;
            }
            return true;
        }
        return zBooleanValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.cert_api.preload.CertPreloadService
    public final boolean LIZJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled("com.ss.android.ugc.aweme.aliyun_verify"));
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        if (zBooleanValue) {
            if (AliYunVerifyProxy.INSTANCE.getFacade() == null) {
                return false;
            }
            return true;
        }
        return zBooleanValue;
    }

    @Override // com.ss.android.ugc.aweme.cert_api.preload.CertPreloadService
    public final void mobReadSetting(String type, String realType) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(realType, "realType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("real_type", realType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("verify_read_client_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.cert.tracker.CertTracker", "com.ss.android.ugc.aweme.cert.tracker.CertTracker", "mobReadClientSettings", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.cert_api.preload.CertPreloadService
    public final void LIZLLL(Context context, boolean z, InterfaceC2219371Bmu interfaceC2219371Bmu) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LJII(context, z, "self", "com.ss.android.ugc.aweme.cert_plugin", interfaceC2219371Bmu);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.cert_api.preload.CertPreloadService
    public final void LJ(Context context, boolean z, InterfaceC2219371Bmu interfaceC2219371Bmu) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LJII(context, z, "ali_cloud", "com.ss.android.ugc.aweme.aliyun_verify", interfaceC2219371Bmu);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public static void LJII(Context context, boolean z, final String type, final String str, final InterfaceC2219371Bmu interfaceC2219371Bmu) {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryPreload Plugin ");
            sb.append(str);
            sb.append(" is installed");
            ALog.e("CertPreloadService", StringBuilderCache.release(sb));
            interfaceC2219371Bmu.onFinish(true, false);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryPreload Plugin ");
        sb2.append(str);
        sb2.append(" start");
        ALog.d("CertPreloadService", StringBuilderCache.release(sb2));
        Intrinsics.checkNotNullParameter(type, "type");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("start_time", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cert_plugin_try_preload_start", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.cert.tracker.CertTracker", "com.ss.android.ugc.aweme.cert.tracker.CertTracker", "mobPreloadStart", "(Ljava/lang/String;)J", "0");
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZIZ = str;
        c2219431Bn0.LIZ = context;
        c2219431Bn0.LIZJ = z;
        c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.1Bms
            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str2, boolean z2) {
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailedInMainThread(String str2, boolean z2, int i) {
                C789140Uqj.LIZ(this, str2, z2, i);
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onSuccessInMainThread(String str2, boolean z2) {
                C789140Uqj.LIZIZ(this, str2, z2);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String str2, boolean z2) {
                InterfaceC2219371Bmu interfaceC2219371Bmu2 = interfaceC2219371Bmu;
                if (interfaceC2219371Bmu2 != null) {
                    interfaceC2219371Bmu2.onFinish(true, false);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("tryPreload Plugin ");
                sb3.append(str);
                sb3.append(" success");
                ALog.e("CertPreloadService", StringBuilderCache.release(sb3));
                C2219141BmX.LIZJ(0, jCurrentTimeMillis, type);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String packageName, boolean z2, int i) {
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                if (i == -10) {
                    InterfaceC2219371Bmu interfaceC2219371Bmu2 = interfaceC2219371Bmu;
                    if (interfaceC2219371Bmu2 != null) {
                        interfaceC2219371Bmu2.onFinish(false, true);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("tryPreload Plugin ");
                    sb3.append(str);
                    sb3.append(" cancel");
                    ALog.e("CertPreloadService", StringBuilderCache.release(sb3));
                    C2219141BmX.LIZJ(2, jCurrentTimeMillis, type);
                    return;
                }
                InterfaceC2219371Bmu interfaceC2219371Bmu3 = interfaceC2219371Bmu;
                if (interfaceC2219371Bmu3 != null) {
                    interfaceC2219371Bmu3.onFinish(false, false);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("tryPreload Plugin ");
                sb4.append(str);
                sb4.append(" failed errorCode:");
                sb4.append(i);
                ALog.e("CertPreloadService", StringBuilderCache.release(sb4));
                C2219141BmX.LIZJ(1, jCurrentTimeMillis, type);
            }
        };
        iPluginServiceCreateIPluginServicebyMonsterPlugin.install(new C2219421Bmz(c2219431Bn0));
    }
}
