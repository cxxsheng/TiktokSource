package com.bytedance.minigame.nativegame;

import X.C0JFO;
import X.C472400IXr;
import X.C472780IZd;
import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.SystemClock;
import android.system.Os;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ReflectUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.loading.LoadingErrorCode;
import com.bytedance.minigame.stark.container.utils.InjectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.stark.container.utils.Sslubpro;
import com.bytedance.unbridge.UNBridge;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.NavigateGameModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.unity3d.player.UnityPlayer;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnityNativeEngine {
    public static Surface defSurface;
    public static InitUnityData prepareUnityData;
    public static SurfaceTexture surfaceTexture;
    public static volatile UnityPlayer unityPlayer;
    public static final UnityNativeEngine INSTANCE = new UnityNativeEngine();
    public static long feedMuteLinkSwitch = -1;

    public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        surfaceHolder.addCallback(callback);
    }

    public static final class InitUnityData {
        public final String cacheDir;
        public final String externalCache;
        public final String externalFiles;
        public final String filesDir;
        public final boolean isNeedSslub;
        public final String libPath;
        public final String mainPath;
        public final String mpId;
        public final String packageName;
        public final String versionType;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.isNeedSslub), this.libPath, this.mainPath, this.externalFiles, this.externalCache, this.filesDir, this.cacheDir, this.packageName, this.versionType, this.mpId};
        }

        public final InitUnityData copy(boolean z, String libPath, String mainPath, String externalFiles, String externalCache, String filesDir, String cacheDir, String packageName, String versionType, String mpId) {
            Intrinsics.checkNotNullParameter(libPath, "libPath");
            Intrinsics.checkNotNullParameter(mainPath, "mainPath");
            Intrinsics.checkNotNullParameter(externalFiles, "externalFiles");
            Intrinsics.checkNotNullParameter(externalCache, "externalCache");
            Intrinsics.checkNotNullParameter(filesDir, "filesDir");
            Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(versionType, "versionType");
            Intrinsics.checkNotNullParameter(mpId, "mpId");
            return new InitUnityData(z, libPath, mainPath, externalFiles, externalCache, filesDir, cacheDir, packageName, versionType, mpId);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof InitUnityData) {
                return CheckNpe.checkEqual(((InitUnityData) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("UnityNativeEngine$InitUnityData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final String getCacheDir() {
            return this.cacheDir;
        }

        public final String getExternalCache() {
            return this.externalCache;
        }

        public final String getExternalFiles() {
            return this.externalFiles;
        }

        public final String getFilesDir() {
            return this.filesDir;
        }

        public final String getLibPath() {
            return this.libPath;
        }

        public final String getMainPath() {
            return this.mainPath;
        }

        public final String getMpId() {
            return this.mpId;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final String getVersionType() {
            return this.versionType;
        }

        public final boolean isNeedSslub() {
            return this.isNeedSslub;
        }

        public InitUnityData(boolean z, String libPath, String mainPath, String externalFiles, String externalCache, String filesDir, String cacheDir, String packageName, String versionType, String mpId) {
            Intrinsics.checkNotNullParameter(libPath, "libPath");
            Intrinsics.checkNotNullParameter(mainPath, "mainPath");
            Intrinsics.checkNotNullParameter(externalFiles, "externalFiles");
            Intrinsics.checkNotNullParameter(externalCache, "externalCache");
            Intrinsics.checkNotNullParameter(filesDir, "filesDir");
            Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(versionType, "versionType");
            Intrinsics.checkNotNullParameter(mpId, "mpId");
            this.isNeedSslub = z;
            this.libPath = libPath;
            this.mainPath = mainPath;
            this.externalFiles = externalFiles;
            this.externalCache = externalCache;
            this.filesDir = filesDir;
            this.cacheDir = cacheDir;
            this.packageName = packageName;
            this.versionType = versionType;
            this.mpId = mpId;
        }
    }

    public static final class InitUnityResult {
        public final LoadingErrorCode error;
        public long injectDexTime;
        public final boolean isSuccess;

        public final InitUnityResult copy(boolean z, LoadingErrorCode loadingErrorCode, long j) {
            return new InitUnityResult(z, loadingErrorCode, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InitUnityResult)) {
                return false;
            }
            InitUnityResult initUnityResult = (InitUnityResult) obj;
            return this.isSuccess == initUnityResult.isSuccess && this.error == initUnityResult.error && this.injectDexTime == initUnityResult.injectDexTime;
        }

        public int hashCode() {
            int i = (this.isSuccess ? 1231 : 1237) * 31;
            LoadingErrorCode loadingErrorCode = this.error;
            int iHashCode = loadingErrorCode == null ? 0 : loadingErrorCode.hashCode();
            long j = this.injectDexTime;
            return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InitUnityResult(isSuccess=");
            sb.append(this.isSuccess);
            sb.append(", error=");
            sb.append(this.error);
            sb.append(", injectDexTime=");
            sb.append(this.injectDexTime);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final LoadingErrorCode getError() {
            return this.error;
        }

        public final long getInjectDexTime() {
            return this.injectDexTime;
        }

        public final boolean isSuccess() {
            return this.isSuccess;
        }

        public final void setInjectDexTime(long j) {
            this.injectDexTime = j;
        }

        public InitUnityResult(boolean z, LoadingErrorCode loadingErrorCode, long j) {
            this.isSuccess = z;
            this.error = loadingErrorCode;
            this.injectDexTime = j;
        }
    }

    public final UnityPlayer getUnityPlayer() {
        return unityPlayer;
    }

    public final InitUnityData getPrepareData() {
        InitUnityData initUnityData = prepareUnityData;
        if (initUnityData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
            return null;
        }
        return initUnityData;
    }

    public final void unbindSurface() {
        UnityPlayer unityPlayer2 = unityPlayer;
        if (unityPlayer2 != null) {
            INSTANCE.changeSurface(unityPlayer2, null);
        }
    }

    public final void release() {
        BdpLogger.e("UnityNativeEngine", BuildConfig.BUILD_TYPE);
        unityPlayer = null;
        surfaceTexture = null;
        defSurface = null;
    }

    private final long getFeedMuteAudioConfig() {
        long j = feedMuteLinkSwitch;
        if (j != -1) {
            return j;
        }
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL("sc_native_feed_mute_audio_config");
        if (jSONObjectLIZLLL == null) {
            return -1L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFeedMuteAudioConfig -> ");
        sb.append(jSONObjectLIZLLL);
        BdpLogger.i("UnityNativeEngine", StringBuilderCache.release(sb));
        long jOptLong = jSONObjectLIZLLL.optLong("config", -1L);
        feedMuteLinkSwitch = jOptLong;
        return jOptLong;
    }

    public final void pause() {
        HashMap map = new HashMap();
        map.put("onHide", Boolean.TRUE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnAppHideEvent-->");
        sb.append(map);
        BdpLogger.d("UnityNativeEngine", StringBuilderCache.release(sb));
        UNBridge.call("OnAppHideEvent", map);
        C472400IXr.LIZ(false);
        UnityPlayer unityPlayer2 = unityPlayer;
        if (unityPlayer2 != null) {
            unityPlayer2.pause();
        }
    }

    private final void upSelfSurfaceViewStateListen(UnityPlayer unityPlayer2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField = UnityPlayer.class.getDeclaredField("mGlView");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(unityPlayer2);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.SurfaceView");
        SurfaceView surfaceView = (SurfaceView) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get Unity mGLView-->");
        sb.append(surfaceView);
        BdpLogger.d("UnityNativeEngine", StringBuilderCache.release(sb));
        android_view_SurfaceHolder_fork_by_transmit_addCallback(surfaceView.getHolder(), new SurfaceHolder.Callback() { // from class: com.bytedance.minigame.nativegame.UnityNativeEngine.upSelfSurfaceViewStateListen.1
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_bytedance_minigame_nativegame_UnityNativeEngine$upSelfSurfaceViewStateListen$1_fork_by_transmit_surfaceCreated(surfaceHolder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_bytedance_minigame_nativegame_UnityNativeEngine$upSelfSurfaceViewStateListen$1_fork_by_transmit_surfaceCreated(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                BdpLogger.i("UnityNativeEngine", "mGlView -->surfaceCreated");
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                BdpLogger.i("UnityNativeEngine", "mGlView -->surfaceDestroyed");
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                BdpLogger.i("UnityNativeEngine", "mGlView -->surfaceChanged");
            }
        });
    }

    public final void changeDisplayOverride(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeDisplayOverride-->");
        sb.append(z);
        BdpLogger.i("UnityNativeEngine", StringBuilderCache.release(sb));
        UnityPlayer unityPlayer2 = unityPlayer;
        if (unityPlayer2 != null) {
            try {
                ReflectUtil.setFieldOrThrow(unityPlayer2, "mMainDisplayOverride", Boolean.valueOf(z));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.nat.uni13", "chadis1ov", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void muteAudio(final boolean z) {
        final UnityPlayer unityPlayer2 = unityPlayer;
        if (unityPlayer2 != null) {
            UnityNativeEngine unityNativeEngine = INSTANCE;
            unityNativeEngine.muteAudio(unityPlayer2, z);
            long feedMuteAudioConfig = unityNativeEngine.getFeedMuteAudioConfig();
            if (feedMuteAudioConfig > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("muteAudio delay ->");
                sb.append(feedMuteAudioConfig);
                BdpLogger.i("UnityNativeEngine", StringBuilderCache.release(sb));
                BdpPool.postMain(feedMuteAudioConfig, new Runnable() { // from class: com.bytedance.minigame.nativegame.UnityNativeEngine$muteAudio$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UnityNativeEngine.INSTANCE.muteAudio(unityPlayer2, z);
                    }
                });
            }
        }
    }

    public final void resume(BdpAppContext appContext) {
        String schema;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        BdpLogger.d("UnityNativeEngine", "resume");
        C472400IXr.LIZ(true);
        NavigateGameModule navigateGameModule = C0JFO.LJJIIJ;
        if (navigateGameModule != null) {
            SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
            if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
                schema = "";
            }
            navigateGameModule.onResume(schema);
        }
        final UnityPlayer unityPlayer2 = unityPlayer;
        if (unityPlayer2 != null) {
            unityPlayer2.resume();
            BdpPool.postMain(150L, new Runnable() { // from class: com.bytedance.minigame.nativegame.UnityNativeEngine$resume$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!unityPlayer2.hasWindowFocus()) {
                        BdpLogger.i("UnityNativeEngine", "force set window focus changed");
                        unityPlayer2.windowFocusChanged(true);
                    }
                }
            });
        }
    }

    public final void prepareData(InitUnityData initUnityData) {
        Intrinsics.checkNotNullParameter(initUnityData, "initUnityData");
        prepareUnityData = initUnityData;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UC Path-->");
        InitUnityData initUnityData2 = prepareUnityData;
        if (initUnityData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
            initUnityData2 = null;
        }
        sb.append(initUnityData2);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("UnityNativeEngine", objArr);
        File file = new File(initUnityData.getExternalFiles());
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(initUnityData.getExternalCache());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(initUnityData.getFilesDir());
        if (!file3.exists()) {
            file3.mkdirs();
        }
        File file4 = new File(initUnityData.getCacheDir());
        if (!file4.exists()) {
            file4.mkdirs();
        }
        try {
            File[] fileArrListFiles = new File(initUnityData.getLibPath()).listFiles();
            if (fileArrListFiles != null) {
                for (File file5 : fileArrListFiles) {
                    File file6 = new File(Os.readlink(file5.getPath()));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("set unity lib link file mtime:");
                    sb2.append(file6.getPath());
                    BdpLogger.d("UnityNativeEngine", StringBuilderCache.release(sb2));
                    file6.setLastModified(System.currentTimeMillis());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.uni13", "prepareData", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("UnityNativeEngine", "set unity native lib file mtime failed,", e);
        }
        getFeedMuteAudioConfig();
    }

    public final synchronized InitUnityResult startUnity(Context context) {
        SurfaceTexture surfaceTexture2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (prepareUnityData == null) {
            BdpLogger.e("UnityNativeEngine", "not set prepareUnityData");
            return new InitUnityResult(false, LoadingErrorCode.WEBGL_RUNTIME_LOAD_FAILED, 0L);
        }
        InitUnityData initUnityData = prepareUnityData;
        if (initUnityData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
            initUnityData = null;
        }
        UnityDelegateActivity unityDelegateActivity = new UnityDelegateActivity(context, initUnityData);
        if (unityPlayer == null) {
            InitUnityResult initUnityResultInitUnityPlayer = initUnityPlayer(unityDelegateActivity, context);
            if (!initUnityResultInitUnityPlayer.isSuccess()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init unity error, errMsg-->");
                sb.append(initUnityResultInitUnityPlayer.getError());
                BdpLogger.e("UnityNativeEngine", StringBuilderCache.release(sb));
                return initUnityResultInitUnityPlayer;
            }
        }
        try {
            BdpLogger.i("UnityNativeEngine", "initUnity");
            if (Build.VERSION.SDK_INT >= 26) {
                surfaceTexture2 = new SurfaceTexture(false);
                surfaceTexture2.setDefaultBufferSize(1080, 1920);
            } else {
                surfaceTexture2 = new SurfaceTexture(0, false);
                surfaceTexture2.setDefaultBufferSize(1080, 1920);
                surfaceTexture2.detachFromGLContext();
            }
            surfaceTexture = surfaceTexture2;
            defSurface = new Surface(surfaceTexture);
            UnityPlayer unityPlayer2 = unityPlayer;
            if (unityPlayer2 != null) {
                unityPlayer2.requestFocus();
            }
            UnityPlayer unityPlayer3 = unityPlayer;
            if (unityPlayer3 != null) {
                unityPlayer3.resume();
            }
            UnityPlayer unityPlayer4 = unityPlayer;
            Intrinsics.checkNotNull(unityPlayer4);
            changeSurface(unityPlayer4, defSurface);
            UnityPlayer unityPlayer5 = unityPlayer;
            if (unityPlayer5 != null) {
                unityPlayer5.windowFocusChanged(true);
            }
            UnityPlayer unityPlayer6 = unityPlayer;
            Intrinsics.checkNotNull(unityPlayer6);
            changeSurface(unityPlayer6, defSurface);
            UnityPlayer unityPlayer7 = unityPlayer;
            Intrinsics.checkNotNull(unityPlayer7);
            muteAudio(unityPlayer7, true);
            return new InitUnityResult(true, null, 0L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.uni13", "stuni1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new InitUnityResult(false, LoadingErrorCode.WEBGL_RUNTIME_LOAD_FAILED, 0L);
        }
    }

    private final void changeSurface(UnityPlayer unityPlayer2, Surface surface) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeSurface -->");
        sb.append(surface);
        sb.append(", Thread-->");
        sb.append(ThreadMethodProxy.currentThread());
        BdpLogger.i("UnityNativeEngine", StringBuilderCache.release(sb));
        ReflectUtil.callMethod(unityPlayer2, "updateDisplayInternal", 0, surface);
    }

    public final void muteAudio(UnityPlayer unityPlayer2, boolean z) {
        try {
            ReflectUtil.callMethod(unityPlayer2, "nativeMuteMasterAudio", Boolean.valueOf(z));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("muteAudio call nativeMuteMasterAudio ");
            sb.append(z);
            BdpLogger.i("UnityNativeEngine", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.uni13", "muteAudio", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("muteAudio Error-->");
            sb2.append(e);
            BdpLogger.e("UnityNativeEngine", StringBuilderCache.release(sb2));
        }
    }

    public final synchronized InitUnityResult initUnityPlayer(Context context, Context applicationContext) {
        UnityPlayer unityPlayer2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        BdpLogger.i("UnityNativeEngine", "initUnityPlayer");
        long j = 0;
        if (prepareUnityData == null) {
            BdpLogger.e("UnityNativeEngine", "not set prepareUnityData");
            return new InitUnityResult(false, LoadingErrorCode.WEBGL_RUNTIME_LOAD_FAILED, 0L);
        }
        if (unityPlayer == null) {
            BdpLogger.d("UnityNativeEngine", "InjectionUtils start injection");
            InitUnityData initUnityData = prepareUnityData;
            if (initUnityData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
                initUnityData = null;
            }
            if (initUnityData.isNeedSslub()) {
                InitUnityData initUnityData2 = prepareUnityData;
                if (initUnityData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
                    initUnityData2 = null;
                }
                Sslubpro.puproj(initUnityData2.getLibPath());
            }
            SCBoxIniter sCBoxIniter = SCBoxIniter.INSTANCE;
            InitUnityData initUnityData3 = prepareUnityData;
            if (initUnityData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
                initUnityData3 = null;
            }
            sCBoxIniter.initSCBox(applicationContext, initUnityData3.getMpId());
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            InitUnityData initUnityData4 = prepareUnityData;
            if (initUnityData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
                initUnityData4 = null;
            }
            String mainPath = initUnityData4.getMainPath();
            InitUnityData initUnityData5 = prepareUnityData;
            if (initUnityData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
                initUnityData5 = null;
            }
            String libPath = initUnityData5.getLibPath();
            String pathSeparator = File.pathSeparator;
            Intrinsics.checkNotNullExpressionValue(pathSeparator, "pathSeparator");
            boolean zStartInjection = InjectionUtils.startInjection(context, mainPath, (String[]) StringsKt__StringsKt.split$default((CharSequence) libPath, new String[]{pathSeparator}, false, 0, 6, (Object) null).toArray(new String[0]));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unity native inj result -->");
            sb.append(zStartInjection);
            BdpLogger.i("UnityNativeEngine", StringBuilderCache.release(sb));
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            changeDisplayOverride(false);
            try {
                Constructor<?>[] constructors = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.unity3d.player.UnityPlayer").getConstructors();
                int length = constructors.length;
                for (int i = 0; i < length; i++) {
                    Class<?>[] parameterTypes = constructors[i].getParameterTypes();
                    if (parameterTypes.length != 1) {
                        break;
                    }
                    if (Activity.class.isAssignableFrom(parameterTypes[0])) {
                        BdpLogger.d("UnityNativeEngine", "create UnityPlayer ,constructor params is Activity");
                        Object objNewInstance = constructors[i].newInstance(context);
                        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.unity3d.player.UnityPlayer");
                        unityPlayer2 = (UnityPlayer) objNewInstance;
                    } else if (Context.class.isAssignableFrom(parameterTypes[0])) {
                        BdpLogger.d("UnityNativeEngine", "create UnityPlayer ,constructor params is Context");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("libDirPaths=");
                        sb2.append(context.getApplicationInfo().nativeLibraryDir);
                        BdpLogger.i("UnityNativeEngine", StringBuilderCache.release(sb2));
                        Object objNewInstance2 = constructors[i].newInstance(context);
                        Intrinsics.checkNotNull(objNewInstance2, "null cannot be cast to non-null type com.unity3d.player.UnityPlayer");
                        unityPlayer2 = (UnityPlayer) objNewInstance2;
                    } else {
                        BdpLogger.e("UnityNativeEngine", "create UnityPlayer error");
                        unityPlayer2 = new UnityPlayer(context);
                    }
                    unityPlayer = unityPlayer2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.nat.uni13", "inuni1pla", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                unityPlayer = new UnityPlayer(context);
            }
            if (unityPlayer == null) {
                BdpLogger.e("UnityNativeEngine", "create UnityPlayer error");
                return new InitUnityResult(false, LoadingErrorCode.GAME_SETUP_ERROR, 0L);
            }
            InitUnityData initUnityData6 = prepareUnityData;
            if (initUnityData6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
                initUnityData6 = null;
            }
            if (initUnityData6.isNeedSslub()) {
                InitUnityData initUnityData7 = prepareUnityData;
                if (initUnityData7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
                    initUnityData7 = null;
                }
                Sslubpro.puproj2(initUnityData7.getLibPath());
            }
            j = jElapsedRealtime2;
        }
        return new InitUnityResult(true, null, j);
    }

    public final void bindSurface(Surface surface, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        UnityPlayer unityPlayer2 = unityPlayer;
        if (unityPlayer2 != null) {
            INSTANCE.changeSurface(unityPlayer2, surface);
        }
    }
}
