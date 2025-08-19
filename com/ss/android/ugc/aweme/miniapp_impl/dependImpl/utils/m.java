package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginController;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback;
import com.ss.android.ugc.aweme.miniapp_api.services.ISoLoadService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class m {
    public static final m LIZ = new m();

    public static String LIZJ(String str) {
        String strRemoveSuffix;
        if (StringsKt__StringsJVMKt.startsWith$default(str, "lib", false, 2, null)) {
            strRemoveSuffix = StringsKt__StringsKt.removePrefix(str, (CharSequence) "lib");
        } else {
            strRemoveSuffix = str;
        }
        if (StringsKt__StringsJVMKt.endsWith$default(strRemoveSuffix, ".so", false, 2, null)) {
            strRemoveSuffix = StringsKt__StringsKt.removeSuffix(strRemoveSuffix, (CharSequence) ".so");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Normalized lib name, before: ");
        sb.append(str);
        sb.append(", after: ");
        sb.append(strRemoveSuffix);
        BdpLogger.d("PluginSoUtils", StringBuilderCache.release(sb));
        return strRemoveSuffix;
    }

    public final boolean LIZIZ(String lib) {
        Throwable thLoadByLibName;
        Intrinsics.checkNotNullParameter(lib, "lib");
        String strLIZJ = LIZJ(lib);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Load so ");
        sb.append(strLIZJ);
        sb.append(" in PluginSoUtil#loadSoInHost(Str)");
        BdpLogger.i("PluginSoUtils", StringBuilderCache.release(sb), this);
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ISoLoadService iSoLoadService = (ISoLoadService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISoLoadService.class));
        if (iSoLoadService == null) {
            thLoadByLibName = new RuntimeException("ISoLoadService is null");
            BdpLogger.e("PluginSoUtils", "ISoLoadService is null");
        } else {
            thLoadByLibName = iSoLoadService.loadByLibName(strLIZJ);
        }
        if (thLoadByLibName == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadSoInHost ");
            sb2.append(strLIZJ);
            sb2.append(" success");
            BdpLogger.i("PluginSoUtils", StringBuilderCache.release(sb2));
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loadSoInHost ");
        sb3.append(strLIZJ);
        sb3.append(" error:");
        BdpLogger.e("PluginSoUtils", StringBuilderCache.release(sb3), this);
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(final String packageName, boolean z, final PluginInstallCallback pluginInstallCallback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        boolean zCheckPluginInstalled = OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled(packageName);
        final boolean z2 = !z;
        MiniAppPluginSelector.LIZ.getClass();
        MiniAppPluginController miniAppPluginControllerLIZJ = MiniAppPluginSelector.LIZJ(packageName);
        if (miniAppPluginControllerLIZJ != null) {
            miniAppPluginControllerLIZJ.LIZLLL(z, new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.PluginSoUtils$upgradePlugin$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    PluginInstallCallback pluginInstallCallback2 = pluginInstallCallback;
                    if (pluginInstallCallback2 != null) {
                        pluginInstallCallback2.onSuccess(packageName, z2);
                    }
                    return Unit.INSTANCE;
                }
            }, new Function2<String, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.PluginSoUtils$upgradePlugin$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) throws JSONException {
                    int iIntValue = num.intValue();
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("pluginName", packageName);
                    if (iIntValue == -3) {
                        PluginInstallCallback pluginInstallCallback2 = pluginInstallCallback;
                        if (pluginInstallCallback2 != null) {
                            pluginInstallCallback2.onCancel(packageName, z2, iIntValue);
                        }
                        BdpAppMonitor.event(null, "mp_plugin_install_cancel", jSONObject, null, null);
                    } else {
                        PluginInstallCallback pluginInstallCallback3 = pluginInstallCallback;
                        if (pluginInstallCallback3 != null) {
                            pluginInstallCallback3.onFailed(packageName, z2, iIntValue);
                        }
                        BdpAppMonitor.event(null, "mp_plugin_install_failed", jSONObject, null, null);
                    }
                    return Unit.INSTANCE;
                }
            }, new Function3<String, Integer, Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.PluginSoUtils$upgradePlugin$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num, Throwable th) throws JSONException {
                    String plugin = str;
                    int iIntValue = num.intValue();
                    Throwable th2 = th;
                    Intrinsics.checkNotNullParameter(plugin, "plugin");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("pluginName", plugin);
                    BdpAppMonitor.event(null, "mp_plugin_install_failed", jSONObject, null, null);
                    PluginInstallCallback pluginInstallCallback2 = pluginInstallCallback;
                    if (pluginInstallCallback2 != null) {
                        pluginInstallCallback2.onFailedWithMessage(plugin, z2, iIntValue, th2);
                    }
                    return Unit.INSTANCE;
                }
            });
            return zCheckPluginInstalled;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Load plugin ");
        sb.append(packageName);
        sb.append(" by hive");
        BdpLogger.i("PluginSoUtils", StringBuilderCache.release(sb));
        PluginLoadTask plugin = Hive.INSTANCE.getPlugin(packageName);
        plugin.LIZLLL(new Executor() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.PluginSoUtils$upgradePlugin$4
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.nonCancel();
                builder.priority(BdpTask.Priority.V_HIGH);
                builder.onOWN();
                builder.trace("MiniAppPlugin#loadPlugin");
                builder.runnable(new ALambdaS882S0100000_51(runnable, 299));
                builder.start();
            }
        });
        PluginLoadTask pluginLoadTaskAddOnFail = plugin.addOnSuccess(new k(packageName, pluginInstallCallback, z2)).addOnFail(new l(packageName, pluginInstallCallback, z2));
        if (z2) {
            pluginLoadTaskAddOnFail.LJFF(null);
        }
        pluginLoadTaskAddOnFail.requireByUser("PluginSoUtils#upgradePlugin");
        return zCheckPluginInstalled;
    }
}
