package com.tt.miniapp.process.manager.base;

import android.app.Activity;
import android.app.Application;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.process.BdpProcessManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ProcessManager {
    public static final ProcessManager INSTANCE = new ProcessManager();
    public static final Lazy application$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(297));
    public static final Lazy hostProcessMonitor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(593));
    public static ILaunchPool interactLaunchPool;
    public static ILaunchPool miniAppILaunchPool;
    public static ILaunchPool miniGameILaunchPool;
    public static ILaunchPool scGameILaunchPool;
    public static ILaunchPool unityGameILaunchPool;

    @JvmStatic
    public static /* synthetic */ void getApplication$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getHostProcessMonitor$annotations() {
    }

    public static final Application getApplication() {
        Object value = application$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-application>(...)");
        return (Application) value;
    }

    public static final ProcessMonitor getHostProcessMonitor() {
        return (ProcessMonitor) hostProcessMonitor$delegate.getValue();
    }

    @JvmStatic
    public static final boolean hasGameProcessExist() {
        ILaunchPool iLaunchPool = miniGameILaunchPool;
        if (iLaunchPool != null) {
            return iLaunchPool.hasSubProcessExist();
        }
        return false;
    }

    @JvmStatic
    public static final boolean hasUnityGameProcessExist() {
        ILaunchPool iLaunchPool = unityGameILaunchPool;
        if (iLaunchPool != null) {
            return iLaunchPool.hasSubProcessExist();
        }
        return false;
    }

    @JvmStatic
    public static final boolean isAppXProcessExist() {
        ProcessMonitor processMonitorWithProcessIdentify;
        ILaunchPool iLaunchPool = miniAppILaunchPool;
        if (iLaunchPool != null && (processMonitorWithProcessIdentify = iLaunchPool.getProcessMonitorWithProcessIdentify(":miniappX")) != null) {
            return processMonitorWithProcessIdentify.isProcessExist();
        }
        return false;
    }

    static {
        if (ProcessUtil.isMainProcess(getApplication())) {
            BdpProcessManager.getInstance().processManagerCb = new BdpProcessManager.IBdpProcessManager() { // from class: com.tt.miniapp.process.manager.base.ProcessManager.1
                @Override // com.bytedance.bdp.appbase.process.BdpProcessManager.IBdpProcessManager
                public boolean finishApp(String appId) {
                    Intrinsics.checkNotNullParameter(appId, "appId");
                    LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(appId);
                    if (bindLaunchInfo != null) {
                        bindLaunchInfo.forceRelease();
                        return true;
                    }
                    return true;
                }

                @Override // com.bytedance.bdp.appbase.process.BdpProcessManager.IBdpProcessManager
                public String getProcessIdentity(String appId) {
                    ProcessMonitor processMonitor;
                    Intrinsics.checkNotNullParameter(appId, "appId");
                    LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(appId);
                    if (bindLaunchInfo != null && (processMonitor = bindLaunchInfo.getProcessMonitor()) != null) {
                        return processMonitor.processIdentity;
                    }
                    return null;
                }
            };
        }
    }

    @JvmStatic
    public static final void finishAllApp() {
        ILaunchPool iLaunchPool = interactLaunchPool;
        if (iLaunchPool != null) {
            iLaunchPool.finishAllApp();
        }
        ILaunchPool iLaunchPool2 = miniAppILaunchPool;
        if (iLaunchPool2 != null) {
            iLaunchPool2.finishAllApp();
        }
        ILaunchPool iLaunchPool3 = miniGameILaunchPool;
        if (iLaunchPool3 != null) {
            iLaunchPool3.finishAllApp();
        }
        ILaunchPool iLaunchPool4 = scGameILaunchPool;
        if (iLaunchPool4 != null) {
            iLaunchPool4.finishAllApp();
        }
        ILaunchPool iLaunchPool5 = unityGameILaunchPool;
        if (iLaunchPool5 != null) {
            iLaunchPool5.finishAllApp();
        }
    }

    @JvmStatic
    public static final void finishAllAppAndKillProcess() {
        ILaunchPool iLaunchPool = interactLaunchPool;
        if (iLaunchPool != null) {
            iLaunchPool.finishAllApp();
        }
        ILaunchPool iLaunchPool2 = miniAppILaunchPool;
        if (iLaunchPool2 != null) {
            iLaunchPool2.finishAllAppAndKillProcess();
        }
        ILaunchPool iLaunchPool3 = miniGameILaunchPool;
        if (iLaunchPool3 != null) {
            iLaunchPool3.finishAllAppAndKillProcess();
        }
        ILaunchPool iLaunchPool4 = scGameILaunchPool;
        if (iLaunchPool4 != null) {
            iLaunchPool4.finishAllAppAndKillProcess();
        }
        ILaunchPool iLaunchPool5 = unityGameILaunchPool;
        if (iLaunchPool5 != null) {
            iLaunchPool5.finishAllAppAndKillProcess();
        }
    }

    @JvmStatic
    public static final void setInteractLaunchPool(ILaunchPool launchPool) {
        Intrinsics.checkNotNullParameter(launchPool, "launchPool");
        interactLaunchPool = launchPool;
    }

    @JvmStatic
    public static final void setMiniAppLaunchPool(ILaunchPool launchPool) {
        Intrinsics.checkNotNullParameter(launchPool, "launchPool");
        miniAppILaunchPool = launchPool;
    }

    @JvmStatic
    public static final void setMiniGameLaunchPool(ILaunchPool launchPool) {
        Intrinsics.checkNotNullParameter(launchPool, "launchPool");
        miniGameILaunchPool = launchPool;
    }

    @JvmStatic
    public static final void setScGameLaunchPool(ILaunchPool launchPool) {
        Intrinsics.checkNotNullParameter(launchPool, "launchPool");
        scGameILaunchPool = launchPool;
    }

    @JvmStatic
    public static final void setUnityGameLaunchPool(ILaunchPool launchPool) {
        Intrinsics.checkNotNullParameter(launchPool, "launchPool");
        unityGameILaunchPool = launchPool;
    }

    @JvmStatic
    public static final LaunchInfo getBindLaunchInfo(SchemaInfo schemaInfo) {
        ILaunchPool launchPool;
        if (schemaInfo == null || (launchPool = getLaunchPool(schemaInfo.getTechType())) == null) {
            return null;
        }
        return launchPool.getBindLaunchInfo(schemaInfo.getAppId());
    }

    @JvmStatic
    public static final void addStatusListener(ProcessStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!ProcessUtil.isMainProcess(getApplication()) && DebugUtil.DEBUG) {
            throw new Exception("Only main process allow add listener.");
        }
        ILaunchPool iLaunchPool = miniAppILaunchPool;
        if (iLaunchPool != null) {
            iLaunchPool.addStatusListener(listener);
        }
        ILaunchPool iLaunchPool2 = miniGameILaunchPool;
        if (iLaunchPool2 != null) {
            iLaunchPool2.addStatusListener(listener);
        }
        ILaunchPool iLaunchPool3 = scGameILaunchPool;
        if (iLaunchPool3 != null) {
            iLaunchPool3.addStatusListener(listener);
        }
        ILaunchPool iLaunchPool4 = unityGameILaunchPool;
        if (iLaunchPool4 != null) {
            iLaunchPool4.addStatusListener(listener);
        }
    }

    @JvmStatic
    public static final void removeStatusListener(ProcessStatusListener listener) throws Exception {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!ProcessUtil.isMainProcess(getApplication()) && DebugUtil.DEBUG) {
            throw new Exception("Only main process allow remove listener.");
        }
        ILaunchPool iLaunchPool = miniAppILaunchPool;
        if (iLaunchPool != null) {
            iLaunchPool.removeStatusListener(listener);
        }
        ILaunchPool iLaunchPool2 = miniGameILaunchPool;
        if (iLaunchPool2 != null) {
            iLaunchPool2.removeStatusListener(listener);
        }
        ILaunchPool iLaunchPool3 = scGameILaunchPool;
        if (iLaunchPool3 != null) {
            iLaunchPool3.removeStatusListener(listener);
        }
        ILaunchPool iLaunchPool4 = unityGameILaunchPool;
        if (iLaunchPool4 != null) {
            iLaunchPool4.removeStatusListener(listener);
        }
    }

    @JvmStatic
    public static final LaunchInfo getBindLaunchInfo(String str) {
        ILaunchPool iLaunchPool;
        ILaunchPool iLaunchPool2;
        ILaunchPool iLaunchPool3;
        LaunchInfo bindLaunchInfo;
        ILaunchPool iLaunchPool4;
        if (str == null) {
            return null;
        }
        int techTypeFromAppId = SchemaChecker.getTechTypeFromAppId(str);
        if (techTypeFromAppId == 2 || techTypeFromAppId == 7) {
            techTypeFromAppId = ((BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class)).getGameTechType(techTypeFromAppId, str);
        }
        if (techTypeFromAppId != 0) {
            ILaunchPool launchPool = getLaunchPool(techTypeFromAppId);
            if (launchPool != null) {
                return launchPool.getBindLaunchInfo(str);
            }
            if (techTypeFromAppId != 16 || (iLaunchPool4 = miniAppILaunchPool) == null) {
                return null;
            }
            return iLaunchPool4.getBindLaunchInfo(str);
        }
        ILaunchPool iLaunchPool5 = miniAppILaunchPool;
        if ((iLaunchPool5 == null || (bindLaunchInfo = iLaunchPool5.getBindLaunchInfo(str)) == null) && (((iLaunchPool = miniGameILaunchPool) == null || (bindLaunchInfo = iLaunchPool.getBindLaunchInfo(str)) == null) && (((iLaunchPool2 = interactLaunchPool) == null || (bindLaunchInfo = iLaunchPool2.getBindLaunchInfo(str)) == null) && ((iLaunchPool3 = scGameILaunchPool) == null || (bindLaunchInfo = iLaunchPool3.getBindLaunchInfo(str)) == null)))) {
            ILaunchPool iLaunchPool6 = unityGameILaunchPool;
            if (iLaunchPool6 == null) {
                return null;
            }
            return iLaunchPool6.getBindLaunchInfo(str);
        }
        return bindLaunchInfo;
    }

    @JvmStatic
    public static final ILaunchPool getLaunchPool(int i) {
        ILaunchPool iLaunchPool = interactLaunchPool;
        if (iLaunchPool != null && Arrays.binarySearch(iLaunchPool.supportTechType(), Integer.valueOf(i)) >= 0) {
            return iLaunchPool;
        }
        ILaunchPool iLaunchPool2 = miniGameILaunchPool;
        if (iLaunchPool2 != null && Arrays.binarySearch(iLaunchPool2.supportTechType(), Integer.valueOf(i)) >= 0) {
            return iLaunchPool2;
        }
        ILaunchPool iLaunchPool3 = unityGameILaunchPool;
        if (iLaunchPool3 != null && Arrays.binarySearch(iLaunchPool3.supportTechType(), Integer.valueOf(i)) >= 0) {
            return iLaunchPool3;
        }
        ILaunchPool iLaunchPool4 = scGameILaunchPool;
        if (iLaunchPool4 != null && Arrays.binarySearch(iLaunchPool4.supportTechType(), Integer.valueOf(i)) >= 0) {
            return iLaunchPool4;
        }
        return miniAppILaunchPool;
    }

    @JvmStatic
    public static final ProcessMonitor getProcessMonitorWithProcessIdentify(String str) {
        ILaunchPool iLaunchPool;
        ILaunchPool iLaunchPool2;
        ILaunchPool iLaunchPool3;
        ProcessMonitor processMonitorWithProcessIdentify;
        if (str == null) {
            return null;
        }
        if (Intrinsics.areEqual(str, getHostProcessMonitor().processIdentity)) {
            return getHostProcessMonitor();
        }
        ILaunchPool iLaunchPool4 = miniAppILaunchPool;
        if ((iLaunchPool4 == null || (processMonitorWithProcessIdentify = iLaunchPool4.getProcessMonitorWithProcessIdentify(str)) == null) && (((iLaunchPool = interactLaunchPool) == null || (processMonitorWithProcessIdentify = iLaunchPool.getProcessMonitorWithProcessIdentify(str)) == null) && (((iLaunchPool2 = miniGameILaunchPool) == null || (processMonitorWithProcessIdentify = iLaunchPool2.getProcessMonitorWithProcessIdentify(str)) == null) && ((iLaunchPool3 = scGameILaunchPool) == null || (processMonitorWithProcessIdentify = iLaunchPool3.getProcessMonitorWithProcessIdentify(str)) == null)))) {
            ILaunchPool iLaunchPool5 = unityGameILaunchPool;
            if (iLaunchPool5 == null) {
                return null;
            }
            return iLaunchPool5.getProcessMonitorWithProcessIdentify(str);
        }
        return processMonitorWithProcessIdentify;
    }

    @JvmStatic
    public static final ProcessMonitor getProcessMonitorWithProcessName(String str) {
        ILaunchPool iLaunchPool;
        ILaunchPool iLaunchPool2;
        ILaunchPool iLaunchPool3;
        ProcessMonitor processMonitorWithProcessName;
        if (str == null) {
            return null;
        }
        if (Intrinsics.areEqual(str, getHostProcessMonitor().processName)) {
            return getHostProcessMonitor();
        }
        ILaunchPool iLaunchPool4 = miniAppILaunchPool;
        if ((iLaunchPool4 == null || (processMonitorWithProcessName = iLaunchPool4.getProcessMonitorWithProcessName(str)) == null) && (((iLaunchPool = interactLaunchPool) == null || (processMonitorWithProcessName = iLaunchPool.getProcessMonitorWithProcessName(str)) == null) && (((iLaunchPool2 = miniGameILaunchPool) == null || (processMonitorWithProcessName = iLaunchPool2.getProcessMonitorWithProcessName(str)) == null) && ((iLaunchPool3 = scGameILaunchPool) == null || (processMonitorWithProcessName = iLaunchPool3.getProcessMonitorWithProcessName(str)) == null)))) {
            ILaunchPool iLaunchPool5 = unityGameILaunchPool;
            if (iLaunchPool5 == null) {
                return null;
            }
            return iLaunchPool5.getProcessMonitorWithProcessName(str);
        }
        return processMonitorWithProcessName;
    }

    @JvmStatic
    public static final LaunchInfo bindLaunchInfo(ProcessType processType, MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        ILaunchPool launchPool = getLaunchPool(schema.getTechType());
        if (launchPool != null) {
            return launchPool.bindLaunchInfo(processType, launchConfig, schema);
        }
        return null;
    }

    @JvmStatic
    public static final LaunchInfo bindLaunchInfoByActivity(Class<? extends Activity> activity, ProcessType processType, MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        ILaunchPool launchPool = getLaunchPool(schema.getTechType());
        if (launchPool != null) {
            return launchPool.bindLaunchInfoByActivity(activity, processType, launchConfig, schema);
        }
        return null;
    }
}
