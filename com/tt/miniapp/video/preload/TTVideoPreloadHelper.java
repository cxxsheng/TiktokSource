package com.tt.miniapp.video.preload;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.cacheModule.CacheSettings;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineLogListener;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.video.base.TTBaseVideoController;
import com.tt.miniapp.video.event.TTVideoEngineEventReporter;
import com.tt.miniapp.video.optimize.TTVideoOptimizeLogic;
import com.tt.miniapp.video.preload.PreloadVideoTask;
import com.tt.miniapp.video.strategy.VideoStrategyCenter;
import com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule;
import com.tt.miniapp.video.strategy.module.impl.VideoSrStrategyModule;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class TTVideoPreloadHelper {
    public static volatile boolean hasInitEnv;
    public static volatile boolean isSupportMdl;
    public static final CopyOnWriteArrayList<PreloadVideoTask> preloadVideoTasks = new CopyOnWriteArrayList<>();
    public static final AtomicInteger preloadVideoTaskCount = new AtomicInteger(0);
    public static volatile long initTime = 0;

    public interface PreloadVideoTaskListener {
        void onError(int i, Exception exc);

        void onSuccess(int i);
    }

    public static boolean hasInitEnv() {
        return hasInitEnv;
    }

    public static boolean isSupportMdl() {
        return isSupportMdl;
    }

    public static void clearPreloadVideoTask() {
        preloadVideoTasks.clear();
    }

    public static long elapsedTime() {
        synchronized (TTVideoPreloadHelper.class) {
            if (initTime == 0) {
                return -1L;
            }
            return SystemClock.elapsedRealtime() - initTime;
        }
    }

    /* renamed from: com.tt.miniapp.video.preload.TTVideoPreloadHelper$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        public static final /* synthetic */ int[] $SwitchMap$com$tt$miniapp$video$preload$PreloadVideoTask$State;

        static {
            int[] iArr = new int[PreloadVideoTask.State.values().length];
            $SwitchMap$com$tt$miniapp$video$preload$PreloadVideoTask$State = iArr;
            try {
                iArr[PreloadVideoTask.State.SUCCEED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.pre1.TTVideoPreloadHelper$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$video$preload$PreloadVideoTask$State[PreloadVideoTask.State.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.vi.pre1.TTVideoPreloadHelper$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static boolean removePreloadVideoTask(int i) {
        Iterator<PreloadVideoTask> it = preloadVideoTasks.iterator();
        while (it.hasNext()) {
            PreloadVideoTask next = it.next();
            if (next.getTaskId() == i) {
                preloadVideoTasks.remove(next);
                return true;
            }
        }
        return true;
    }

    public static boolean cancelPreloadVideoTask(int i) {
        Iterator<PreloadVideoTask> it = preloadVideoTasks.iterator();
        while (it.hasNext()) {
            PreloadVideoTask next = it.next();
            if (next.getTaskId() == i) {
                next.cancel();
                preloadVideoTasks.remove(next);
                return true;
            }
        }
        return true;
    }

    public static PreloadVideoTask findDefinitionPreloadVideoTask(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        for (int size = preloadVideoTasks.size() - 1; size >= 0; size--) {
            PreloadVideoTask preloadVideoTask = preloadVideoTasks.get(size);
            if (!preloadVideoTask.isInvalid() && preloadVideoTask.getFrom() == 3 && preloadVideoTask.getSelectedResolution() != null && !preloadVideoTask.hasReusedSelectionResult() && preloadVideoTask.getDefinition() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(preloadVideoTask.getDefinition()))) {
                return preloadVideoTask;
            }
        }
        return null;
    }

    public static boolean ensureEnvironment(BdpAppContext bdpAppContext) {
        boolean zOptBoolean;
        if (!hasInitEnv) {
            synchronized (TTVideoPreloadHelper.class) {
                if (!hasInitEnv) {
                    try {
                        TTVideoEngineEventReporter.INSTANCE.init(bdpAppContext);
                        File tempDir = PathUtil.getTempDir(bdpAppContext.getApplicationContext());
                        TTVideoEngineLog.turnOn(2, 1);
                        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_cache_clean_config_ab");
                        if (settingJson == null) {
                            settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_cache_clean_config");
                        }
                        int iOptInt = LivePhotoEditExperiments.DEFAULT;
                        if (settingJson == null) {
                            zOptBoolean = false;
                        } else {
                            iOptInt = settingJson.optInt("video_cache_max_size", LivePhotoEditExperiments.DEFAULT);
                            int iOptInt2 = settingJson.optInt("video_cache_expire_day_count", 0);
                            zOptBoolean = settingJson.optBoolean("video_use_default_cache_dir");
                            if (iOptInt2 > 0) {
                                TTVideoEngine.setIntValue(55, iOptInt2 * 24 * 3600);
                            }
                        }
                        TTVideoEngine.setIntValue(1, iOptInt * 1024 * 1024);
                        if (!zOptBoolean) {
                            TTVideoEngine.setStringValue(0, tempDir.getAbsolutePath());
                        }
                        JSONObject settingJson2 = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("miniapp_video_mdl_params");
                        if (settingJson2 != null && !ProcessUtil.isMainProcess(bdpAppContext.getApplicationContext())) {
                            if (settingJson2.optBoolean("enable_native", false)) {
                                BdpLogger.i("video_TTVideoPreloadHelper", "enable mdl native");
                                TTVideoEngine.setIntValue(1005, 1);
                            }
                            if (settingJson2.optBoolean("enable_file_ring_buffer", false)) {
                                BdpLogger.i("video_TTVideoPreloadHelper", "enable mdl native file ring buffer");
                                TTVideoEngine.setIntValue(1009, 1);
                            }
                            int iOptInt3 = settingJson2.optInt("ring_buffer_size", 0);
                            if (iOptInt3 > 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("set mdl native file ring buffer to ");
                                sb.append(iOptInt3);
                                BdpLogger.i("video_TTVideoPreloadHelper", StringBuilderCache.release(sb));
                                TTVideoEngine.setIntValue(1006, iOptInt3);
                            }
                            if (settingJson2.optBoolean("enable_file_extend_buffer", false)) {
                                BdpLogger.i("video_TTVideoPreloadHelper", "enable mdl native file extend buffer");
                                TTVideoEngine.setIntValue(1010, 1);
                            }
                            int iOptInt4 = settingJson2.optInt("extend_buffer_size", 0);
                            if (iOptInt4 > 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("set mdl native file extend buffer to ");
                                sb2.append(iOptInt4);
                                BdpLogger.i("video_TTVideoPreloadHelper", StringBuilderCache.release(sb2));
                                TTVideoEngine.setIntValue(1146, iOptInt4);
                            }
                        }
                        VideoStrategyCenter videoStrategyCenter = VideoStrategyCenter.INSTANCE;
                        if (((VideoSelectionStrategyModule) videoStrategyCenter.getModule(VideoSelectionStrategyModule.class)).getEnabled() && !ProcessUtil.isMainProcess(bdpAppContext.getApplicationContext())) {
                            TTVideoEngine.setIntValue(1150, 1);
                            TTVideoEngine.setAlgorithmJson(31008, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject("{\n    \"module_config\": {\n        \"enable_preload\": false,\n        \"enable_bandwidth\": true,\n        \"timer_interval\": 500,\n        \"timer_interval_background\": 2000\n    }\n}")));
                        }
                        TTVideoEngineLog.setListener(new TTVideoEngineLogListener() { // from class: com.tt.miniapp.video.preload.TTVideoPreloadHelper.1
                            @Override // com.ss.ttvideoengine.utils.TTVideoEngineLogListener
                            public void consoleLog(String str) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("consoleLog:");
                                sb3.append(str);
                                BdpLogger.i("video_TTVideoPreloadHelper", StringBuilderCache.release(sb3));
                            }
                        });
                        if (TTBaseVideoController.enableMdlHls(bdpAppContext.getAppInfo().getAppId())) {
                            BdpLogger.i("enableMdlHls", new Object[0]);
                            TTVideoEngine.setIntValue(9008, 1);
                            TTVideoEngine.setIntValue(9016, 1);
                            CacheSettings.getInstance().setStringOption(CacheSettings.OptionKey.ENABLE_OPTIMIZE_NOT_PROXY_IF_TS_URL_ENCODED, ProfileManager.VERSION);
                            CacheSettings.getInstance().setGenerateFileKeyCallback(new CacheSettings.IGenerateFileKeyCallback() { // from class: com.tt.miniapp.video.preload.TTVideoPreloadHelper.2
                                @Override // com.bytedance.vcloud.cacheModule.CacheSettings.IGenerateFileKeyCallback
                                public String generateFileKey(String str, String str2, Map<String, String> map) {
                                    return TTVideoEngine.computeMD5(str);
                                }
                            });
                        }
                        TTVideoOptimizeLogic tTVideoOptimizeLogic = TTVideoOptimizeLogic.INSTANCE;
                        tTVideoOptimizeLogic.openPreConnect();
                        tTVideoOptimizeLogic.openSocketReuse();
                        if (((VideoSrStrategyModule) videoStrategyCenter.getModule(VideoSrStrategyModule.class)).getEnabled() && !ProcessUtil.isMainProcess(bdpAppContext.getApplicationContext())) {
                            TTVideoEngine.setIntValue(719, 1);
                        }
                        TTVideoEngine.startDataLoader(bdpAppContext.getApplicationContext());
                        BdpLogger.i("video_TTVideoPreloadHelper", "startDataLoader by miniapp");
                        isSupportMdl = true;
                        reportVideoEnvInitialized(bdpAppContext, true, "");
                        return true;
                    } catch (Throwable th) {
                        try {
                            CatcherTrace.reportThrowable(th, "c.tt.m.vi.pre1.ttv19", "ensenv1", "java/lang/Throwable", ProfileManager.VERSION);
                            BdpLogger.e("video_TTVideoPreloadHelper", th);
                            isSupportMdl = false;
                            reportVideoEnvInitialized(bdpAppContext, false, th.getMessage());
                            return false;
                        } finally {
                            hasInitEnv = true;
                            initTime = SystemClock.elapsedRealtime();
                        }
                    }
                }
                return isSupportMdl;
            }
        }
        return isSupportMdl;
    }

    public static void reportVideoEnvInitialized(BdpAppContext bdpAppContext, boolean z, String str) {
        int i;
        int i2 = !ProcessUtil.isMainProcess(bdpAppContext.getApplicationContext()) ? 1 : 0;
        Event.Builder builder = Event.builder("mp_video_env_init", bdpAppContext, null, null);
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        builder.kv("error_code", Integer.valueOf(i));
        builder.kv("error_msg", str);
        builder.kv("process_mode", Integer.valueOf(i2));
        builder.flush();
    }

    public static PreloadVideoTask createPreloadVideoTask(BdpAppContext bdpAppContext, long j, String str, JSONObject jSONObject, String str2, String str3, String str4, String str5, String str6, String str7, final PreloadVideoTaskListener preloadVideoTaskListener) {
        long j2;
        if (!hasInitEnv) {
            BdpLogger.i("video_TTVideoPreloadHelper", "not init env yet, delay 300ms to wait for env ready");
            j2 = 300;
        } else {
            j2 = 0;
        }
        ensureEnvironment(bdpAppContext);
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (TextUtils.isEmpty(appId)) {
            return null;
        }
        final PreloadVideoTask preloadVideoTask = new PreloadVideoTask(appId, preloadVideoTaskCount.getAndAdd(1), j, str, jSONObject, str2, str3, str4, str5, str6, str7, new WeakReference(bdpAppContext));
        preloadVideoTasks.add(preloadVideoTask);
        preloadVideoTask.setStateListener(new Function2<PreloadVideoTask.State, Exception, Unit>() { // from class: com.tt.miniapp.video.preload.TTVideoPreloadHelper.3
            @Override // kotlin.jvm.functions.Function2
            public Unit invoke(final PreloadVideoTask.State state, final Exception exc) {
                BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.video.preload.TTVideoPreloadHelper.3.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass3 anonymousClass3;
                        PreloadVideoTaskListener preloadVideoTaskListener2;
                        int i = AnonymousClass5.$SwitchMap$com$tt$miniapp$video$preload$PreloadVideoTask$State[state.ordinal()];
                        if (i != 1) {
                            if (i == 2 && (preloadVideoTaskListener2 = preloadVideoTaskListener) != null) {
                                preloadVideoTaskListener2.onError(preloadVideoTask.getTaskId(), exc);
                                return;
                            }
                            return;
                        }
                        AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                        PreloadVideoTaskListener preloadVideoTaskListener3 = preloadVideoTaskListener;
                        if (preloadVideoTaskListener3 == null) {
                            return;
                        }
                        preloadVideoTaskListener3.onSuccess(preloadVideoTask.getTaskId());
                    }
                });
                return null;
            }
        });
        BdpPool.postLogic(j2, new Runnable() { // from class: com.tt.miniapp.video.preload.TTVideoPreloadHelper.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                preloadVideoTask.start();
            }
        });
        return preloadVideoTask;
    }
}
