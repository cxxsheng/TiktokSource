package com.tt.miniapp.preload;

import android.os.SystemClock;
import androidx.appcompat.widget.FitWindowsLinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerStub;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.util.ClassLoaderUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.BaseActivityProxy;
import com.tt.miniapp.container.BaseContainerActivity;
import com.tt.miniapp.database.base.BaseDao;
import com.tt.miniapp.database.usagerecord.UsageRecordDao;
import com.tt.miniapp.manager.DbManager;
import com.tt.miniapp.page.MiniAppViewHelper;
import com.tt.miniapp.util.NetUtil;
import com.tt.miniapphost.process.callback.IpcCallbackManagerProxy;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ClassPreloader {
    public static final List<Class<?>> S_CLASS_LIST = Arrays.asList(IpcCallbackManagerProxy.class, UsageRecordDao.class, NetUtil.class, DbManager.class, BaseDao.class, FitWindowsLinearLayout.class, BaseContainerActivity.class, MiniAppStatusListenerStub.class, BaseActivityProxy.class, MiniAppViewHelper.class);
    public static final List<String> S_CLASS_PATH_LIST = Arrays.asList("kotlin.sequences.SequencesKt", "kotlin.text.StringsKt", "kotlin.sequences.SequencesKt___SequencesKt", "kotlin.sequences.SequencesKt___SequencesJvmKt", "com.bytedance.lynx.webview.glue.IWebViewExtension", "com.bytedance.bdp.app.minigame.business.social.share.record.GameRecordManager", "android.net.http.HttpResponseCache", "okio.AsyncTimeout", "com.bytedance.mira.compat.p.HackHelper", "com.bytedance.mira.compat.p.HackHelper", "androidx.fragment.app.FragmentManagerImpl", "androidx.appcompat.app.AppCompatDelegateImpl", "androidx.appcompat.app.AppCompatViewInflater", "androidx.lifecycle.LiveData", "com.ss.android.ugc.awemepushlib.interaction.PushService", "com.ss.android.ugc.aweme.framework.services.DowngradeImplManager$Partition4", "com.bytedance.bdp.service.plug.image.fresco.BdpImageServiceImpl", "com.bytedance.bdp.service.plug.image.fresco.ImageLoadHelper", "com.bytedance.bdp.service.plug.image.fresco.FrescoLoader", "kotlin.collections.ArraysKt___ArraysKt", "androidx.fragment.app.FragmentActivity", "androidx.fragment.app.FragmentController", "androidx.core.view.ViewCompat");

    public static void preloadAppBaseModuleClass(BdpAppContext bdpAppContext) {
        Iterator<AppBaseModule> it = bdpAppContext.m371getRegisteredAppBaseModules().iterator();
        while (it.hasNext()) {
            it.next().preloadClass();
        }
    }

    public static void preloadClassByName(String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, true, ClassLoaderUtil.getApplicationClassLoader());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.pre1.ClassPreloader", "preloadClassByName", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("ClassPreloader", "#preloadClassByName (catch error)", th);
        }
    }

    public static void preload(BdpAppContext bdpAppContext) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        bdpAppContext.getApplicationContext();
        Iterator<String> it = S_CLASS_PATH_LIST.iterator();
        while (it.hasNext()) {
            preloadClassByName(it.next());
        }
        Iterator<Class<?>> it2 = S_CLASS_LIST.iterator();
        while (it2.hasNext()) {
            preloadClassByName(it2.next().getName());
        }
        final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        ((MpTimeLineReporterService) bdpAppContext.getService(MpTimeLineReporterService.class)).addPoint("preload_class", new Callable<JSONObject>() { // from class: com.tt.miniapp.preload.ClassPreloader.1
            @Override // java.util.concurrent.Callable
            public JSONObject call() {
                return new JSONObject().put("duration", jElapsedRealtime2);
            }
        });
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preload dur=");
            sb.append(jElapsedRealtime2);
            BdpLogger.d("ClassPreloader", StringBuilderCache.release(sb));
        }
    }
}
