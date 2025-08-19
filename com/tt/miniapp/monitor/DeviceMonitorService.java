package com.tt.miniapp.monitor;

import X.C495160JNf;
import X.C495170JNg;
import X.C495180JNh;
import android.app.ActivityManager;
import android.os.Debug;
import android.os.Process;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.tt.miniapp.annie.BdpAnnieContainerService;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.memory.ResidentMemoryManager;
import com.tt.miniapp.monitor.MemoryMonitor;
import com.tt.miniapp.monitor.NetworkLevelMonitor;
import com.tt.miniapp.monitor.NetworkMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS156S0101000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class DeviceMonitorService extends ContextService<BdpAppContext> implements MemoryMonitor.OnMemoryChangeListener, NetworkMonitor.OnNetworkChangeListener, NetworkLevelMonitor.OnNetworkLevelChangeListener {
    public static final Companion Companion = new Companion();
    public static String TAG = "MonitorService";
    public final boolean isGameProcess;
    public MemoryDialogManager mMemoryDialogManager;
    public final Lazy mOnMemoryWarningCallbackAsync$delegate;
    public int memoryWarningAccLevel;
    public int memoryWarningTimes;
    public long monitorStartTimeMs;
    public int sysAvailMemoryMB;

    public interface MemoryDialogManager {
        boolean tryPopUpDialog(int i, int i2, int i3);
    }

    public static final class Companion {
        public final String getTAG() {
            return DeviceMonitorService.TAG;
        }

        public final void setTAG(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            DeviceMonitorService.TAG = str;
        }
    }

    private final boolean getMOnMemoryWarningCallbackAsync() {
        return ((Boolean) this.mOnMemoryWarningCallbackAsync$delegate.getValue()).booleanValue();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        MemoryMonitor.INSTANCE.unregister(this);
        NetworkMonitor.INSTANCE.unregister(this);
        NetworkLevelMonitor.INSTANCE.unRegister(this);
    }

    public final void start() {
        MemoryMonitor.INSTANCE.register(this);
        NetworkMonitor.INSTANCE.register(this);
        NetworkLevelMonitor.INSTANCE.register(this);
        this.monitorStartTimeMs = System.currentTimeMillis();
    }

    public final void setMemoryDialogManager(MemoryDialogManager memoryDialogManager) {
        Intrinsics.checkNotNullParameter(memoryDialogManager, "memoryDialogManager");
        this.mMemoryDialogManager = memoryDialogManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceMonitorService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.monitorStartTimeMs = System.currentTimeMillis();
        this.isGameProcess = ProcessUtil.isMiniGameProcess(HostAppInfoUtil.getHostApplication());
        this.mOnMemoryWarningCallbackAsync$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(564));
    }

    @Override // com.tt.miniapp.monitor.MemoryMonitor.OnMemoryChangeListener
    public void onTrimMemory(int i) {
        if (i != 5 && i != 10 && i != 15) {
            return;
        }
        ResidentMemoryManager.INSTANCE.onMemoryWarning(getAppContext().getAppInfo().isGame());
        if (getMOnMemoryWarningCallbackAsync()) {
            BdpPool.runOnAsyncIfMain(new ALambdaS156S0101000_11(this, i, 15));
            return;
        }
        onMemoryWarning(i);
        MemoryDialogManager memoryDialogManager = this.mMemoryDialogManager;
        if (memoryDialogManager == null) {
            return;
        }
        memoryDialogManager.tryPopUpDialog(this.memoryWarningTimes, this.memoryWarningAccLevel, this.sysAvailMemoryMB);
    }

    @Override // com.tt.miniapp.monitor.NetworkLevelMonitor.OnNetworkLevelChangeListener
    public void onNetworkLevelChange(int i) {
        String newNetType = NetUtil.getNewNetType(getAppContext().getApplicationContext());
        if (i <= 1) {
            newNetType = "none";
        }
        JsRuntime jsRuntime = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).getJsRuntime();
        if (jsRuntime != null) {
            C495170JNg c495170JNg = new C495170JNg();
            c495170JNg.LIZ.put("networkLevel", Integer.valueOf(i));
            c495170JNg.LIZ.put("networkType", newNetType);
            jsRuntime.sendJsonDataToJsCore("onNetworkLevelChange", new BdpCpApiInvokeParam(c495170JNg.LIZ).toJson().toJson(), null).start();
        }
    }

    public final void onMemoryWarning(int i) {
        String str;
        Debug.MemoryInfo memoryInfo;
        try {
            JsRuntime jsRuntime = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).getJsRuntime();
            if (jsRuntime != null) {
                C495160JNf c495160JNf = new C495160JNf();
                c495160JNf.LIZ.put("level", Integer.valueOf(i));
                jsRuntime.sendJsonDataToJsCore("onMemoryWarning", new BdpCpApiInvokeParam(c495160JNf.LIZ).toJson().toJson(), null).start();
            }
            if (this.isGameProcess && ResidentMemoryManager.INSTANCE.canTriggerGc()) {
                JsRuntimeService jsRuntimeService = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
                if (jsRuntimeService.getJsRuntime() != null) {
                    jsRuntimeService.postOnJsc("onMemoryWarning:tt.triggerGC()", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.monitor.DeviceMonitorService$onMemoryWarning$2$1
                        @Override // com.he.jsbinding.JsEngine.ScopeCallback
                        public final void run(JsScopedContext ctx) {
                            Intrinsics.checkNotNullParameter(ctx, "ctx");
                            ctx.eval("if (tt.triggerGC) { tt.triggerGC(); }", (String) null);
                        }
                    });
                }
            }
            Object systemService = getAppContext().getApplicationContext().getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager activityManager = (ActivityManager) systemService;
            int totalPss = 0;
            Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()});
            if (processMemoryInfo != null && (memoryInfo = (Debug.MemoryInfo) ArraysKt___ArraysKt.firstOrNull(processMemoryInfo)) != null) {
                totalPss = memoryInfo.getTotalPss();
            }
            ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo2);
            ((SensitiveService) BdpManager.getInst().getService(SensitiveService.class)).onMemoryWarning(i, totalPss);
            this.memoryWarningAccLevel += i;
            long j = 1048576;
            this.sysAvailMemoryMB = (int) (memoryInfo2.availMem / j);
            EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_memorywarning_report", getAppContext(), null, null);
            builder.kv("usedMemory", Integer.valueOf(totalPss));
            builder.kv("type", 1);
            builder.kv("level", Integer.valueOf(i));
            builder.kv("duration", Long.valueOf(System.currentTimeMillis() - this.monitorStartTimeMs));
            if (this.memoryWarningTimes == 0) {
                str = "true";
            } else {
                str = "false";
            }
            builder.kv("is_first_time", str);
            int i2 = this.memoryWarningTimes + 1;
            this.memoryWarningTimes = i2;
            builder.kv("warning_times", Integer.valueOf(i2));
            builder.kv("warning_acc_level", Integer.valueOf(this.memoryWarningAccLevel));
            long j2 = 1024;
            builder.kv("available_memory", Long.valueOf(memoryInfo2.availMem / j2));
            builder.kv("total_sys_memory", Long.valueOf(memoryInfo2.totalMem / j2));
            builder.flush();
            BdpAppContextLogger log = getAppContext().getLog();
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#onMemoryWarning level=");
            sb.append(i);
            sb.append(", usedMemory=");
            sb.append(totalPss / 1024);
            sb.append(" MB, sysMemory=");
            sb.append(memoryInfo2.totalMem / j);
            sb.append(" MB, availMem=");
            sb.append(memoryInfo2.availMem / j);
            sb.append(" MB, warningTimes=");
            sb.append(this.memoryWarningTimes);
            log.i(str2, StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.mon.dev20", "omem2war", "java/lang/Throwable", ProfileManager.VERSION);
            BdpAppContextLogger log2 = getAppContext().getLog();
            String str3 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#onMemoryWarning (catch error) level=");
            sb2.append(i);
            log2.e(str3, StringBuilderCache.release(sb2), th);
        }
    }

    @Override // com.tt.miniapp.monitor.NetworkMonitor.OnNetworkChangeListener
    public void onNetworkChange(boolean z, String networkType) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        C495180JNh c495180JNh = new C495180JNh();
        c495180JNh.LIZ.put("isConnected", Boolean.valueOf(z));
        c495180JNh.LIZ.put("networkType", networkType);
        JSONObject json = new BdpCpApiInvokeParam(c495180JNh.LIZ).toJson().toJson();
        ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).sendMsgToLynxTmaCore(getAppContext(), "onNetworkStatusChange", json);
        JsRuntime jsRuntime = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).getJsRuntime();
        if (jsRuntime != null) {
            jsRuntime.sendJsonDataToJsCore("onNetworkStatusChange", json, null).start();
        }
    }
}
