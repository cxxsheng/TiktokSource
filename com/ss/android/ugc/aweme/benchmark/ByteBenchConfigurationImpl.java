package com.ss.android.ugc.aweme.benchmark;

import X.C019J;
import X.C1791950wcg;
import X.C1G59;
import X.C2267981Dj7;
import X.C2268011DjA;
import X.C2268021DjB;
import X.C2268031DjC;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C530450KkS;
import X.C783500Uhd;
import X.InterfaceC1791960wch;
import X.InterfaceC19515211Gp;
import X.InterfaceC497690JWy;
import X.InterfaceC783510Uhe;
import android.app.Application;
import android.os.Build;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.benchmark.IBTCHConfiguration;
import com.bytedance.bdinstall.Level;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.property.ToolDisableBytenBenchEvent;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class ByteBenchConfigurationImpl implements IBTCHConfiguration {
    public static volatile ByteBenchConfigurationImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 103));

    public static ByteBenchConfigurationImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ByteBenchConfigurationImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ByteBenchConfigurationImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.benchmark.IBTCHConfiguration
    public final C2268011DjA LIZ() {
        byte b;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        String absolutePath;
        String currentUserID;
        InterfaceC19515211Gp interfaceC19515211Gp = new InterfaceC19515211Gp() { // from class: X.12IU
            @Override // X.InterfaceC19515211Gp
            public final Map<String, String> LIZ() {
                this.LIZ.getClass();
                Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.benchmark.ByteBenchConfigurationImpl$generateNetRequestHeaderImpl$providerAdapter$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                });
                String str = (String) pairBuildBDNetworkTag.first;
                String str2 = (String) pairBuildBDNetworkTag.second;
                HashMap map = new HashMap();
                if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
                    map.put(str, str2);
                }
                return map;
            }
        };
        synchronized (C2267981Dj7.class) {
            C2267981Dj7.LIZ = interfaceC19515211Gp;
        }
        C1791950wcg.LIZ(new InterfaceC1791960wch() { // from class: com.ss.android.ugc.aweme.benchmark.ByteBenchConfigurationImpl$getByteBenchConfig$2
            @Override // X.InterfaceC1791960wch
            public final void onEvent(String eventName, JSONObject data) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(data, "data");
                if (((Boolean) ToolDisableBytenBenchEvent.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(eventName, "bytebench_strategy_get_operation_cost_time")) {
                    return;
                }
                CreativeMonitorExperiment.LJII(eventName, new ALambdaS893S0100000_9(data, 102));
            }
        });
        C2268031DjC.LIZIZ();
        C783500Uhd.LIZ = (InterfaceC783510Uhe) this.LIZ.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        NetUtil.putCommonParamsWithLevel(linkedHashMap, true, Level.L1);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        if (applicationLIZIZ == null) {
            applicationLIZIZ = ApplicationHolder.getApplication();
        }
        C2268021DjB c2268021DjB = new C2268021DjB();
        c2268021DjB.LIZ = applicationLIZIZ;
        c2268021DjB.LIZJ = "https://api.amemv.com";
        c2268021DjB.LIZLLL = Build.MODEL;
        c2268021DjB.LJ = 0;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        c2268021DjB.LJFF = appContextManager.getAppId();
        c2268021DjB.LJI = appContextManager.getAppName();
        c2268021DjB.LJII = appContextManager.getVersionName();
        c2268021DjB.LJIIIIZZ = appContextManager.getUpdateVersionCode();
        c2268021DjB.LJIIIZ = DeviceRegisterManager.getDeviceId();
        if (C2268221DjV.LIZ() != null) {
            InterfaceC497690JWy interfaceC497690JWy = C2317371Fga.LJIJI;
            if (interfaceC497690JWy == null || (currentUserID = interfaceC497690JWy.getCurrentUserID()) == null) {
                currentUserID = "";
            }
            c2268021DjB.LJIIJ = currentUserID;
        }
        if (C019J.LIZ()) {
            b = 31;
        } else {
            b = 7;
        }
        c2268021DjB.LJIIJJI = b;
        if (FileCacheManagerServiceImpl.LJIIJ().isDeepCleanDowngrade()) {
            c2268021DjB.LJIILJJIL = true;
        }
        c2268021DjB.LJIIL = ABManager.getInstance().getBooleanValue(true, "enable_benchmark_open_runtime_decision", 31744, false);
        Application applicationLIZIZ2 = C2268221DjV.LIZIZ();
        if (applicationLIZIZ2 == null && (applicationLIZIZ2 = ApplicationHolder.getApplication()) == null) {
            C1G59.LJIILJJIL(C530450KkS.LIZIZ, "ByteBenchConfigurationImpl", "getWordSpace application is null.");
            absolutePath = "";
        } else {
            try {
                if (C019J.LIZ()) {
                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationLIZIZ2, null);
                } else {
                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = FileUtils.LJIIJJI(applicationLIZIZ2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ben.byt8", "gwospa2", "java/lang/Exception", ProfileManager.VERSION);
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationLIZIZ2);
            }
            absolutePath = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "bytebench").getAbsolutePath();
            Intrinsics.checkNotNull(absolutePath);
        }
        c2268021DjB.LIZIZ = absolutePath;
        c2268021DjB.LJIILIIL = linkedHashMap;
        return new C2268011DjA(c2268021DjB);
    }
}
