package com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp;

import android.app.Application;
import com.byted.mgl.merge.local.pluginloader.ISoLoader;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sonic.base.utils.Library;
import com.bytedance.sonic.base.utils.Loader;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.he.Library;
import com.lynx.canvas.Krypton;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp_api.services.ISoLoadService;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import kotlin.jvm.internal.ALambdaS65S2100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class MiniAppSoLoader {
    public static final MiniAppSoLoader INSTANCE = new MiniAppSoLoader();
    public static BdpMiniAppService.LoadSoError LIZ;

    public static boolean LIZ() {
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.MINI_APP;
        miniAppPluginSelector.getClass();
        return MiniAppPluginSelector.LIZ(bizType).isReady();
    }

    public static void LIZIZ(String str) throws JSONException {
        String message;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        Throwable thLoadByLibName = ((ISoLoadService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ISoLoadService.class))).loadByLibName(str);
        if (thLoadByLibName == null) {
            LIZJ(1006, str, null);
            return;
        }
        LIZ = new BdpMiniAppService.LoadSoError(thLoadByLibName, false);
        if ((thLoadByLibName instanceof UnsatisfiedLinkError) && (message = thLoadByLibName.getMessage()) != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "dlopen failed", false, 2, (Object) null)) {
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS65S2100000_11(thLoadByLibName, str, TrackLoadSettingsAtom.TYPE, 4));
        }
        LIZJ(1005, str, thLoadByLibName);
    }

    public final void initSoLoader(final Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        BdpLogger.i("MiniAppSoLoader", "Start register so loaders");
        Library.setLoader(new Loader() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppSoLoader$registerSonicLoader$1
            @Override // com.bytedance.sonic.base.utils.Loader
            public final void load(String[] strArr) throws JSONException {
                Intrinsics.checkNotNull(strArr);
                Application application2 = application;
                for (String str : strArr) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Load so ");
                    sb.append(str);
                    sb.append(" for Sonic in ");
                    sb.append(ProcessUtils.getCurProcessName(application2));
                    sb.append(", is plugin loaded: ");
                    MiniAppSoLoader.INSTANCE.getClass();
                    sb.append(MiniAppSoLoader.LIZ());
                    BdpLogger.i("MiniAppSoLoader", StringBuilderCache.release(sb));
                    Intrinsics.checkNotNull(str);
                    MiniAppSoLoader.LIZIZ(str);
                }
            }
        });
        if (ProcessUtils.isMiniGameProcess()) {
            Krypton.inst().init(new Krypton.IKryptonNativeLibraryLoader() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppSoLoader$registerKryptonLoader$1
                @Override // com.lynx.canvas.Krypton.IKryptonNativeLibraryLoader
                public final void loadLibrary(String str) throws JSONException {
                    if (str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Load so ");
                        sb.append(str);
                        sb.append(" for LynxKrypton in ");
                        sb.append(ProcessUtils.getCurProcessName(application));
                        sb.append(", is plugin loaded: ");
                        MiniAppSoLoader.INSTANCE.getClass();
                        sb.append(MiniAppSoLoader.LIZ());
                        BdpLogger.i("MiniAppSoLoader", StringBuilderCache.release(sb));
                        MiniAppSoLoader.LIZIZ(str);
                    }
                }
            }, application);
        }
        com.he.Library.setLoader(new Library.Loader() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppSoLoader$registerUnicornLoader$1
            @Override // com.he.Library.Loader
            public final void load(String libname) throws JSONException {
                Intrinsics.checkNotNullParameter(libname, "libname");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Load so ");
                sb.append(libname);
                sb.append(" for Unicorn in ");
                sb.append(ProcessUtils.getCurProcessName(application));
                sb.append(", is plugin loaded: ");
                MiniAppSoLoader.INSTANCE.getClass();
                sb.append(MiniAppSoLoader.LIZ());
                BdpLogger.i("MiniAppSoLoader", StringBuilderCache.release(sb));
                MiniAppSoLoader.LIZIZ(libname);
            }
        });
        com.byted.mgl.merge.local.pluginloader.Library.INSTANCE.setLoader(new ISoLoader() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppSoLoader$registerMinigamePluginLoader$1
            @Override // com.byted.mgl.merge.local.pluginloader.ISoLoader
            public final void loadByName(String libName) throws JSONException {
                Intrinsics.checkNotNullParameter(libName, "libName");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Load so ");
                sb.append(libName);
                sb.append(" for PluginLoader in ");
                sb.append(ProcessUtils.getCurProcessName(application));
                sb.append(", is plugin loaded: ");
                MiniAppSoLoader.INSTANCE.getClass();
                sb.append(MiniAppSoLoader.LIZ());
                BdpLogger.i("MiniAppSoLoader", StringBuilderCache.release(sb));
                MiniAppSoLoader.LIZIZ(libName);
            }

            @Override // com.byted.mgl.merge.local.pluginloader.ISoLoader
            public final void loadByPath(String fullPath) throws JSONException {
                String message;
                Intrinsics.checkNotNullParameter(fullPath, "fullPath");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Load so ");
                sb.append(fullPath);
                sb.append(" for PluginLoader in ");
                sb.append(ProcessUtils.getCurProcessName(application));
                sb.append(", is plugin loaded: ");
                MiniAppSoLoader.INSTANCE.getClass();
                sb.append(MiniAppSoLoader.LIZ());
                BdpLogger.i("MiniAppSoLoader", StringBuilderCache.release(sb));
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                Throwable thLoadByPath = ((ISoLoadService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ISoLoadService.class))).loadByPath(fullPath);
                if (thLoadByPath == null) {
                    MiniAppSoLoader.LIZJ(1006, fullPath, null);
                    return;
                }
                MiniAppSoLoader.LIZ = new BdpMiniAppService.LoadSoError(thLoadByPath, false);
                if ((thLoadByPath instanceof UnsatisfiedLinkError) && (message = thLoadByPath.getMessage()) != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "dlopen failed", false, 2, (Object) null)) {
                    BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS65S2100000_11(thLoadByPath, fullPath, TrackLoadSettingsAtom.TYPE, 4));
                }
                MiniAppSoLoader.LIZJ(1005, fullPath, thLoadByPath);
            }
        });
        BdpLogger.i("MiniAppSoLoader", "So loaders registered");
    }

    public static void LIZJ(int i, String str, Throwable th) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lib_name", str);
            if (th != null) {
                jSONObject.put("throwable", th.getMessage());
            }
            AppBrandMonitor.statusRate(null, null, null, "mp_so_load_result", i, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.m.min131", "mosolores", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
