package com.ss.android.ugc.aweme.miniapp.entrance;

import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.StartUpPendingLog;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.IMiniAppApiFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.MiniAppApiFlavorServiceForDouyin;
import com.ss.android.ugc.aweme.miniapp_impl.entrance.MiniAppPluginIpcServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class MiniAppPluginController {
    public /* synthetic */ MiniAppPluginController(int i) {
        this();
    }

    public abstract String LIZIZ();

    public abstract String LIZJ();

    public MiniAppPluginController() {
    }

    @Deprecated(message = "蜂巢计划改造后，不再推荐外部过去插件版本用于业务判断")
    public final int getPluginVersion() {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false).getInstalledVersion(LIZJ());
    }

    @Deprecated(message = "蜂巢计划改造后，不再推荐外部过去插件版本用于业务判断")
    public final int getPluginVersionInCurrentProcess() {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false).getInstalledVersionInCurrentProcess(LIZJ());
    }

    public final boolean isReady() {
        Hive hive = Hive.INSTANCE;
        String strLIZJ = LIZJ();
        hive.getClass();
        return Hive.LIZJ(strLIZJ);
    }

    @Deprecated(message = "蜂巢计划改造后，不再区分插件 install 和 load，参考 https://bytedance.larkoffice.com/docx/KLqYdId7boBKm3xgbGScelmWnVe", replaceWith = @ReplaceWith(expression = "Hive.isPluginReady()", imports = {}))
    public final String getNativeLibraryPath() {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        int installedVersionInCurrentProcess = iPluginServiceCreateIPluginServicebyMonsterPlugin.getInstalledVersionInCurrentProcess(LIZJ());
        if (installedVersionInCurrentProcess == -1) {
            installedVersionInCurrentProcess = iPluginServiceCreateIPluginServicebyMonsterPlugin.getInstalledVersion(LIZJ());
        }
        return iPluginServiceCreateIPluginServicebyMonsterPlugin.getNativeLibraryDir(LIZJ(), installedVersionInCurrentProcess);
    }

    public final boolean LIZ(boolean z) {
        IMiniAppApiFlavorService iMiniAppApiFlavorServiceLIZIZ;
        if (!z && !OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled(LIZJ())) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppApiFlavorService.class, false);
            if (serviceFromMap != null) {
                iMiniAppApiFlavorServiceLIZIZ = (IMiniAppApiFlavorService) serviceFromMap;
            } else {
                iMiniAppApiFlavorServiceLIZIZ = MiniAppApiFlavorServiceForDouyin.LIZIZ();
            }
            if (!iMiniAppApiFlavorServiceLIZIZ.LIZ()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginController$installOnMainProcess$1] */
    public final void LIZLLL(final boolean z, final Function1<? super String, Unit> function1, final Function2<? super String, ? super Integer, Unit> function2, final Function3<? super String, ? super Integer, ? super Throwable, Unit> function3) {
        MiniAppPluginIpcService miniAppPluginIpcServiceLIZIZ;
        boolean zIsMainProcess = ProcessUtil.isMainProcess(AppContextManager.INSTANCE.getApplicationContext());
        boolean zCheckPluginInstalled = OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled(LIZJ());
        boolean zCheckInitialized = OldPluginService.createIPluginServicebyMonsterPlugin(false).checkInitialized(false);
        MiniappPluginIpcInstall.LIZ.getClass();
        if (((Boolean) MiniappPluginIpcInstall.LIZIZ.getValue()).booleanValue() && !zCheckPluginInstalled && !zIsMainProcess) {
            StartUpPendingLog startUpPendingLog = StartUpPendingLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Plugin ");
            sb.append(LIZIZ());
            sb.append(" not installed, try install on main process,  ");
            sb.append(zCheckInitialized);
            startUpPendingLog.LIZ(StringBuilderCache.release(sb));
            BdpLogger.i(LIZIZ(), "Plugin not installed, try install on main process");
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(MiniAppPluginIpcService.class, false);
            if (serviceFromMap != null) {
                miniAppPluginIpcServiceLIZIZ = (MiniAppPluginIpcService) serviceFromMap;
            } else {
                miniAppPluginIpcServiceLIZIZ = MiniAppPluginIpcServiceImpl.LIZIZ();
            }
            miniAppPluginIpcServiceLIZIZ.LIZ(LIZJ(), new IpcBaseCallback<Boolean>() { // from class: com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginController$installOnMainProcess$1
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i, String str, Boolean bool) {
                    if (i == 100 && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        BdpLogger.i(this.LIZ.LIZIZ(), "Plugin install succeeded in main process, start load on child");
                        this.LIZ.LIZLLL(z, function1, function2, null);
                        return;
                    }
                    String strLIZIZ = this.LIZ.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Plugin install failed in main process: ");
                    sb2.append(i);
                    sb2.append(", ");
                    sb2.append(str);
                    BdpLogger.w(strLIZIZ, StringBuilderCache.release(sb2));
                    Function2<String, Integer, Unit> function22 = function2;
                    if (function22 == null) {
                        return;
                    }
                    function22.invoke("install_on_main", Integer.valueOf(BuildConfig.VERSION_CODE));
                }
            });
            return;
        }
        StartUpPendingLog startUpPendingLog2 = StartUpPendingLog.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Load ");
        sb2.append(LIZIZ());
        sb2.append(" plugin using requireByUser，isMainProcess: ");
        sb2.append(zIsMainProcess);
        sb2.append(", isInstalled: ");
        sb2.append(zCheckPluginInstalled);
        sb2.append(", isMiraInited: ");
        sb2.append(zCheckInitialized);
        startUpPendingLog2.LIZ(StringBuilderCache.release(sb2));
        PluginLoadTask plugin = Hive.INSTANCE.getPlugin(LIZJ());
        plugin.LIZIZ(true);
        plugin.LIZLLL(new Executor() { // from class: com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginController$loadPlugin$1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.nonCancel();
                builder.priority(BdpTask.Priority.V_HIGH);
                builder.onOWN();
                builder.trace("MiniAppPluginController#loadPlugin");
                builder.runnable(new ALambdaS882S0100000_51(runnable, 296));
                builder.start();
            }
        });
        PluginLoadTask pluginLoadTaskAddOnFail = plugin.addOnSuccess(new PluginLoadSuccessCallback() { // from class: com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginController$loadPlugin$2
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
            public final void onSuccess(String str) {
                StartUpPendingLog startUpPendingLog3 = StartUpPendingLog.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Plugin ");
                sb3.append(this.LIZ.LIZIZ());
                sb3.append(" load success: ");
                sb3.append(str);
                startUpPendingLog3.LIZ(StringBuilderCache.release(sb3));
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    Intrinsics.checkNotNull(str);
                    function12.invoke(str);
                }
            }
        }).addOnFail(new PluginLoadFailCallback() { // from class: com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginController$loadPlugin$3
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) {
                String strLIZIZ = this.LIZ.LIZIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onFail: Plugin load failed: ");
                sb3.append(i);
                sb3.append(", ");
                sb3.append(str);
                BdpLogger.e(strLIZIZ, StringBuilderCache.release(sb3));
                StartUpPendingLog startUpPendingLog3 = StartUpPendingLog.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Plugin ");
                sb4.append(this.LIZ.LIZIZ());
                sb4.append(" failed: ");
                sb4.append(i);
                sb4.append(", ");
                sb4.append(str);
                startUpPendingLog3.LIZ(StringBuilderCache.release(sb4));
                Function2<String, Integer, Unit> function22 = function2;
                if (function22 != null) {
                    if (str == null) {
                        str = "";
                    }
                    function22.invoke(str, Integer.valueOf(i));
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onInternalFail(String str, Integer num, Throwable th) {
                String message;
                String strLIZIZ = this.LIZ.LIZIZ();
                Object[] objArr = new Object[1];
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onInternalFail: Plugin load failed: errorCode: ");
                sb3.append(num);
                sb3.append(", msg: ");
                String message2 = null;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb3.append(message);
                int iIntValue = 0;
                objArr[0] = StringBuilderCache.release(sb3);
                BdpLogger.e(strLIZIZ, objArr);
                StartUpPendingLog startUpPendingLog3 = StartUpPendingLog.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Plugin ");
                sb4.append(this.LIZ.LIZIZ());
                sb4.append(" failed: errorCode: ");
                sb4.append(num);
                sb4.append(", msg: ");
                if (th != null) {
                    message2 = th.getMessage();
                }
                sb4.append(message2);
                startUpPendingLog3.LIZ(StringBuilderCache.release(sb4));
                Function3<String, Integer, Throwable, Unit> function32 = function3;
                if (function32 != null) {
                    if (str == null) {
                        str = "";
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    function32.invoke(str, Integer.valueOf(iIntValue), th);
                }
            }
        });
        if (!z) {
            pluginLoadTaskAddOnFail.LJFF(null);
        }
        pluginLoadTaskAddOnFail.requireByUser("MiniAppPluginController#loadPlugin");
    }
}
