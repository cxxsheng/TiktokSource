package com.tt.miniapp.cpu;

import android.app.Application;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class JatoController {
    public static final JatoController INSTANCE;
    public static final BdpCpuSetService.BdpJatoConfig config;
    public static final Lazy initJitBlockSuccess$delegate;
    public static final Lazy jatoSettings$delegate;
    public static final BdpCpuSetService service;

    @JvmStatic
    public static /* synthetic */ void getConfig$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getInitJitBlockSuccess$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getJatoSettings$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getService$annotations() {
    }

    @JvmStatic
    public static final void init() {
    }

    @JvmStatic
    public static final boolean enableLaunchSceneBlockGc() {
        return config.launchSceneBlockGc;
    }

    @JvmStatic
    public static final void bindBigCore() {
        BdpCpuSetService bdpCpuSetService;
        if (config.bigCoreEnable && (bdpCpuSetService = service) != null) {
            bdpCpuSetService.bindBigCore();
        }
    }

    @JvmStatic
    public static final void disableClassVerifyAlways() {
        BdpCpuSetService bdpCpuSetService;
        if (config.nonClassVerifyAlways && (bdpCpuSetService = service) != null) {
            bdpCpuSetService.disableClassVerify();
        }
    }

    @JvmStatic
    public static final void exeOnPreload() {
        BdpPool.executeQuickly(AFLambdaS349S0000000_51.get$arr$(238));
    }

    public static final boolean getInitJitBlockSuccess() {
        return ((Boolean) initJitBlockSuccess$delegate.getValue()).booleanValue();
    }

    public static final JSONObject getJatoSettings() {
        return (JSONObject) jatoSettings$delegate.getValue();
    }

    @JvmStatic
    public static final void lightJitBlockStart() {
        BdpCpuSetService bdpCpuSetService;
        if (getInitJitBlockSuccess() && (bdpCpuSetService = service) != null) {
            bdpCpuSetService.lightJitBlockStart();
        }
    }

    @JvmStatic
    public static final void lightJitBlockStop() {
        BdpCpuSetService bdpCpuSetService;
        if (getInitJitBlockSuccess() && (bdpCpuSetService = service) != null) {
            bdpCpuSetService.lightJitBlockStop();
        }
    }

    @JvmStatic
    public static final void resetCoreBind() {
        BdpCpuSetService bdpCpuSetService;
        if (config.bigCoreEnable && (bdpCpuSetService = service) != null) {
            bdpCpuSetService.resetCoreBind();
        }
    }

    @JvmStatic
    public static final void setCompilerOptionsExplicit() {
        BdpCpuSetService bdpCpuSetService;
        if (config.disableJitInlineAndDebugInfo && (bdpCpuSetService = service) != null) {
            bdpCpuSetService.setCompilerOptionsExplicit(0, false);
        }
    }

    @JvmStatic
    public static final void startBlockGcForLaunch() {
        BdpCpuSetService bdpCpuSetService;
        if (config.launchSceneBlockGc && (bdpCpuSetService = service) != null) {
            bdpCpuSetService.startBlockGc("launch");
        }
    }

    @JvmStatic
    public static final void stopBlockGcForLaunch() {
        BdpCpuSetService bdpCpuSetService;
        if (config.launchSceneBlockGc && (bdpCpuSetService = service) != null) {
            bdpCpuSetService.stopBlockGc("launch");
        }
    }

    @JvmStatic
    public static final void logCutStart() {
        BdpCpuSetService bdpCpuSetService;
        if (!DebugUtil.DEBUG && config.useLogCut && (bdpCpuSetService = service) != null) {
            bdpCpuSetService.logCutStart();
        }
    }

    static {
        JatoController jatoController = new JatoController();
        INSTANCE = jatoController;
        jatoSettings$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(528));
        config = new BdpCpuSetService.BdpJatoConfig();
        service = (BdpCpuSetService) BdpManager.getInst().getService(BdpCpuSetService.class);
        jatoController.initJatoXLConfig();
        initJitBlockSuccess$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(239));
    }

    private final void initJatoXLConfig() {
        boolean zOptBoolean;
        BdpCpuSetService bdpCpuSetService = service;
        if (bdpCpuSetService == null) {
            return;
        }
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        JSONObject jatoSettings = getJatoSettings();
        if (jatoSettings == null) {
            return;
        }
        if (ProcessUtil.isMiniAppProcess(hostApplication)) {
            zOptBoolean = jatoSettings.optBoolean("enable", true);
        } else if (ProcessUtil.isMainProcess(hostApplication)) {
            zOptBoolean = jatoSettings.optBoolean("mainProcessEnable", true);
        } else {
            zOptBoolean = false;
        }
        BdpCpuSetService.BdpJatoConfig bdpJatoConfig = config;
        bdpJatoConfig.enable = zOptBoolean;
        if (!zOptBoolean) {
            return;
        }
        bdpJatoConfig.nonClassVerifyAlways = jatoSettings.optBoolean("nonClassVerifyAlways", true);
        bdpJatoConfig.launchSceneBlockGc = jatoSettings.optBoolean("launchSceneBlockGc", true);
        bdpJatoConfig.useLogCut = jatoSettings.optBoolean("useLogCut", true);
        bdpJatoConfig.disableJitInlineAndDebugInfo = jatoSettings.optBoolean("disableJitInlineAndDebugInfo", true);
        bdpJatoConfig.jitBlock = jatoSettings.optInt("jitBlock", 5000000);
        bdpCpuSetService.initJatoXL(bdpJatoConfig);
        disableClassVerifyAlways();
        logCutStart();
        setCompilerOptionsExplicit();
        exeOnPreload();
        if (bdpCpuSetService.isInited()) {
            if (DebugUtil.DEBUG) {
                BdpLogger.d("JatoController", "JatoXL初始化", "成功", "config=", bdpJatoConfig, new Exception("call stack"));
                return;
            }
            return;
        }
        BdpLogger.e("JatoController", "JatoXL初始化", "失败", "config=", bdpJatoConfig, new Exception("call stack"));
    }

    @JvmStatic
    public static final void exeOnLaunch(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        BdpPool.executeQuickly(new ALambdaS882S0100000_51(appContext, 376));
    }
}
