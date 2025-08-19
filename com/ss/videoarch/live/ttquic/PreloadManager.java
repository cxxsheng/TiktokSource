package com.ss.videoarch.live.ttquic;

import O.O;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class PreloadManager {
    public static boolean mInitialized;
    public Context mContext;
    public PreloadTask mCurrentTask;
    public int mEnableCancelAll;
    public Handler mEventHandler;
    public HandlerThread mEventThread;
    public final Object mListenerLock;
    public final HashMap<Integer, PreloadListener> mListeners;
    public int mMpdPreloadMinSec;
    public long mNativePtr;
    public int mOptCancelTask;
    public int mPlayCacheMaxAgeSec;
    public final Stack<Integer> mPlayerIds;
    public int mPreloadCacheMaxAgeSec;
    public final ThreadPoolExecutor mPreloadExecutor;
    public final Set<String> mPreloadList;
    public String mQuicScfgPath;
    public int mRequestOpenTimeout;
    public int mRequestReadTimeout;
    public final Object mTaskLock;
    public final LruCache<String, PreloadTask> mTasks;

    public static class Holder {
        public static final PreloadManager LIZ = new PreloadManager();
    }

    private native int native_cancel(long j, String str);

    private native int native_destroy(long j);

    private native long native_init(TTEngineParam tTEngineParam, Handler handler);

    public native int native_preload(long j, TTRequestParam tTRequestParam);

    public static PreloadManager getInstance() {
        return Holder.LIZ;
    }

    /* loaded from: classes43.dex */
    public static class PreloadThreadFactory implements ThreadFactory {
        public PreloadThreadFactory() {
        }

        public /* synthetic */ PreloadThreadFactory(int i) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new TransmitThread(runnable, "PreloadExecutor");
        }
    }

    public static class TaskComparator implements Comparator<PreloadTask> {
        public TaskComparator() {
        }

        public /* synthetic */ TaskComparator(int i) {
            this();
        }

        @Override // java.util.Comparator
        public final int compare(PreloadTask preloadTask, PreloadTask preloadTask2) {
            long j;
            long j2;
            PreloadTask preloadTask3 = preloadTask;
            PreloadTask preloadTask4 = preloadTask2;
            int i = preloadTask3.g;
            int i2 = preloadTask4.g;
            if (i == i2) {
                j = preloadTask3.e;
                j2 = preloadTask4.e;
            } else {
                if (i == 1) {
                    return -1;
                }
                if (i2 == 1) {
                    return 1;
                }
                j = preloadTask3.e;
                j2 = preloadTask4.e;
            }
            return (int) (j - j2);
        }
    }

    private void destroyEvent() {
        Handler handler = this.mEventHandler;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
            this.mEventHandler = null;
        }
        HandlerThread handlerThread = this.mEventThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.mEventThread = null;
        }
    }

    public void destroy() {
        long j = this.mNativePtr;
        if (j != 0) {
            native_destroy(j);
            this.mNativePtr = 0L;
        }
        destroyEvent();
        synchronized (this.mListenerLock) {
            this.mListeners.clear();
        }
        mInitialized = false;
    }

    public int getCurrentTaskState() {
        int i;
        synchronized (this.mTaskLock) {
            PreloadTask preloadTask = this.mCurrentTask;
            if (preloadTask != null) {
                i = preloadTask.c.get();
            } else {
                i = 0;
            }
        }
        return i;
    }

    private int initEvent() {
        try {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("tt_preload_event");
            this.mEventThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(this.mEventThread.getLooper(), new Handler.Callback() { // from class: com.ss.videoarch.live.ttquic.PreloadManager.1
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LIZ(message);
                        StackCarrier.restore();
                        return true;
                    } catch (Throwable th) {
                        StackCarrier.restore();
                        throw th;
                    }
                }

                public final void LIZ(Message message) {
                    TTEvent tTEvent = (TTEvent) message.obj;
                    PreloadManager.this.updateTaskState(tTEvent);
                    if (!TextUtils.isEmpty(tTEvent.url)) {
                        PreloadManager preloadManager = PreloadManager.this;
                        PreloadTask preloadTask = preloadManager.mTasks.get(preloadManager.cacheKey(tTEvent.url));
                        if (preloadTask != null) {
                            tTEvent.bundle = preloadTask.i;
                            tTEvent.mode = preloadTask.g;
                            synchronized (PreloadManager.this.mListenerLock) {
                                PreloadListener preloadListener = PreloadManager.this.mListeners.get(Integer.valueOf(preloadTask.b));
                                if (preloadListener != null) {
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("preload_event", tTEvent.what);
                                    bundle.putString("preload_url", tTEvent.url);
                                    bundle.putString("preload_error", tTEvent.error);
                                    bundle.putInt("preload_code", tTEvent.code);
                                    bundle.putInt("preload_sub_code", tTEvent.subCode);
                                    bundle.putInt("preload_num", tTEvent.preloadNum);
                                    bundle.putInt("video_cached_num", tTEvent.videoCachedNum);
                                    bundle.putInt("audio_cached_num", tTEvent.audioCachedNum);
                                    bundle.putInt("video_init_section_cached", tTEvent.videoInitSectionCached);
                                    bundle.putInt("audio_init_section_cached", tTEvent.audioInitSectionCached);
                                    bundle.putLong("cache_read_bytes", tTEvent.cacheReadBytes);
                                    bundle.putLong("cache_write_bytes", tTEvent.cacheWriteBytes);
                                    bundle.putInt("cache_mode", tTEvent.cacheMode);
                                    bundle.putInt("cache_frame_count", tTEvent.cacheFrameCount);
                                    bundle.putLong("cache_duration", tTEvent.cacheDuration);
                                    bundle.putInt("cache_size", tTEvent.cacheSize);
                                    bundle.putLong("cancel_cost_time", tTEvent.cancelCostTime);
                                    bundle.putInt("opt_cancel_task", tTEvent.optCancelTask);
                                    bundle.putInt("mode", tTEvent.mode);
                                    bundle.putBundle("ext_info", tTEvent.bundle);
                                    preloadListener.onPreloadEvent(tTEvent.what, bundle);
                                }
                            }
                        }
                    }
                }
            });
            QmiHandler.setName2(transmitHandler, "PreloadManager_initEvent_mEventHandler");
            this.mEventHandler = transmitHandler;
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.l.ttquic.PreloadManager", "ine", "java/lang/Exception", ProfileManager.VERSION);
            return -4003;
        }
    }

    public int cancelAll() {
        if (this.mEnableCancelAll == 1 && this.mNativePtr != 0) {
            String str = "";
            synchronized (this.mTaskLock) {
                PreloadTask preloadTask = this.mCurrentTask;
                if (preloadTask != null) {
                    preloadTask.c.set(3);
                    str = this.mCurrentTask.a;
                }
            }
            if (!TextUtils.isEmpty(str)) {
                native_cancel(this.mNativePtr, str);
                return 0;
            }
            return 0;
        }
        return -1;
    }

    public int getActivePlayer() {
        try {
            if (this.mPlayerIds.isEmpty()) {
                return 0;
            }
            return this.mPlayerIds.peek().intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.l.ttquic.PreloadManager", "getActivePlayer", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public class PreloadTask implements Runnable {
        public CallbackRunnable _d_p;
        public TTRequestParam h;
        public Bundle i;
        public String a = "";
        public int b = -1;
        public final AtomicInteger c = new AtomicInteger(0);
        public long d = -1;
        public long e = -1;
        public int f = 0;
        public int g = -1;
        public final CountDownLatch j = new CountDownLatch(1);

        @Override // java.lang.Runnable
        public final void run() throws InterruptedException {
            int iNative_preload;
            String str;
            if (this.c.get() != 1 && this.c.get() != 6) {
                str = String.format("PreloadTask state invalid : %d", Integer.valueOf(this.c.get()));
                iNative_preload = -3007;
            } else {
                PreloadManager preloadManager = PreloadManager.this;
                iNative_preload = preloadManager.native_preload(preloadManager.mNativePtr, this.h);
                if (iNative_preload != 0) {
                    str = "invoke native_preload error";
                } else {
                    try {
                        this.j.await();
                        return;
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.l.ttquic.PreloadManager$PreloadTask", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
            }
            TTEvent tTEvent = new TTEvent();
            tTEvent.what = 2;
            tTEvent.url = this.a;
            tTEvent.error = str;
            tTEvent.code = iNative_preload;
            Message messageObtainMessage = PreloadManager.this.mEventHandler.obtainMessage();
            messageObtainMessage.what = tTEvent.what;
            messageObtainMessage.obj = tTEvent;
            PreloadManager.this.mEventHandler.sendMessage(messageObtainMessage);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PreloadTask{url='");
            sb.append(this.a);
            sb.append('\'');
            sb.append(", playerId=");
            sb.append(this.b);
            sb.append(", state=");
            sb.append(this.c);
            sb.append(", cachedTime=");
            sb.append(this.d);
            sb.append(", code=");
            sb.append(this.f);
            sb.append(", mode=");
            sb.append(this.g);
            sb.append(", requestParam=");
            sb.append(this.h);
            sb.append(", scheduleTime=");
            sb.append(this.e);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public PreloadTask() {
        }
    }

    public PreloadManager() {
        this.mPreloadCacheMaxAgeSec = 600;
        this.mPlayCacheMaxAgeSec = 600;
        this.mRequestOpenTimeout = 5000;
        this.mRequestReadTimeout = 5000;
        this.mEnableCancelAll = 1;
        this.mMpdPreloadMinSec = -1;
        this.mListenerLock = new Object();
        this.mListeners = new HashMap<>();
        this.mPreloadList = new HashSet();
        this.mTasks = new LruCache<>(64);
        this.mTaskLock = new Object();
        this.mCurrentTask = null;
        this.mPlayerIds = new Stack<>();
        int i = 0;
        this.mPreloadExecutor = new TransmitThreadPoolExecutor(1, 1, 0L, TimeUnit.SECONDS, new PriorityBlockingQueue(64, new TaskComparator(i)), new PreloadThreadFactory(i));
    }

    private int initContext() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.videoarch.live.ttquic.ContextUtils");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("initApplicationContext", Context.class);
                method.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{this.mContext.getApplicationContext()});
            }
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.videoarch.live.ttquic.JNIUtils");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 != null) {
                Method method2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod("setClassLoader", ClassLoader.class);
                method2.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, new Object[]{this.mContext.getClassLoader()});
            }
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.l.ttquic.PreloadManager", "initContext", "java/lang/Throwable", ProfileManager.VERSION);
            return -4002;
        }
    }

    private int loadLibrary() {
        try {
            LibraryLoader.LIZ("ttffmpeg");
            try {
                LibraryLoader.LIZ("ffmpeg_dashdec");
                try {
                    LibraryLoader.LIZ("ttmcmaf");
                    try {
                        LibraryLoader.LIZ("vcbasekit");
                        try {
                            LibraryLoader.LIZ("ttquic");
                            try {
                                LibraryLoader.LIZ("ttpreload");
                                return 0;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.vid8.l.ttquic.PreloadManager", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                                return -1004;
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.vid8.l.ttquic.PreloadManager", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                            return -1001;
                        }
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.vid8.l.ttquic.PreloadManager", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                        return -1006;
                    }
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.vid8.l.ttquic.PreloadManager", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                    return -1002;
                }
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.s.vid8.l.ttquic.PreloadManager", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                return -1005;
            }
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.s.vid8.l.ttquic.PreloadManager", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            return -1003;
        }
    }

    public void recordResource(String str) {
        this.mPreloadList.add(str);
    }

    public void attachPlayer(int i) {
        this.mPlayerIds.push(Integer.valueOf(i));
    }

    public String cacheKey(String str) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.clearQuery();
        return builderBuildUpon.build().getPath();
    }

    public void detachPlayer(int i) {
        try {
            this.mPlayerIds.remove(Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.l.ttquic.PreloadManager", "detachPlayer", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void removeListener(int i) {
        synchronized (this.mListenerLock) {
            this.mListeners.remove(Integer.valueOf(i));
        }
    }

    public int cancelAll(int i) {
        PreloadTask preloadTask;
        if (this.mEnableCancelAll == 1 && this.mNativePtr != 0 && (preloadTask = this.mCurrentTask) != null) {
            preloadTask.c.set(3);
            native_cancel(this.mNativePtr, this.mCurrentTask.a);
            return 0;
        }
        return -1;
    }

    public void updateTaskState(TTEvent tTEvent) {
        PreloadTask preloadTask;
        if (tTEvent.what == 0 || TextUtils.isEmpty(tTEvent.url) || (preloadTask = this.mTasks.get(cacheKey(tTEvent.url))) == null) {
            return;
        }
        synchronized (this.mTaskLock) {
            this.mCurrentTask = null;
        }
        int i = tTEvent.what;
        if (1 == i) {
            preloadTask.c.set(4);
            preloadTask.d = System.currentTimeMillis();
            preloadTask.j.countDown();
        } else {
            if (2 != i) {
                return;
            }
            preloadTask.c.set(5);
            preloadTask.f = tTEvent.code;
            preloadTask.j.countDown();
        }
    }

    public void addListener(int i, Object obj) {
        synchronized (this.mListenerLock) {
            if (obj instanceof PreloadListener) {
                this.mListeners.put(Integer.valueOf(i), (PreloadListener) obj);
            }
        }
    }

    public int cancel(int i, String str) {
        PreloadTask preloadTask = this.mTasks.get(cacheKey(str));
        if (preloadTask == null) {
            return -3002;
        }
        if (preloadTask.b != i) {
            return -3003;
        }
        if (1 != preloadTask.c.get()) {
            return -3004;
        }
        preloadTask.c.set(3);
        native_cancel(this.mNativePtr, str);
        return 0;
    }

    public int init(Context context, String str) {
        if (mInitialized) {
            return 0;
        }
        this.mContext = context.getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        sb.append("/pullstream.scfg");
        this.mQuicScfgPath = StringBuilderCache.release(sb);
        int iLoadLibrary = loadLibrary();
        if (iLoadLibrary != 0) {
            return iLoadLibrary;
        }
        TTEngineParam tTEngineParam = new TTEngineParam();
        int engineParam = parseEngineParam(str, tTEngineParam);
        if (engineParam != 0) {
            return engineParam;
        }
        int iInitContext = initContext();
        if (iInitContext != 0) {
            return iInitContext;
        }
        int iInitEvent = initEvent();
        if (iInitEvent != 0) {
            return iInitEvent;
        }
        long jNative_init = native_init(tTEngineParam, this.mEventHandler);
        this.mNativePtr = jNative_init;
        if (jNative_init == 0) {
            return -4000;
        }
        mInitialized = true;
        return 0;
    }

    private int parseEngineParam(String str, TTEngineParam tTEngineParam) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("cacheMaxSize")) {
                tTEngineParam.cacheMaxSize = jSONObject.optInt("cacheMaxSize");
            }
            if (jSONObject.has("PreloadCacheMaxAge")) {
                this.mPreloadCacheMaxAgeSec = jSONObject.optInt("PreloadCacheMaxAge");
            }
            if (jSONObject.has("PlayCacheMaxAge")) {
                this.mPlayCacheMaxAgeSec = jSONObject.optInt("PlayCacheMaxAge");
            }
            if (jSONObject.has("openTimeout")) {
                this.mRequestOpenTimeout = jSONObject.optInt("openTimeout");
            }
            if (jSONObject.has("readTimeout")) {
                this.mRequestReadTimeout = jSONObject.optInt("readTimeout");
            }
            if (jSONObject.has("EnableCancelAll")) {
                this.mEnableCancelAll = jSONObject.optInt("EnableCancelAll");
            }
            if (jSONObject.has("MpdPreloadMinSec")) {
                this.mMpdPreloadMinSec = jSONObject.optInt("MpdPreloadMinSec");
            }
            if (jSONObject.has("optCancelTask")) {
                this.mOptCancelTask = jSONObject.optInt("optCancelTask");
            }
            if (tTEngineParam.cacheMaxSize <= 0) {
                tTEngineParam.cacheMaxSize = 209715200;
            }
            new StringBuilder();
            String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.mContext).getAbsolutePath();
            String str2 = File.separator;
            tTEngineParam.cachePath = O.C(absolutePath, str2, "live_preload");
            new StringBuilder();
            tTEngineParam.flvCachePath = O.C(tTEngineParam.cachePath, str2, "flv");
            File file = new File(tTEngineParam.cachePath);
            if (!file.exists() && !file.mkdirs()) {
                return -1;
            }
            File file2 = new File(tTEngineParam.flvCachePath);
            if (!file2.exists() && !file2.mkdirs()) {
                return -1;
            }
            if (this.mPreloadCacheMaxAgeSec <= 0) {
                this.mPreloadCacheMaxAgeSec = 600;
            }
            if (this.mPlayCacheMaxAgeSec <= 0) {
                this.mPlayCacheMaxAgeSec = 600;
            }
            if (this.mRequestOpenTimeout <= 0) {
                this.mRequestOpenTimeout = 5000;
            }
            if (this.mRequestReadTimeout <= 0) {
                this.mRequestReadTimeout = 5000;
                return 0;
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.l.ttquic.PreloadManager", "parseEngineParam", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1;
        }
    }

    public Bundle getPreloadInfo(String str, int i) {
        int i2;
        Bundle bundle = new Bundle();
        long jCurrentTimeMillis = 0;
        int i3 = -1;
        String string = "";
        if (i != 0 && 1 != i) {
            i2 = -2;
        } else {
            String strCacheKey = cacheKey(str);
            PreloadTask preloadTask = this.mTasks.get(strCacheKey);
            if (preloadTask == null) {
                if (this.mPreloadList.contains(strCacheKey)) {
                    i2 = -3002;
                } else {
                    i2 = -3009;
                }
            } else if (4 != preloadTask.c.get() && 6 != preloadTask.c.get()) {
                if (1 == preloadTask.c.get()) {
                    i2 = -3001;
                } else if (5 == preloadTask.c.get()) {
                    i2 = preloadTask.f;
                } else {
                    i2 = -999;
                }
            } else if (preloadTask.d > 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - preloadTask.d;
                if (jCurrentTimeMillis < this.mPlayCacheMaxAgeSec * 1000) {
                    int i4 = preloadTask.g;
                    if (i4 == -1) {
                        i2 = -3005;
                    } else {
                        i2 = 0;
                        if (i4 == 1) {
                            if (jCurrentTimeMillis >= preloadTask.h.cmafPreloadMPDExpMs) {
                                i2 = -8002;
                            }
                        } else {
                            string = preloadTask.i.getString("resolution", "");
                        }
                        i3 = preloadTask.g;
                    }
                } else {
                    i2 = -8000;
                }
            } else {
                i2 = -8001;
            }
        }
        bundle.putInt("preload_result", i2);
        bundle.putLong("time_delta", jCurrentTimeMillis);
        bundle.putInt("preload_mode", i3);
        bundle.putString("preload_resolution", string);
        return bundle;
    }

    private int parseSdkParams(String str, String str2, TTRequestParam tTRequestParam) {
        try {
            tTRequestParam.url = str;
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has("cmaf")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("cmaf"));
                if (jSONObject2.has("CmafEnableFastOpen")) {
                    tTRequestParam.cmafEnableFastOpen = jSONObject2.optInt("CmafEnableFastOpen");
                }
                if (jSONObject2.has("CmafSkipInitSection")) {
                    tTRequestParam.cmafSkipInitSection = jSONObject2.optInt("CmafSkipInitSection");
                }
                if (jSONObject2.has("CmafStartSegmentOffset")) {
                    tTRequestParam.cmafStartSegOffset = jSONObject2.optInt("CmafStartSegmentOffset");
                }
                if (jSONObject2.has("CmafPreloadNum")) {
                    tTRequestParam.cmafPreloadNum = jSONObject2.optInt("CmafPreloadNum");
                }
                if (jSONObject2.has("CmafPreloadParallel")) {
                    tTRequestParam.cmafPreloadParallel = jSONObject2.optInt("CmafPreloadParallel");
                }
                if (jSONObject2.has("CmafPreloadMPDUpdateMs")) {
                    tTRequestParam.cmafPreloadMPDUpdateMs = jSONObject2.optInt("CmafPreloadMPDUpdateMs");
                }
                if (jSONObject2.has("CmafPreloadMPDExpMs")) {
                    tTRequestParam.cmafPreloadMPDExpMs = jSONObject2.optInt("CmafPreloadMPDExpMs");
                }
            }
            if (jSONObject.has("httpx")) {
                String strOptString = jSONObject.optString("httpx");
                tTRequestParam.httpxParams = strOptString;
                JSONObject jSONObject3 = new JSONObject(strOptString);
                if (jSONObject3.has("HttpQuicVersion")) {
                    tTRequestParam.quicVersion = jSONObject3.optInt("HttpQuicVersion");
                }
                if (jSONObject3.has("HttpEnableCertVerify")) {
                    tTRequestParam.enableCertVerify = jSONObject3.optInt("HttpEnableCertVerify");
                }
            }
            if (jSONObject.has("LivePreloadConfig")) {
                JSONObject jSONObject4 = new JSONObject(jSONObject.optString("LivePreloadConfig"));
                if (jSONObject4.has("PreloadMode")) {
                    tTRequestParam.preloadMode = jSONObject4.optInt("PreloadMode", -1);
                }
            }
            if (jSONObject.has("quic")) {
                tTRequestParam.quicParams = jSONObject.optString("quic");
            }
            if (jSONObject.has("EnableSaveSCFG")) {
                if (1 == jSONObject.optInt("EnableSaveSCFG")) {
                    try {
                        tTRequestParam.quicSCFGAddr = this.mQuicScfgPath;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.vid8.l.ttquic.PreloadManager", "parseSdkParams", "java/lang/Exception", ProfileManager.VERSION);
                        return -2004;
                    }
                }
            }
            if (jSONObject.has("SuggestProtocol")) {
                String strOptString2 = jSONObject.optString("SuggestProtocol");
                tTRequestParam.protocol = strOptString2;
                if (TextUtils.equals("h2", strOptString2)) {
                    tTRequestParam.httpVersion = 2;
                    tTRequestParam.lowProtocol = 1;
                    tTRequestParam.cryptoProtocol = 2;
                } else if (TextUtils.equals("h2q", strOptString2)) {
                    tTRequestParam.httpVersion = 2;
                    tTRequestParam.lowProtocol = 2;
                    tTRequestParam.cryptoProtocol = 1;
                } else if (TextUtils.equals("tls", strOptString2)) {
                    tTRequestParam.httpVersion = 1;
                    tTRequestParam.lowProtocol = 1;
                    tTRequestParam.cryptoProtocol = 2;
                } else if (TextUtils.equals("tcp", strOptString2)) {
                    tTRequestParam.httpVersion = 1;
                    tTRequestParam.lowProtocol = 0;
                }
            }
            if (jSONObject.has("SuggestFormat")) {
                tTRequestParam.format = jSONObject.optString("SuggestFormat");
            }
            if (jSONObject.has("CacheFrameCount")) {
                tTRequestParam.cacheFrameCount = jSONObject.optInt("CacheFrameCount");
            }
            if (jSONObject.has("CacheDuration")) {
                tTRequestParam.cacheDuration = jSONObject.optInt("CacheDuration");
            }
            if (jSONObject.has("MinCacheDuration")) {
                tTRequestParam.minCacheDuration = jSONObject.optInt("MinCacheDuration");
            }
            if (jSONObject.has("CacheMode")) {
                tTRequestParam.cacheMode = jSONObject.optInt("CacheMode");
            }
            tTRequestParam.httpCacheMaxAgeSec = this.mPreloadCacheMaxAgeSec;
            tTRequestParam.openTimeoutMs = this.mRequestOpenTimeout;
            tTRequestParam.readTimeoutMs = this.mRequestReadTimeout;
            tTRequestParam.optCancelTask = this.mOptCancelTask;
            return 0;
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        if (r18 == 0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int preload(int r20, java.lang.String r21, java.lang.String r22, android.os.Bundle r23) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.live.ttquic.PreloadManager.preload(int, java.lang.String, java.lang.String, android.os.Bundle):int");
    }
}
