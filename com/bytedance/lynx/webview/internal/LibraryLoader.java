package com.bytedance.lynx.webview.internal;

import X.C1281280jL1;
import X.C21695619ol;
import X.C21699319pM;
import X.C21700119pU;
import X.C21700319pW;
import X.C21701219pf;
import X.C21701719pk;
import X.C21702119po;
import X.C21702319pq;
import X.C21702519ps;
import X.C21702719pu;
import X.C21702819pv;
import X.C21704019q7;
import X.C21704119q8;
import X.C21706119qS;
import X.C439990H7a;
import X.InterfaceC21707319qe;
import X.RunnableC21703619q3;
import X.RunnableC21703719q4;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.util.SparseArray;
import android.webkit.WebViewFactoryProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.bean.LoadInfo;
import com.bytedance.lynx.webview.bean.LoadType;
import com.bytedance.lynx.webview.bean.PrepareInfo;
import com.bytedance.lynx.webview.glue.TTWebProviderWrapper;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.LibraryLoader;
import com.bytedance.lynx.webview.internal.LoadEventType;
import com.bytedance.lynx.webview.internal.SdkSharedPrefs;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.lynx.webview.util.CoreLifeCycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexClassLoader;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class LibraryLoader {
    public static final HashSet<String> LJIILJJIL;
    public static final C21702819pv LJIILL;
    public static final AtomicReference<Boolean> LJIILLIIL;
    public static final AtomicReference<Boolean> LJIIZILJ;
    public static final AtomicBoolean LJIJ;
    public static final AtomicBoolean LJIJI;
    public static final AtomicBoolean LJIJJ;
    public static final AtomicBoolean LJIJJLI;
    public static boolean LJIL;
    public static String LJJ;
    public MappedByteBuffer LIZ;
    public RandomAccessFile LIZIZ;
    public FileChannel LIZJ;
    public FileLock LIZLLL;
    public FileChannel LJ;
    public TransmitHandler LJFF;
    public PthreadHandlerThreadV2 LJI;
    public WebViewFactoryProvider LJII;
    public TTWebProviderWrapper LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJ = "";
    public volatile C21701719pk LJIIJJI;
    public ClassLoader LJIIL;
    public SharedPreferences LJIILIIL;

    public final synchronized TTWebProviderWrapper LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public static void LJIJ() {
        C21704119q8.LIZLLL("preInitFinish");
        final TTWebContext tTWebContext = TTWebContext.getInstance();
        if (tTWebContext.LJFF != null) {
            TTWebContext.LJIILL.post(new Runnable() { // from class: X.19qL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    tTWebContext.LJFF.LIZLLL();
                }
            });
        }
    }

    public final boolean LJJ() {
        synchronized (this) {
            try {
                this.LJII = null;
                LJIJ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryLoader", "setStatusToSystem", "java/lang/Exception", ProfileManager.VERSION);
                C21704019q7.LIZJ("[Load] setStatusToSystem error: ", e);
                return false;
            }
        }
        return true;
    }

    static {
        new ArrayList<String>() { // from class: com.bytedance.lynx.webview.internal.LibraryLoader.1
            {
                add("ttwebview_res.apk");
                add("chrome_100_percent.pak");
                add("natives_blob.bin");
                add("classes.dex");
                add("libwebviewbytedance.so");
            }
        };
        LJIILJJIL = new HashSet<String>() { // from class: com.bytedance.lynx.webview.internal.LibraryLoader.2
            {
                add("com.android.webview.chromium.ContentSettingsAdapter");
                add("com.android.webview.chromium.DrawGLFunctor");
                add("com.android.webview.chromium.WebViewChromium");
                add("com.android.webview.chromium.WebViewChromiumAwInit");
                add("com.android.webview.chromium.WebViewChromiumFactoryProvider");
                add("com.android.webview.chromium.WebViewChromiumFactoryProviderWrapper");
                add("org.chromium.base.ApkAssets");
                add("org.chromium.base.ContextUtils");
                add("org.chromium.base.PathUtils");
                add("org.chromium.base.PathService");
                add("org.chromium.base.library_loader.LibraryLoader");
                add("org.chromium.android_webview.AwBrowserContext");
                add("org.chromium.android_webview.AwBrowserProcess");
                add("org.chromium.android_webview.AwContents");
                add("org.chromium.android_webview.AwContentsClient");
                add("org.chromium.android_webview.AwContentsClientBridge");
                add("org.chromium.android_webview.AwContentsStatics");
                add("org.chromium.android_webview.AwContents$WindowAndroidWrapper");
                add("org.chromium.android_webview.AwInterfaceRegistrar");
                add("org.chromium.android_webview.AwSettings");
                add("org.chromium.android_webview.safe_browsing.AwSafeBrowsingConfigHelper");
                add("org.chromium.components.autofill.AutofillProvider");
                add("org.chromium.content.browser.data.LoadingProfile");
                add("org.chromium.content.browser.device_posture.DevicePosturePlatformProviderAndroid");
                add("org.chromium.content.browser.framehost.NavigationControllerImpl");
                add("org.chromium.content.browser.input.ImeAdapterImpl");
                add("org.chromium.net.NetworkChangeNotifier");
                add("org.chromium.net.NetworkChangeNotifierAutoDetect");
                add("org.chromium.support_lib_callback_glue.SupportLibWebViewContentsClientAdapter");
                add("org.chromium.ui.base.ViewAndroidDelegate");
            }
        };
        LJIILL = new C21702819pv();
        Boolean bool = Boolean.FALSE;
        LJIILLIIL = new AtomicReference<>(bool);
        LJIIZILJ = new AtomicReference<>(bool);
        LJIJ = new AtomicBoolean(false);
        LJIJI = new AtomicBoolean(false);
        LJIJJ = new AtomicBoolean();
        LJIJJLI = new AtomicBoolean(false);
        LJIL = true;
        LJJ = "";
    }

    public static boolean LIZIZ() {
        if (LJIILLIIL.get().booleanValue()) {
            final SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
            sdkSharedPrefs.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(sdkSharedPrefs.LIZ);
            sb.append("crashUptoLimit");
            if (sdkSharedPrefs.LIZIZ.getBoolean(StringBuilderCache.release(sb), false)) {
                TTWebContext.LJJ(new Runnable() { // from class: X.19pY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        sdkSharedPrefs.LJIILL("0620010001", "", "Any");
                        C21699319pM.LIZLLL(null);
                        TTWebContext.getInstance().getSdkSharedPrefs().LJIIJJI(false);
                    }
                });
                C21704019q7.LIZIZ("[Load] CrashTime upto limits, use system WebView");
                TTWebContext.LJIIIZ().LIZIZ = -113;
                C21702119po.LIZLLL(EventType.LOAD_CRASH_FALLBACK);
                return true;
            }
        }
        return false;
    }

    public static void LJIJI() {
        if (LJIILL.LJIIIIZZ() && TTWebContext.LJIIZILJ()) {
            LJIJ.compareAndSet(false, true);
            TTWebProviderWrapper tTWebProviderWrapperLJIIIZ = TTWebContext.getInstance().LIZIZ.LJIIIZ();
            if (tTWebProviderWrapperLJIIIZ != null) {
                C21704119q8.LIZLLL("LibraryLoader", "ttwebview prepared, start to hot reload.");
                SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
                synchronized (sdkSharedPrefs) {
                    C21704019q7.LIZLLL("[Load] resetAllLoadInfoFor Builtin");
                    sdkSharedPrefs.LIZLLL = null;
                    sdkSharedPrefs.LIZJ = null;
                }
                tTWebProviderWrapperLJIIIZ.ensureFactoryProviderCreated(true);
            }
            LibraryLoader libraryLoader = TTWebContext.getInstance().LIZIZ;
            C21701719pk c21701719pk = libraryLoader.LJIIJJI;
            WebViewFactoryProvider systemProvider = libraryLoader.LJIIIIZZ.getSystemProvider();
            if (c21701719pk != null && !c21701719pk.setSysClassLoader(systemProvider.getClass().getClassLoader())) {
                C21704119q8.LIZLLL("Builtin setSysClassLoader Failed!");
            }
        }
    }

    public final String LJIL() {
        try {
            byte[] bArr = new byte[1024];
            int i = 0;
            while (i < 1024) {
                byte b = this.LIZ.get(i);
                if (b == 0) {
                    break;
                }
                bArr[i] = b;
                i++;
            }
            return new String(bArr, 0, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryLoader", "readShm", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("read shm error:");
            sb.append(e.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            return null;
        }
    }

    public final boolean LJJII() throws InterruptedException, IOException {
        for (int i = 0; i < 200; i++) {
            try {
                FileLock fileLockLock = this.LIZJ.lock(0L, 1L, true);
                this.LIZLLL = fileLockLock;
                if (fileLockLock != null) {
                    return true;
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryLoader", "waitForContentLock", "java/io/IOException", ProfileManager.VERSION);
                if (i == 0) {
                    C21704019q7.LIZJ("[Load] waitForContentLock lock Failed!", e);
                }
            }
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ly.we.in.LibraryLoader", "waitForContentLock", "java/lang/InterruptedException", ProfileManager.VERSION);
                C21704019q7.LIZJ("[Load] waitForContentLock sleep Failed!", e2);
            }
        }
        C21704019q7.LIZIZ("[Load] waitForContentLock TimeOut!");
        return false;
    }

    public final void LJIILL() throws IOException {
        String str;
        try {
            File file = new File(C21702719pu.LIZ());
            if (!file.exists()) {
                file.mkdirs();
            }
            if (this.LIZIZ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C21702719pu.LIZ());
                sb.append("com.bytedance.webview.chromium.shm.lock");
                File file2 = new File(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[Load] initializeShm ShareMemoryFile ");
                if (file2.exists()) {
                    str = "";
                } else {
                    str = "not ";
                }
                sb2.append(str);
                sb2.append("exist");
                C21704019q7.LIZLLL(StringBuilderCache.release(sb2));
                this.LIZIZ = new RandomAccessFile(file2, "rw");
            }
            if (this.LIZ == null) {
                FileChannel channel = this.LIZIZ.getChannel();
                this.LIZJ = channel;
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, 1024L);
                this.LIZ = map;
                map.load();
            }
            if (this.LJ == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(C21702719pu.LIZ());
                sb3.append("com.bytedance.webview.chromium.shm.lock.ensure");
                this.LJ = new RandomAccessFile(new File(StringBuilderCache.release(sb3)), "rw").getChannel();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryLoader", "initializeShm", "java/lang/Exception", ProfileManager.VERSION);
            C21704019q7.LIZJ("initializeShm Failed! ", e);
        }
    }

    public static Object LJII(Object obj) throws NoSuchFieldException, SecurityException {
        Field declaredField = obj.getClass().getDeclaredField("dexElements");
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    public static Object LJIIIIZZ(BaseDexClassLoader baseDexClassLoader) throws NoSuchFieldException, SecurityException {
        Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
        declaredField.setAccessible(true);
        return declaredField.get(baseDexClassLoader);
    }

    public static void LJIJJ(PrepareInfo prepareInfo) {
        C21704119q8.LIZLLL("LibraryLoader", "onPreloadFinish", prepareInfo.b);
        if (!prepareInfo.LIZ()) {
            C21704119q8.LIZLLL("LibraryLoader", "onPreloadFinish but no finish file");
        } else if (!prepareInfo.LIZIZ()) {
            C21704119q8.LIZLLL("LibraryLoader", "onPreloadFinish but dex not compiled");
        }
    }

    public final boolean LJIIJ(boolean z) throws IOException {
        try {
            FileLock fileLockTryLock = this.LIZJ.tryLock(0L, 1L, z);
            this.LIZLLL = fileLockTryLock;
            if (fileLockTryLock == null) {
                return false;
            }
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryLoader", "getShmContentLock", "java/io/IOException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Load] getShmContentLock failed !! ");
            sb.append(z);
            C21704019q7.LIZJ(StringBuilderCache.release(sb), e);
            return false;
        }
    }

    public final void LJJIII(String str) throws IOException {
        try {
            this.LIZIZ.setLength(1024L);
            byte[] bytes = str.getBytes(Charset.defaultCharset());
            int i = 0;
            while (i < Math.min(bytes.length, 1024)) {
                this.LIZ.put(i, bytes[i]);
                i++;
            }
            while (i < 1024) {
                this.LIZ.put(i, (byte) 0);
                i++;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryLoader", "writeShm", "java/lang/Exception", ProfileManager.VERSION);
            C21704119q8.LIZIZ("write shm error: ", e.toString());
        }
    }

    public static void LJI(Context context) {
        if (Setting.LIZLLL().LIZJ("sdk_isolate_ttwebview_resources_enabled", false)) {
            C21704119q8.LIZIZ("LibraryLoader", "Add TTWebView resources to WebViewContextWrapper only.");
            return;
        }
        try {
            SparseArray sparseArray = (SparseArray) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(AssetManager.class.getMethod("getAssignedPackageIdentifiers", new Class[0]), context.getResources().getAssets(), new Object[0]);
            for (int i = 0; i < sparseArray.size(); i++) {
                if (sparseArray.valueAt(i).toString().equals("com.bytedance.webview")) {
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryLoader", "ensureResourcesLoaded", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String strLJIIIZ = C21702719pu.LJIIIZ(LJIILL.b);
        if (new File(strLJIIIZ).exists()) {
            if (!C21700319pW.LIZ(context, strLJIIIZ)) {
                C21704119q8.LIZIZ("LibraryLoader", "add resource error!");
                return;
            } else {
                if (!C21700319pW.LIZ(context.getApplicationContext(), strLJIIIZ)) {
                    C21704119q8.LIZIZ("LibraryLoader", "add resource error!");
                    return;
                }
                return;
            }
        }
        C21704119q8.LIZIZ("LibraryLoader", "No ttwebview resource for app.");
    }

    public final boolean LJIIJJI(final LoadInfo loadInfo) {
        FileLock fileLockTryLock;
        if (loadInfo.LJII()) {
            C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => doCrossProcessInitialization => getTypeCrossProcess end");
            return true;
        }
        try {
            C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => doCrossProcessInitialization => getTypeCrossProcess begin");
            LJIILL();
            try {
                fileLockTryLock = this.LJ.tryLock(0L, 1L, false);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryLoader", "getEnsureLock", "java/io/IOException", ProfileManager.VERSION);
                C21704019q7.LIZJ("[Load] getEnsureLock Failed! ", e);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.in.LibraryLoader", "getTypeCrossProcess", "java/lang/Throwable", ProfileManager.VERSION);
            C21704019q7.LIZJ("[Load] getTypeCrossProcess faild !", th);
            loadInfo.a = "0620010001";
            loadInfo.b = "";
        }
        if (fileLockTryLock != null) {
            if (LJIIJ(false)) {
                LJIILLIIL.set(Boolean.TRUE);
                LoadType loadType = LoadType.TTWEBVIEW;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(loadType.getName());
                sb.append('-');
                sb.append(loadInfo.a);
                sb.append('-');
                sb.append(loadInfo.b);
                String strRelease = StringBuilderCache.release(sb);
                LJJ = loadInfo.b;
                LJJIII(strRelease);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[Load] getTypeCrossProcess Set webview type to shm: ");
                sb2.append(strRelease);
                C21704019q7.LIZLLL(StringBuilderCache.release(sb2));
                this.LIZLLL.release();
                if (!LJIIJ(true)) {
                    C21704019q7.LIZIZ("[Load] getShmContentLock Failed ! return false! ");
                    fileLockTryLock.release();
                    return false;
                }
                fileLockTryLock.release();
                C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => doCrossProcessInitialization => getTypeCrossProcess end");
                return true;
            }
            fileLockTryLock.release();
        } else {
            C21704019q7.LIZIZ("[Load] getEnsure Lock Failed!");
        }
        if (!LJJII()) {
            return false;
        }
        LJIIZILJ.set(Boolean.TRUE);
        String strLJIL = LJIL();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[Load] Read type from shm: ");
        sb3.append(strLJIL);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb3));
        LJIJJLI(strLJIL, new InterfaceC21707319qe() { // from class: X.19qG
            @Override // X.InterfaceC21707319qe
            public final void LIZ(LoadType loadType2, String str, String str2) {
                LoadInfo loadInfo2 = loadInfo;
                loadInfo2.a = str;
                loadInfo2.b = str2;
                LibraryLoader.LJJ = str2;
            }
        });
        C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => doCrossProcessInitialization => getTypeCrossProcess end");
        return true;
    }

    public static void LJ(String str) throws JSONException {
        boolean z;
        if (LJIJJLI.compareAndSet(false, true)) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            TTWebContext.LJIIIZ().LIZIZ();
            Context context = tTWebContext.LIZ;
            SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.we.in.LibraryLoader", "dex2Oat", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadProvider:");
                sb.append(th.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preloadProvider:");
                sb2.append(th.toString());
                C21695619ol.LIZ(StringBuilderCache.release(sb2));
                sdkSharedPrefs.LJIILLIIL(EventType.LOAD_CRASHED);
            }
            if (new File(C21702719pu.LIZLLL(str)).exists()) {
                int i = Build.VERSION.SDK_INT;
                if (i < 26) {
                    new DexClassLoader(C21702719pu.LIZLLL(str), C21702719pu.LJIIJJI(str), null, context.getClassLoader());
                } else if (i < 30) {
                    String strLIZLLL = C21702719pu.LIZLLL(str);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(C21702719pu.LJIIJJI(str));
                    sb3.append("classes.dex");
                    if (DexFile.loadDex(strLIZLLL, StringBuilderCache.release(sb3), 0) != null) {
                    }
                    z = false;
                }
                z = true;
            } else {
                z = false;
            }
            if (z) {
                try {
                    new File(C21702719pu.LIZJ(str)).createNewFile();
                    EventStatistics.LJ(EventType.LOAD_PRELOAD_SUCCESS, null);
                    C21704119q8.LIZLLL("LibraryLoader", "dex preload success!");
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ly.we.in.LibraryLoader", "doDexCompile", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Create compile finish file error :");
                    sb4.append(th2.toString());
                    C21704119q8.LIZIZ(StringBuilderCache.release(sb4));
                    TTWebContext.LJIIIZ().LIZLLL(3);
                    EventStatistics.LJ(EventType.LOAD_PRELOAD_ERROR, null);
                }
            } else {
                C21704119q8.LIZLLL("LibraryLoader", "dex preload error!");
                TTWebContext.LJIIIZ().LIZLLL(3);
                EventStatistics.LJ(EventType.LOAD_PRELOAD_ERROR, null);
            }
            LJIJJLI.set(false);
            return;
        }
        C21704119q8.LIZLLL("someone doing dex compile at same time!");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(com.bytedance.lynx.webview.bean.LoadInfo r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.webview.internal.LibraryLoader.LIZLLL(com.bytedance.lynx.webview.bean.LoadInfo):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c A[Catch: all -> 0x01b9, TryCatch #1 {all -> 0x01b9, blocks: (B:3:0x0011, B:4:0x0013, B:7:0x001e, B:9:0x002d, B:11:0x0033, B:16:0x003e, B:18:0x0057, B:28:0x00b5, B:30:0x00bb, B:31:0x00cb, B:33:0x00eb, B:35:0x0113, B:37:0x011d, B:39:0x0147, B:41:0x014f, B:43:0x0169, B:45:0x0171, B:47:0x018b, B:17:0x004c, B:24:0x008e, B:26:0x00a8, B:51:0x01b8, B:5:0x0014, B:6:0x001d), top: B:57:0x0011, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.webkit.WebViewFactoryProvider LJIILIIL(com.bytedance.lynx.webview.bean.LoadInfo r11) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.webview.internal.LibraryLoader.LJIILIIL(com.bytedance.lynx.webview.bean.LoadInfo):android.webkit.WebViewFactoryProvider");
    }

    public final void LJJI(Context context) {
        C21704019q7.LIZLLL("[Load] startRendererProcess");
        try {
            Bundle bundle = C21702319pq.LIZIZ;
            synchronized (bundle) {
                bundle.putLong("tick_render_start_render_process_start", System.currentTimeMillis());
            }
            C21702519ps.LIZIZ(new TTWebProviderWrapper(true));
            C21702319pq.LJIIIIZZ();
            LJIILL();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.in.LibraryLoader", "startRendererProcess", "java/lang/Throwable", ProfileManager.VERSION);
            C21704019q7.LIZJ("startRendererProcess error:", th);
            EventStatistics.LJ(EventType.RENDERER_PROCESS_HOOK_ERROR, null);
        }
        if (LJJII()) {
            String strLJIL = LJIL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Load] Read type from shm: ");
            sb.append(strLJIL);
            C21704019q7.LIZLLL(StringBuilderCache.release(sb));
            LJIJJLI(strLJIL, new InterfaceC21707319qe() { // from class: X.19qD
                @Override // X.InterfaceC21707319qe
                public final void LIZ(LoadType loadType, String str, String str2) {
                    C21702819pv c21702819pv = LibraryLoader.LJIILL;
                    synchronized (c21702819pv) {
                        c21702819pv.a = str;
                        c21702819pv.b = str2;
                        c21702819pv.c = loadType;
                    }
                }
            });
            String str = LJIILL.b;
            C21702319pq.LJIIIZ();
            this.LJIIL = context.getClassLoader();
            if (!LIZ(context, C21702719pu.LJIIJJI(str), new String[]{C21702719pu.LJIIIZ(str), C21702719pu.LIZLLL(str)})) {
                C21704019q7.LIZIZ("[Load] startRendererProcess addClassesToClassLoader error.");
                EventStatistics.LJ(EventType.RENDERER_PROCESS_HOOK_ERROR, null);
            }
            String strLIZIZ = C21702719pu.LIZIZ(str);
            String string = context.getClassLoader().toString();
            if (!string.contains(str)) {
                boolean zExists = new File(strLIZIZ).exists();
                boolean zExists2 = new File(C21702719pu.LIZLLL(str)).exists();
                if (!zExists || !zExists2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[Load] The classloader inject directory exists ");
                    sb2.append(zExists);
                    sb2.append(" dex file exists ");
                    sb2.append(zExists2);
                    C21704019q7.LIZIZ(StringBuilderCache.release(sb2));
                } else {
                    C21704019q7.LIZIZ("[Load] The classloader inject directory exists ALL, what's wrong?");
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[Load] The classloader that has been injected into classes.dex: (");
            sb3.append(context.getClassLoader().hashCode());
            sb3.append(")");
            sb3.append(string);
            C21704019q7.LIZLLL(StringBuilderCache.release(sb3));
            this.LJIIJ = strLIZIZ;
            C21702319pq.LJIIJJI();
            this.LJIIJJI = new C21701719pk();
            C21702319pq.LJIIJ();
            this.LJIIJJI.loadLibrary(strLIZIZ);
            C21702319pq.LJII();
            Setting.LIZLLL().getClass();
            Setting.LIZIZ();
            C21702319pq.LJIILIIL();
            C21704019q7.LIZLLL("[Load] startRenderProcess finish.");
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("org.chromium.content.app.SandboxedProcessService0");
                C1281280jL1.LIZ().LIZ.storeInt("count_renderer_unable_to_start", 0);
                return;
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryLoader", "startRendererProcess", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                return;
            }
        }
        C21704019q7.LIZIZ("[Load] startRendererProcess get md5 failed.");
        EventStatistics.LJ(EventType.RENDERER_PROCESS_HOOK_ERROR, null);
    }

    public static boolean LJIILLIIL(LoadInfo loadInfo) {
        String str;
        C21701219pf c21701219pf = new C21701219pf(LoadEventType.Default_Type);
        boolean z = false;
        if (!C21700319pW.LIZLLL()) {
            TTWebContext.getInstance().getSdkSharedPrefs().LJIILLIIL(EventType.DISABLED_BY_ABI);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Load] LoadPreCheck failed!!! cpu_abi::");
            sb.append(Build.CPU_ABI);
            C21704019q7.LIZIZ(StringBuilderCache.release(sb));
            TTWebContext.LJIIIZ().LIZIZ = -5;
            C21702119po.LIZLLL(EventType.LOAD_ABI_CHECK_FAILED);
        } else {
            c21701219pf.LIZ = LoadEventType.LoadPreCheck_abi_enbale;
            if (TTWebContext.LIZIZ(C439990H7a.LIZ(TTWebContext.getInstance().LIZ))) {
                c21701219pf.LIZ = LoadEventType.CheckSwitch_enable_ttwebview;
                if (!TTWebContext.getInstance().getSdkSharedPrefs().getEnableStatus()) {
                    C21704019q7.LIZIZ("[Load] TTWebView disable by sdk");
                    TTWebContext.LJIIIZ().LIZIZ = -100;
                    C21702119po.LIZLLL(EventType.LOAD_SWITCH_FROM_PREF);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[Load] LoadPreCheck failed!!! checkSwitch failed.");
                    SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
                    sdkSharedPrefs.getClass();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(sdkSharedPrefs.LIZ);
                    sb3.append("switch_disable_reason");
                    sb2.append(sdkSharedPrefs.LIZIZ.getString(StringBuilderCache.release(sb3), "default"));
                    C21704019q7.LIZIZ(StringBuilderCache.release(sb2));
                    TTWebContext.LJIIIZ().LIZIZ = -100;
                } else {
                    c21701219pf.LIZ = LoadEventType.LoadPreCheck_switch_enable;
                    if (!loadInfo.LIZJ(c21701219pf)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[Load] LoadPreCheck failed!!! soVersion is unsuited.");
                        sb4.append(loadInfo.a);
                        C21704019q7.LIZIZ(StringBuilderCache.release(sb4));
                        TTWebContext.LJIIIZ().LIZIZ = 100;
                    } else {
                        c21701219pf.LIZ = LoadEventType.LoadPreCheck_soVersion_suited;
                        if (loadInfo.b.isEmpty()) {
                            C21704019q7.LIZIZ("[Load] LoadPreCheck failed!!! md5 is empty.");
                            c21701219pf.LIZ = LoadEventType.LoadPreCheck_decompress_md5_empty;
                            TTWebContext.LJIIIZ().LIZIZ = 102;
                            C21702119po.LIZLLL(EventType.LOAD_MD5_IS_EMPTY);
                        } else {
                            c21701219pf.LIZ = LoadEventType.LoadPreCheck_md5_not_empty;
                            if (!loadInfo.LIZ()) {
                                C21704019q7.LIZIZ("[Load] LoadPreCheck failed!!! finish file not exits.");
                                if (C439990H7a.LIZIZ(TTWebContext.getInstance().LIZ)) {
                                    EventStatistics.LJI(EventType.DOWNLOAD_RESULT, null, false);
                                }
                                TTWebContext.LJIIIZ().LIZIZ = 103;
                                C21702119po.LIZLLL(EventType.LOAD_PREPARE_NOT_FINISHED);
                            } else {
                                c21701219pf.LIZ = LoadEventType.LoadPreCheck_so_exits;
                                if (!TTWebContext.LJII().equals(TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("supportHostAbi", "32"))) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("[Load] LoadPreCheck failed!!! hostAbi is disable! setHostAbi:");
                                    sb5.append(TTWebContext.LJII());
                                    sb5.append(" supportHostAbi:");
                                    sb5.append(TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("supportHostAbi", "32"));
                                    C21704019q7.LIZIZ(StringBuilderCache.release(sb5));
                                    TTWebContext.LJIIIZ().LIZIZ = -102;
                                    C21702119po.LIZLLL(EventType.LOAD_ABI_NOT_SUPPORT);
                                } else {
                                    c21701219pf.LIZ = LoadEventType.LoadPreCheck_hostabi_enable;
                                    if (!loadInfo.LIZIZ()) {
                                        C21704019q7.LIZIZ("[Load] LoadPreCheck failed!!! Dex Compiled finish file not exits!");
                                        TTWebContext.LJIIIZ().LIZIZ = 105;
                                        C21702119po.LIZLLL(EventType.LOAD_DEX_COMPILE_UNFINISHED);
                                        if (C439990H7a.LIZIZ(TTWebContext.getInstance().LIZ)) {
                                            EventStatistics.LJI(EventType.DOWNLOAD_RESULT, null, true);
                                        }
                                    } else {
                                        c21701219pf.LIZ = LoadEventType.LoadPreCheck_dex_compiled;
                                        if (loadInfo.LJFF() > 99 && !Setting.LIZLLL().LIZJ("sdk_enable_use_ttweb_classloader", false)) {
                                            C21704019q7.LIZIZ("[Load] LoadPreCheck failed!!! Kernel version above 99 But disable TTWebClassLoader.");
                                            TTWebContext.LJIIIZ().LIZIZ = 106;
                                            C21702119po.LIZLLL(EventType.LOAD_RS_NO_CLASSLOADER);
                                        } else {
                                            c21701219pf.LIZ = LoadEventType.LoadPreCheck_rs_kernel;
                                            if (loadInfo.LJFF() > 62) {
                                                c21701219pf.LIZ = LoadEventType.LoadPreCheck_not_support_core;
                                                String str2 = loadInfo.b;
                                                if (!Setting.LIZLLL().LIZJ("sdk_enable_integrity_check", false)) {
                                                    C21704019q7.LIZLLL("[Load] Ignore integrity check because disabled by settings.");
                                                } else if (!TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getBoolean("has_changed_last_modified", false)) {
                                                    C21704019q7.LIZLLL("[Load] Ignore integrity check because last_modified has not been changed.");
                                                } else {
                                                    long jLJ = C21699319pM.LJ();
                                                    StringBuilder sb6 = StringBuilderCache.get();
                                                    sb6.append(C21702719pu.LIZIZ(str2));
                                                    sb6.append("libwebviewbytedance.so");
                                                    File file = new File(StringBuilderCache.release(sb6));
                                                    File file2 = new File(C21702719pu.LIZLLL(str2));
                                                    long jLastModified = file.lastModified();
                                                    long jLastModified2 = file2.lastModified();
                                                    StringBuilder sb7 = StringBuilderCache.get();
                                                    sb7.append("[Load] For so: expected value: ");
                                                    sb7.append(jLJ);
                                                    sb7.append(", acutal value: ");
                                                    sb7.append(jLastModified);
                                                    C21704019q7.LIZLLL(StringBuilderCache.release(sb7));
                                                    StringBuilder sb8 = StringBuilderCache.get();
                                                    sb8.append("[Load] For dex: expected value: ");
                                                    sb8.append(jLJ);
                                                    sb8.append(", acutal value: ");
                                                    sb8.append(jLastModified2);
                                                    C21704019q7.LIZLLL(StringBuilderCache.release(sb8));
                                                    if (jLJ != jLastModified || jLJ != jLastModified2) {
                                                        C21704019q7.LIZIZ("[Load] LoadPreCheck failed!!! TTWebView integrity check failed.");
                                                        TTWebContext.LJIIIZ().LIZIZ = 108;
                                                        C21702119po.LIZLLL(EventType.LOAD_INTEGRITY_CHECK_FAILED);
                                                    }
                                                }
                                                c21701219pf.LIZ = LoadEventType.LoadPreCheck_integrity_check;
                                                z = true;
                                            } else {
                                                C21704019q7.LIZIZ("[Load] LoadPreCheck failed!!! kernel version 62 is not supported by refactor SDK.");
                                                TTWebContext.LJIIIZ().LIZIZ = 107;
                                                C21702119po.LIZLLL(EventType.LOAD_CHECK_62_UNSUPPORTED);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("[Load] LoadPreCheck failed!!! checkSwitch failed.");
                SdkSharedPrefs sdkSharedPrefs2 = TTWebContext.getInstance().getSdkSharedPrefs();
                sdkSharedPrefs2.getClass();
                StringBuilder sb32 = StringBuilderCache.get();
                sb32.append(sdkSharedPrefs2.LIZ);
                sb32.append("switch_disable_reason");
                sb22.append(sdkSharedPrefs2.LIZIZ.getString(StringBuilderCache.release(sb32), "default"));
                C21704019q7.LIZIZ(StringBuilderCache.release(sb22));
                TTWebContext.LJIIIZ().LIZIZ = -100;
            }
        }
        C21700119pU.LIZ(c21701219pf.LIZ);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("[Load] Before loading, check the current env. result:");
        if (z) {
            str = "success";
        } else {
            str = "failed";
        }
        sb9.append(str);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb9));
        return z;
    }

    public static void LJIJJLI(String str, InterfaceC21707319qe interfaceC21707319qe) {
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER, 3);
        if (strArrSplit.length == 3) {
            interfaceC21707319qe.LIZ(LoadType.getLoadTypeByValue(strArrSplit[0]), strArrSplit[1], strArrSplit[2]);
        } else {
            C21704119q8.LIZIZ("LibraryLoader", "Parse shm string error.");
        }
    }

    public final Class<?> LIZJ(String str, boolean z) {
        ClassLoader classLoader = this.LJIIL;
        if (LJIILL.LJFF() > 104) {
            if (str.startsWith("com.bytedance.org.chromium")) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str.replace("com.bytedance.org.chromium", "org.chromium"), z, classLoader);
            }
            if (str.startsWith("com.bytedance.webview.chromium")) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str.replace("com.bytedance.webview.chromium", "com.android.webview.chromium"), z, classLoader);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, z, classLoader);
    }

    public final void LJFF(Context context, boolean z) {
        Setting settingLIZLLL = Setting.LIZLLL();
        String strLIZ = C439990H7a.LIZ(context);
        int iValue = ProcessFeatureIndex.ENABLE_WARMUP.value();
        settingLIZLLL.getClass();
        if (!Setting.LJI(strLIZ, iValue, false) && !z) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.19ok
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C21704119q8.LIZLLL("TT_WEBVIEW", "doStartWebEngine startWebEngineOnUiThread");
                Trace.beginSection("LibraryLoader.doStartWebEngine");
                try {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.a.LIZJ("com.bytedance.webview.chromium.WebViewChromiumFactoryProviderWrapper", true).getMethod("startWebEngineOnUiThread", new Class[0]), this.a.LJII, new Object[0]);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryLoader$6", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("doStartWebEngine error:");
                        sb.append(e.toString());
                        C21704119q8.LIZIZ("TT_WEBVIEW", StringBuilderCache.release(sb));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } finally {
                    Trace.endSection();
                }
            }
        };
        int iLJ = Setting.LIZLLL().LJ(1, "sdk_warmup_delay_second");
        if (z) {
            runnable.run();
        } else {
            TTWebContext.LJIJJ(runnable, iLJ * 1000);
        }
    }

    public final TTWebProviderWrapper LJIILJJIL(RunnableC21703619q3 runnableC21703619q3, RunnableC21703719q4 runnableC21703719q4) {
        C21704119q8.LIZLLL("LibraryLoader initProviderWrapper");
        if (TTWebContext.LJIJJLI || TTWebContext.getInstance().LJIJI()) {
            synchronized (this) {
                if (this.LJI == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("library-loader-io", -1);
                    this.LJI = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                }
                if (this.LJFF == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(this.LJI.getLooper());
                    QmiHandler.setName2(transmitHandler, "LibraryLoader_ensureThreadCreated_mHandler");
                    this.LJFF = transmitHandler;
                }
            }
        }
        return new TTWebProviderWrapper(this.LJFF, runnableC21703619q3, runnableC21703719q4, new TTWebProviderWrapper.ProviderCallback() { // from class: X.19qZ
            @Override // com.bytedance.lynx.webview.glue.TTWebProviderWrapper.ProviderCallback
            public final WebViewFactoryProvider getTTGlueProvider() {
                return this.LIZ.LJII;
            }
        }, new TTWebProviderWrapper.EventCallback() { // from class: X.19qI
            @Override // com.bytedance.lynx.webview.glue.TTWebProviderWrapper.EventCallback
            public final void sendEnsureTime(long j) throws JSONException {
                EventStatistics.LJ(EventType.LOAD_TRACE_EVENT_ENSURE, Long.valueOf(j));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL(X.RunnableC21703619q3 r10, X.RunnableC21703719q4 r11) throws org.json.JSONException {
        /*
            r9 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = com.bytedance.lynx.webview.internal.LibraryLoader.LJIJJ
            r7 = 1
            boolean r0 = r0.getAndSet(r7)
            r5 = 0
            r8 = 0
            if (r0 == 0) goto L24
            java.lang.String r0 = "[Load] hookProviderWrapper has been call more than once!"
            X.C21704019q7.LIZIZ(r0)
            r8 = 0
        L11:
            com.bytedance.lynx.webview.internal.EventType r0 = com.bytedance.lynx.webview.internal.EventType.LOAD_HOOK_AFTER_SYSTEM
            com.bytedance.lynx.webview.internal.EventStatistics.LJ(r0, r5)
            r9.LJIIIIZZ = r5
            boolean r0 = com.bytedance.lynx.webview.internal.LibraryLoader.LJIL
            if (r0 == 0) goto L9f
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Before calling all WebView interfaces, TTWebView must be initialized."
            r1.<init>(r0)
            throw r1
        L24:
            boolean r0 = X.C21702319pq.LIZ
            long r0 = java.lang.System.currentTimeMillis()
            X.C21702319pq.LIZLLL = r0
            android.os.Bundle r3 = X.C21702319pq.LIZIZ
            monitor-enter(r3)
            java.lang.String r2 = "tick_hook_provider_wrapper_start"
            long r0 = X.C21702319pq.LIZLLL     // Catch: java.lang.Throwable -> La0
            r3.putLong(r2, r0)     // Catch: java.lang.Throwable -> La0
            monitor-exit(r3)     // Catch: java.lang.Throwable -> La0
            com.bytedance.lynx.webview.glue.TTWebProviderWrapper r0 = r9.LJIILJJIL(r10, r11)     // Catch: java.lang.Throwable -> L74
            r9.LJIIIIZZ = r0     // Catch: java.lang.Throwable -> L74
            boolean r6 = X.C21702519ps.LIZJ(r0)     // Catch: java.lang.Throwable -> L74
            r9.LJIIIZ = r6     // Catch: java.lang.Throwable -> L72
            if (r6 == 0) goto L56
            java.lang.String r0 = "sProviderInstance set in first position success."
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L72
            X.C21704119q8.LIZLLL(r0)     // Catch: java.lang.Throwable -> L72
            com.bytedance.lynx.webview.glue.TTWebProviderWrapper r0 = r9.LJIIIIZZ     // Catch: java.lang.Throwable -> L72
            if (r0 == 0) goto L69
            r0.asyncTriggerEnsure()     // Catch: java.lang.Throwable -> L77
            goto L6a
        L56:
            com.bytedance.lynx.webview.internal.TTWebContext$KernelLoadListener r1 = com.bytedance.lynx.webview.internal.TTWebContext.LJIIIZ()     // Catch: java.lang.Throwable -> L72
            r0 = -111(0xffffffffffffff91, float:NaN)
            r1.LIZIZ = r0     // Catch: java.lang.Throwable -> L72
            com.bytedance.lynx.webview.internal.EventType r0 = com.bytedance.lynx.webview.internal.EventType.LOAD_HOOK_TOO_LATE     // Catch: java.lang.Throwable -> L72
            X.C21702119po.LIZLLL(r0)     // Catch: java.lang.Throwable -> L72
            java.lang.String r0 = "hook late check init time"
            X.C21704019q7.LIZIZ(r0)     // Catch: java.lang.Throwable -> L72
            goto L6b
        L69:
            r7 = 0
        L6a:
            r8 = r7
        L6b:
            long r0 = java.lang.System.currentTimeMillis()
            X.C21702319pq.LJ = r0
            goto L9b
        L72:
            r4 = move-exception
            goto L79
        L74:
            r4 = move-exception
            r6 = 0
            goto L79
        L77:
            r4 = move-exception
            r8 = r7
        L79:
            java.lang.String r3 = "c.b.ly.we.in.LibraryLoader"
            java.lang.String r2 = "hookProviderWrapper"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.lynx.webview.internal.EventType r0 = com.bytedance.lynx.webview.internal.EventType.LOAD_UNASSIGNED
            com.bytedance.lynx.webview.internal.EventStatistics.LJ(r0, r5)
            java.lang.String r1 = "hookProvider:"
            java.lang.String r0 = r4.toString()
            java.lang.String r0 = O.O.C(r1, r0)
            X.C21695619ol.LIZ(r0)
            java.lang.String r0 = "[Load] hookProviderWrapper failed."
            X.C21704019q7.LIZJ(r0, r4)
        L9b:
            if (r6 != 0) goto L9f
            goto L11
        L9f:
            return r8
        La0:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> La0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.webview.internal.LibraryLoader.LJIIL(X.19q3, X.19q4):boolean");
    }

    public final void LJJIFFI(LoadInfo loadInfo, final C21706119qS c21706119qS) {
        C21702819pv c21702819pv;
        C21702819pv c21702819pv2;
        boolean z;
        String str = loadInfo.b;
        boolean z2 = false;
        if (!TextUtils.isEmpty(str)) {
            Context context = TTWebContext.getInstance().LIZ;
            if (this.LJIILIIL == null) {
                this.LJIILIIL = KevaSpAopHook.getSharedPreferences(context, "CrossProcessesMd5", 0);
            }
            this.LJIILIIL.edit().putString(C439990H7a.LIZ(context), str).commit();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Load-tmp] LibraryLoader doCrossProcessInitialization loadmd5 ");
        sb.append(loadInfo.b);
        sb.append(" version ");
        sb.append(loadInfo.a);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
        C21700119pU.LIZ(LoadEventType.DoCrossProcessInitialization_begin);
        long jCurrentTimeMillis = System.currentTimeMillis();
        final boolean z3 = true;
        try {
            Bundle bundle = C21702319pq.LIZIZ;
            synchronized (bundle) {
                bundle.putLong("tick_load_precheck_start", System.currentTimeMillis());
            }
            if (loadInfo.LJII()) {
                try {
                    C21702119po.LIZLLL(EventType.LOAD_NO_SO_INFO);
                } catch (Throwable th) {
                    th = th;
                    z2 = true;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ly.we.in.LibraryLoader", "doCrossProcessInitialization", "java/lang/Throwable", ProfileManager.VERSION);
                    } catch (Throwable th2) {
                        th = th2;
                        z3 = z2;
                        if (z3) {
                        }
                        c21702819pv = LJIILL;
                        if (!c21702819pv.LJIIIIZZ() && !LJJ()) {
                            throw new RuntimeException("Create system provider error.");
                        }
                        c21702819pv.LJIIJJI();
                        TTWebContext.LJJ(new Runnable() { // from class: X.19pi
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                String str2;
                                boolean zLIZLLL;
                                boolean z4;
                                boolean z5;
                                boolean z6;
                                File[] fileArrListFiles;
                                JSONObject jSONObject;
                                InterfaceC21708019ql interfaceC21708019ql = c21706119qS;
                                final C21702819pv c21702819pv3 = LibraryLoader.LJIILL;
                                final boolean z7 = z3;
                                final C21706119qS c21706119qS2 = (C21706119qS) interfaceC21708019ql;
                                c21706119qS2.getClass();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("TTWebContext onLoad callback type ");
                                sb2.append(c21702819pv3.c.getName());
                                sb2.append(" md5 ");
                                sb2.append(c21702819pv3.b);
                                sb2.append(" hasError ");
                                sb2.append(z7);
                                C21704119q8.LIZLLL(StringBuilderCache.release(sb2));
                                boolean zLIZIZ = C439990H7a.LIZIZ(c21706119qS2.LIZIZ.LIZ);
                                if (c21702819pv3.LJIIIZ()) {
                                    str2 = c21702819pv3.a;
                                } else {
                                    str2 = "0620010001";
                                }
                                EventStatistics.LJ(EventType.WEBVIEW_TYPE, c21702819pv3.c.getName());
                                EventStatistics.LJ(EventType.LOADED_SO_VERSION, str2);
                                EventStatistics.LJ(EventType.LOADED_SO_VERSION_EX, str2);
                                if (c21702819pv3.LJIIIZ()) {
                                    String str3 = c21702819pv3.a;
                                    SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
                                    sdkSharedPrefs.getClass();
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("effect_begin_time_");
                                    sb3.append(str3);
                                    String strRelease = StringBuilderCache.release(sb3);
                                    long j = sdkSharedPrefs.LIZIZ.getLong(strRelease, 0L);
                                    sdkSharedPrefs.LIZIZ.edit().remove(strRelease).apply();
                                    if (j != 0) {
                                        long jCurrentTimeMillis2 = (System.currentTimeMillis() - j) / 1000;
                                        if (jCurrentTimeMillis2 > 0) {
                                            EventStatistics.LJ(EventType.EFFECT_DURATION, Long.valueOf(jCurrentTimeMillis2));
                                            JSONObject jSONObject2 = CoreLifeCycle.LIZ;
                                            Bundle bundle2 = C21702319pq.LIZIZ;
                                            JSONObject jSONObject3 = new JSONObject();
                                            for (String str4 : bundle2.keySet()) {
                                                try {
                                                    jSONObject3.put(str4, JSONObject.wrap(bundle2.get(str4)));
                                                } catch (JSONException e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.CoreLifeCycle", "getLoadEvent", "org/json/JSONException", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                }
                                            }
                                            try {
                                                jSONObject3.put("version", LibraryLoader.LJIILL.a);
                                            } catch (JSONException e2) {
                                                CatcherTrace.reportThrowable(e2, "c.b.ly.we.uti.CoreLifeCycle", "getLoadEvent", "org/json/JSONException", ProfileManager.VERSION);
                                            }
                                            try {
                                                jSONObject = new JSONObject(TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("NewVersionPrepareData", ""));
                                            } catch (JSONException e3) {
                                                CatcherTrace.reportThrowable(e3, "c.b.ly.we.in.SdkSharedPrefs", "getPreparePerfJsonObject", "org/json/JSONException", ProfileManager.VERSION);
                                                jSONObject = null;
                                            }
                                            JSONObject jSONObjectLIZ = C435640Gvv.LIZ(jSONObject3, jSONObject);
                                            HashMap map = new HashMap();
                                            map.put("duration", Long.valueOf(jCurrentTimeMillis2));
                                            Iterator<String> itKeys = jSONObjectLIZ.keys();
                                            while (itKeys.hasNext()) {
                                                String next = itKeys.next();
                                                try {
                                                    map.put(next, jSONObjectLIZ.get(next));
                                                } catch (JSONException e4) {
                                                    CatcherTrace.reportThrowable(e4, "c.b.ly.we.in.TTWebContext$9", "olo", "org/json/JSONException", ProfileManager.VERSION);
                                                }
                                            }
                                            EventStatistics.LIZLLL("ttwebview_sdk_effectiveness", map, new HashMap());
                                        }
                                    }
                                }
                                C21700119pU.LIZ(LoadEventType.OnLoad_Success);
                                String strLJII = Setting.LIZLLL().LJII("sdk_download_url");
                                if (TextUtils.isEmpty(strLJII)) {
                                    zLIZLLL = false;
                                } else {
                                    zLIZLLL = C21700719pa.LIZLLL(strLJII);
                                }
                                EventStatistics.LJI(EventType.LOAD_RESULT, str2, zLIZLLL);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("[Load] Load ttwebview finish. loadso: ");
                                sb4.append(str2);
                                sb4.append(" isMainProcess ");
                                sb4.append(zLIZIZ);
                                C21704019q7.LIZLLL(StringBuilderCache.release(sb4));
                                String string = TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("prevSo", "");
                                if (!c21702819pv3.LJIIIZ() || !str2.equals(string)) {
                                    C1281280jL1.LIZ().LIZ.storeInt("count_renderer_unable_to_start", 0);
                                }
                                C21702119po.LIZ(str2);
                                SdkSharedPrefs sdkSharedPrefs2 = C21702119po.LIZIZ;
                                String string2 = sdkSharedPrefs2.LIZIZ.getString("prevSo", "");
                                if (Objects.equals(string2, "")) {
                                    string2 = "0";
                                }
                                HashMap map2 = new HashMap();
                                map2.put("upto_so", Setting.LIZLLL().LJIIIIZZ("sdk_upto_so_versioncode", "0620010001"));
                                map2.put("prepare", C21702119po.LIZIZ());
                                map2.put(TrackLoadSettingsAtom.TYPE, C21702119po.LIZ.get().getEventName());
                                String string3 = sdkSharedPrefs2.LIZIZ.getString("settingError", "");
                                if (Objects.equals(string3, "")) {
                                    string3 = EventType.SETTING_SUCCESS.getEventName();
                                }
                                map2.put("setting", string3);
                                map2.put("prev_so", string2);
                                if (!Objects.equals(str2, string2)) {
                                    sdkSharedPrefs2.LIZIZ.edit().putString("prevSo", str2).apply();
                                }
                                if (sdkSharedPrefs2.LIZIZ.getBoolean("has_changed_last_modified", false)) {
                                    map2.put("has_changed_last_modified", Boolean.TRUE);
                                }
                                C21703219pz c21703219pz = C21703219pz.LJ;
                                synchronized (c21703219pz) {
                                    if (c21703219pz.LIZ != 0 || c21703219pz.LIZIZ != 0 || c21703219pz.LIZJ != 0 || c21703219pz.LIZLLL) {
                                        HashMap map3 = new HashMap();
                                        map3.put("loadUrl", Integer.valueOf(c21703219pz.LIZ));
                                        map3.put("onPageStarted", Integer.valueOf(c21703219pz.LIZIZ));
                                        map3.put("onPageFinished", Integer.valueOf(c21703219pz.LIZJ));
                                        map3.putAll(map2);
                                        EventStatistics.LIZLLL("ttwebview_pv", map3, new HashMap());
                                        c21703219pz.LIZ = 0;
                                        c21703219pz.LIZIZ = 0;
                                        c21703219pz.LIZJ = 0;
                                        c21703219pz.LIZLLL = false;
                                    }
                                }
                                if (zLIZIZ) {
                                    if (Setting.LIZLLL().LIZJ("sdk_enable_delete_expired_dex_file", true)) {
                                        String str5 = c21702819pv3.b;
                                        if (!TextUtils.isEmpty(str5)) {
                                            File file = new File(TTWebContext.getInstance().LIZ.getDir("dex", 0).getAbsolutePath());
                                            if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                                                for (File file2 : fileArrListFiles) {
                                                    if (!file2.getName().contains(str5)) {
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c21706119qS2.LIZIZ.getClass();
                                    if (!TTWebContext.LJJIJL && (TTWebContext.LJJIIJ == TTWebSdk.LoadPolicy.builtin_and_online || TTWebContext.LJJIIJ == TTWebSdk.LoadPolicy.online_only)) {
                                        if (TTWebContext.LJJJJI.get()) {
                                            Setting.LIZLLL().LJIIIZ();
                                        } else {
                                            String strLJIIIIZZ = Setting.LIZLLL().LJIIIIZZ("sdk_upto_so_versioncode", "0620010001");
                                            Setting settingLIZLLL = Setting.LIZLLL();
                                            settingLIZLLL.getClass();
                                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                                            SdkSharedPrefs sdkSharedPrefs3 = Setting.LJIILL;
                                            long j2 = sdkSharedPrefs3.LIZIZ.getLong("last_update_time", 0L);
                                            if (j2 > 0) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (jCurrentTimeMillis3 - j2 > TimeUnit.HOURS.toMillis(settingLIZLLL.LJ(24, "sdk_config_update_interval_hours"))) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            boolean z8 = sdkSharedPrefs3.LIZIZ.getBoolean("json_config_retry_flag", false);
                                            if (jCurrentTimeMillis3 - sdkSharedPrefs3.LIZIZ.getLong("last_crash_time", 0L) < Setting.LJIJJ) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            if (!z4) {
                                                C21704019q7.LIZLLL("[Settings] Local config does not exist, need to update.");
                                                settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_NO_CONFIG);
                                            } else if (z8) {
                                                C21704019q7.LIZLLL("[Settings] Retry flag is set, need to update.");
                                                settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_RETRY);
                                            } else if (z5) {
                                                C21704019q7.LIZLLL("[Settings] Long time no update (more than 7 days), need to update.");
                                                settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_LONG_TIME);
                                            } else if (z6) {
                                                C21704019q7.LIZLLL("[Settings] Recent crash detected (within 1 day), need to update.");
                                                settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_CRASH);
                                            } else if (!str2.equals(strLJIIIIZZ)) {
                                                C21704019q7.LIZLLL("[Settings] Start to prepare so without settings request.");
                                                Setting.LIZLLL().LJIILIIL(5000L);
                                            } else {
                                                C21704019q7.LIZLLL("[Settings] No need for settings request and preparing so.");
                                            }
                                            C21704019q7.LIZLLL("[Settings] shouldUpdateConfig is true. Start to request settings.");
                                            Setting.LIZLLL().LJIIIZ();
                                        }
                                    } else {
                                        C21704019q7.LIZLLL("[Settings] Settings is not initialized by host.");
                                    }
                                    c21706119qS2.LIZIZ.getSdkSharedPrefs().LJIIZILJ(str2, c21702819pv3.b, c21706119qS2.LIZ.d);
                                    String strLJII2 = Setting.LIZLLL().LJII("sdk_upto_so_versioncode");
                                    if (!strLJII2.equals(str2)) {
                                        EventStatistics.LJI(EventType.SO_UPDATE_FAILED, strLJII2, zLIZLLL);
                                    } else {
                                        SharedPreferences sharedPreferences = c21706119qS2.LIZIZ.getSdkSharedPrefs().LIZIZ;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("so_update_status");
                                        sb5.append(strLJII2);
                                        if (sharedPreferences.getBoolean(StringBuilderCache.release(sb5), false)) {
                                            EventStatistics.LJI(EventType.SO_UPDATE_SUCCESS, strLJII2, zLIZLLL);
                                        }
                                    }
                                    TTWebContext.LJIL(5000L, new Runnable() { // from class: X.19pX
                                        public CallbackRunnable _d_p;

                                        /* JADX WARN: Removed duplicated region for block: B:38:0x0148  */
                                        /* JADX WARN: Removed duplicated region for block: B:39:0x014d  */
                                        /* JADX WARN: Removed duplicated region for block: B:41:0x0151  */
                                        /* JADX WARN: Removed duplicated region for block: B:53:0x01ba  */
                                        @Override // java.lang.Runnable
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                            To view partially-correct add '--show-bad-code' argument
                                        */
                                        public final void run() {
                                            /*
                                                Method dump skipped, instructions count: 567
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21700419pX.run():void");
                                        }
                                    });
                                }
                                C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => onLoad end");
                            }
                        });
                        EventStatistics.LJ(EventType.LOAD_TRACE_EVENT_CALLBACK, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => doCrossProcessInitialization End");
                        throw th;
                    }
                    try {
                        C21704019q7.LIZJ("[Load] doCrossProcessInitialization error:", th);
                        C21702819pv c21702819pv3 = LJIILL;
                        c21702819pv3.LJIILIIL();
                        TTWebContext.LJIIIZ().LIZIZ = CameraPositionSearchWaitTime.DEFAULT;
                        if (c21702819pv3.LJIIIIZZ() && !LJJ()) {
                            throw new RuntimeException("Create system provider error.");
                        }
                        c21702819pv3.LJIIJJI();
                        TTWebContext.LJJ(new Runnable() { // from class: X.19pi
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                String str2;
                                boolean zLIZLLL;
                                boolean z4;
                                boolean z5;
                                boolean z6;
                                File[] fileArrListFiles;
                                JSONObject jSONObject;
                                InterfaceC21708019ql interfaceC21708019ql = c21706119qS;
                                final C21702819pv c21702819pv32 = LibraryLoader.LJIILL;
                                final boolean z7 = z3;
                                final C21706119qS c21706119qS2 = (C21706119qS) interfaceC21708019ql;
                                c21706119qS2.getClass();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("TTWebContext onLoad callback type ");
                                sb2.append(c21702819pv32.c.getName());
                                sb2.append(" md5 ");
                                sb2.append(c21702819pv32.b);
                                sb2.append(" hasError ");
                                sb2.append(z7);
                                C21704119q8.LIZLLL(StringBuilderCache.release(sb2));
                                boolean zLIZIZ = C439990H7a.LIZIZ(c21706119qS2.LIZIZ.LIZ);
                                if (c21702819pv32.LJIIIZ()) {
                                    str2 = c21702819pv32.a;
                                } else {
                                    str2 = "0620010001";
                                }
                                EventStatistics.LJ(EventType.WEBVIEW_TYPE, c21702819pv32.c.getName());
                                EventStatistics.LJ(EventType.LOADED_SO_VERSION, str2);
                                EventStatistics.LJ(EventType.LOADED_SO_VERSION_EX, str2);
                                if (c21702819pv32.LJIIIZ()) {
                                    String str3 = c21702819pv32.a;
                                    SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
                                    sdkSharedPrefs.getClass();
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("effect_begin_time_");
                                    sb3.append(str3);
                                    String strRelease = StringBuilderCache.release(sb3);
                                    long j = sdkSharedPrefs.LIZIZ.getLong(strRelease, 0L);
                                    sdkSharedPrefs.LIZIZ.edit().remove(strRelease).apply();
                                    if (j != 0) {
                                        long jCurrentTimeMillis2 = (System.currentTimeMillis() - j) / 1000;
                                        if (jCurrentTimeMillis2 > 0) {
                                            EventStatistics.LJ(EventType.EFFECT_DURATION, Long.valueOf(jCurrentTimeMillis2));
                                            JSONObject jSONObject2 = CoreLifeCycle.LIZ;
                                            Bundle bundle2 = C21702319pq.LIZIZ;
                                            JSONObject jSONObject3 = new JSONObject();
                                            for (String str4 : bundle2.keySet()) {
                                                try {
                                                    jSONObject3.put(str4, JSONObject.wrap(bundle2.get(str4)));
                                                } catch (JSONException e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.CoreLifeCycle", "getLoadEvent", "org/json/JSONException", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                }
                                            }
                                            try {
                                                jSONObject3.put("version", LibraryLoader.LJIILL.a);
                                            } catch (JSONException e2) {
                                                CatcherTrace.reportThrowable(e2, "c.b.ly.we.uti.CoreLifeCycle", "getLoadEvent", "org/json/JSONException", ProfileManager.VERSION);
                                            }
                                            try {
                                                jSONObject = new JSONObject(TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("NewVersionPrepareData", ""));
                                            } catch (JSONException e3) {
                                                CatcherTrace.reportThrowable(e3, "c.b.ly.we.in.SdkSharedPrefs", "getPreparePerfJsonObject", "org/json/JSONException", ProfileManager.VERSION);
                                                jSONObject = null;
                                            }
                                            JSONObject jSONObjectLIZ = C435640Gvv.LIZ(jSONObject3, jSONObject);
                                            HashMap map = new HashMap();
                                            map.put("duration", Long.valueOf(jCurrentTimeMillis2));
                                            Iterator<String> itKeys = jSONObjectLIZ.keys();
                                            while (itKeys.hasNext()) {
                                                String next = itKeys.next();
                                                try {
                                                    map.put(next, jSONObjectLIZ.get(next));
                                                } catch (JSONException e4) {
                                                    CatcherTrace.reportThrowable(e4, "c.b.ly.we.in.TTWebContext$9", "olo", "org/json/JSONException", ProfileManager.VERSION);
                                                }
                                            }
                                            EventStatistics.LIZLLL("ttwebview_sdk_effectiveness", map, new HashMap());
                                        }
                                    }
                                }
                                C21700119pU.LIZ(LoadEventType.OnLoad_Success);
                                String strLJII = Setting.LIZLLL().LJII("sdk_download_url");
                                if (TextUtils.isEmpty(strLJII)) {
                                    zLIZLLL = false;
                                } else {
                                    zLIZLLL = C21700719pa.LIZLLL(strLJII);
                                }
                                EventStatistics.LJI(EventType.LOAD_RESULT, str2, zLIZLLL);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("[Load] Load ttwebview finish. loadso: ");
                                sb4.append(str2);
                                sb4.append(" isMainProcess ");
                                sb4.append(zLIZIZ);
                                C21704019q7.LIZLLL(StringBuilderCache.release(sb4));
                                String string = TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("prevSo", "");
                                if (!c21702819pv32.LJIIIZ() || !str2.equals(string)) {
                                    C1281280jL1.LIZ().LIZ.storeInt("count_renderer_unable_to_start", 0);
                                }
                                C21702119po.LIZ(str2);
                                SdkSharedPrefs sdkSharedPrefs2 = C21702119po.LIZIZ;
                                String string2 = sdkSharedPrefs2.LIZIZ.getString("prevSo", "");
                                if (Objects.equals(string2, "")) {
                                    string2 = "0";
                                }
                                HashMap map2 = new HashMap();
                                map2.put("upto_so", Setting.LIZLLL().LJIIIIZZ("sdk_upto_so_versioncode", "0620010001"));
                                map2.put("prepare", C21702119po.LIZIZ());
                                map2.put(TrackLoadSettingsAtom.TYPE, C21702119po.LIZ.get().getEventName());
                                String string3 = sdkSharedPrefs2.LIZIZ.getString("settingError", "");
                                if (Objects.equals(string3, "")) {
                                    string3 = EventType.SETTING_SUCCESS.getEventName();
                                }
                                map2.put("setting", string3);
                                map2.put("prev_so", string2);
                                if (!Objects.equals(str2, string2)) {
                                    sdkSharedPrefs2.LIZIZ.edit().putString("prevSo", str2).apply();
                                }
                                if (sdkSharedPrefs2.LIZIZ.getBoolean("has_changed_last_modified", false)) {
                                    map2.put("has_changed_last_modified", Boolean.TRUE);
                                }
                                C21703219pz c21703219pz = C21703219pz.LJ;
                                synchronized (c21703219pz) {
                                    if (c21703219pz.LIZ != 0 || c21703219pz.LIZIZ != 0 || c21703219pz.LIZJ != 0 || c21703219pz.LIZLLL) {
                                        HashMap map3 = new HashMap();
                                        map3.put("loadUrl", Integer.valueOf(c21703219pz.LIZ));
                                        map3.put("onPageStarted", Integer.valueOf(c21703219pz.LIZIZ));
                                        map3.put("onPageFinished", Integer.valueOf(c21703219pz.LIZJ));
                                        map3.putAll(map2);
                                        EventStatistics.LIZLLL("ttwebview_pv", map3, new HashMap());
                                        c21703219pz.LIZ = 0;
                                        c21703219pz.LIZIZ = 0;
                                        c21703219pz.LIZJ = 0;
                                        c21703219pz.LIZLLL = false;
                                    }
                                }
                                if (zLIZIZ) {
                                    if (Setting.LIZLLL().LIZJ("sdk_enable_delete_expired_dex_file", true)) {
                                        String str5 = c21702819pv32.b;
                                        if (!TextUtils.isEmpty(str5)) {
                                            File file = new File(TTWebContext.getInstance().LIZ.getDir("dex", 0).getAbsolutePath());
                                            if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                                                for (File file2 : fileArrListFiles) {
                                                    if (!file2.getName().contains(str5)) {
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c21706119qS2.LIZIZ.getClass();
                                    if (!TTWebContext.LJJIJL && (TTWebContext.LJJIIJ == TTWebSdk.LoadPolicy.builtin_and_online || TTWebContext.LJJIIJ == TTWebSdk.LoadPolicy.online_only)) {
                                        if (TTWebContext.LJJJJI.get()) {
                                            Setting.LIZLLL().LJIIIZ();
                                        } else {
                                            String strLJIIIIZZ = Setting.LIZLLL().LJIIIIZZ("sdk_upto_so_versioncode", "0620010001");
                                            Setting settingLIZLLL = Setting.LIZLLL();
                                            settingLIZLLL.getClass();
                                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                                            SdkSharedPrefs sdkSharedPrefs3 = Setting.LJIILL;
                                            long j2 = sdkSharedPrefs3.LIZIZ.getLong("last_update_time", 0L);
                                            if (j2 > 0) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (jCurrentTimeMillis3 - j2 > TimeUnit.HOURS.toMillis(settingLIZLLL.LJ(24, "sdk_config_update_interval_hours"))) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            boolean z8 = sdkSharedPrefs3.LIZIZ.getBoolean("json_config_retry_flag", false);
                                            if (jCurrentTimeMillis3 - sdkSharedPrefs3.LIZIZ.getLong("last_crash_time", 0L) < Setting.LJIJJ) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            if (!z4) {
                                                C21704019q7.LIZLLL("[Settings] Local config does not exist, need to update.");
                                                settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_NO_CONFIG);
                                            } else if (z8) {
                                                C21704019q7.LIZLLL("[Settings] Retry flag is set, need to update.");
                                                settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_RETRY);
                                            } else if (z5) {
                                                C21704019q7.LIZLLL("[Settings] Long time no update (more than 7 days), need to update.");
                                                settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_LONG_TIME);
                                            } else if (z6) {
                                                C21704019q7.LIZLLL("[Settings] Recent crash detected (within 1 day), need to update.");
                                                settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_CRASH);
                                            } else if (!str2.equals(strLJIIIIZZ)) {
                                                C21704019q7.LIZLLL("[Settings] Start to prepare so without settings request.");
                                                Setting.LIZLLL().LJIILIIL(5000L);
                                            } else {
                                                C21704019q7.LIZLLL("[Settings] No need for settings request and preparing so.");
                                            }
                                            C21704019q7.LIZLLL("[Settings] shouldUpdateConfig is true. Start to request settings.");
                                            Setting.LIZLLL().LJIIIZ();
                                        }
                                    } else {
                                        C21704019q7.LIZLLL("[Settings] Settings is not initialized by host.");
                                    }
                                    c21706119qS2.LIZIZ.getSdkSharedPrefs().LJIIZILJ(str2, c21702819pv32.b, c21706119qS2.LIZ.d);
                                    String strLJII2 = Setting.LIZLLL().LJII("sdk_upto_so_versioncode");
                                    if (!strLJII2.equals(str2)) {
                                        EventStatistics.LJI(EventType.SO_UPDATE_FAILED, strLJII2, zLIZLLL);
                                    } else {
                                        SharedPreferences sharedPreferences = c21706119qS2.LIZIZ.getSdkSharedPrefs().LIZIZ;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("so_update_status");
                                        sb5.append(strLJII2);
                                        if (sharedPreferences.getBoolean(StringBuilderCache.release(sb5), false)) {
                                            EventStatistics.LJI(EventType.SO_UPDATE_SUCCESS, strLJII2, zLIZLLL);
                                        }
                                    }
                                    TTWebContext.LJIL(5000L, new Runnable() { // from class: X.19pX
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            /*
                                                Method dump skipped, instructions count: 567
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21700419pX.run():void");
                                        }
                                    });
                                }
                                C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => onLoad end");
                            }
                        });
                        EventStatistics.LJ(EventType.LOAD_TRACE_EVENT_CALLBACK, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => doCrossProcessInitialization End");
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        LJIILL.LJIILIIL();
                        TTWebContext.LJIIIZ().LIZIZ = CameraPositionSearchWaitTime.DEFAULT;
                        c21702819pv = LJIILL;
                        if (!c21702819pv.LJIIIIZZ()) {
                        }
                        c21702819pv.LJIIJJI();
                        TTWebContext.LJJ(new Runnable() { // from class: X.19pi
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                String str2;
                                boolean zLIZLLL;
                                boolean z4;
                                boolean z5;
                                boolean z6;
                                File[] fileArrListFiles;
                                JSONObject jSONObject;
                                InterfaceC21708019ql interfaceC21708019ql = c21706119qS;
                                final C21702819pv c21702819pv32 = LibraryLoader.LJIILL;
                                final boolean z7 = z3;
                                final C21706119qS c21706119qS2 = (C21706119qS) interfaceC21708019ql;
                                c21706119qS2.getClass();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("TTWebContext onLoad callback type ");
                                sb2.append(c21702819pv32.c.getName());
                                sb2.append(" md5 ");
                                sb2.append(c21702819pv32.b);
                                sb2.append(" hasError ");
                                sb2.append(z7);
                                C21704119q8.LIZLLL(StringBuilderCache.release(sb2));
                                boolean zLIZIZ = C439990H7a.LIZIZ(c21706119qS2.LIZIZ.LIZ);
                                if (c21702819pv32.LJIIIZ()) {
                                    str2 = c21702819pv32.a;
                                } else {
                                    str2 = "0620010001";
                                }
                                EventStatistics.LJ(EventType.WEBVIEW_TYPE, c21702819pv32.c.getName());
                                EventStatistics.LJ(EventType.LOADED_SO_VERSION, str2);
                                EventStatistics.LJ(EventType.LOADED_SO_VERSION_EX, str2);
                                if (c21702819pv32.LJIIIZ()) {
                                    String str3 = c21702819pv32.a;
                                    SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
                                    sdkSharedPrefs.getClass();
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("effect_begin_time_");
                                    sb3.append(str3);
                                    String strRelease = StringBuilderCache.release(sb3);
                                    long j = sdkSharedPrefs.LIZIZ.getLong(strRelease, 0L);
                                    sdkSharedPrefs.LIZIZ.edit().remove(strRelease).apply();
                                    if (j != 0) {
                                        long jCurrentTimeMillis2 = (System.currentTimeMillis() - j) / 1000;
                                        if (jCurrentTimeMillis2 > 0) {
                                            EventStatistics.LJ(EventType.EFFECT_DURATION, Long.valueOf(jCurrentTimeMillis2));
                                            JSONObject jSONObject2 = CoreLifeCycle.LIZ;
                                            Bundle bundle2 = C21702319pq.LIZIZ;
                                            JSONObject jSONObject3 = new JSONObject();
                                            for (String str4 : bundle2.keySet()) {
                                                try {
                                                    jSONObject3.put(str4, JSONObject.wrap(bundle2.get(str4)));
                                                } catch (JSONException e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.CoreLifeCycle", "getLoadEvent", "org/json/JSONException", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                }
                                            }
                                            try {
                                                jSONObject3.put("version", LibraryLoader.LJIILL.a);
                                            } catch (JSONException e2) {
                                                CatcherTrace.reportThrowable(e2, "c.b.ly.we.uti.CoreLifeCycle", "getLoadEvent", "org/json/JSONException", ProfileManager.VERSION);
                                            }
                                            try {
                                                jSONObject = new JSONObject(TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("NewVersionPrepareData", ""));
                                            } catch (JSONException e3) {
                                                CatcherTrace.reportThrowable(e3, "c.b.ly.we.in.SdkSharedPrefs", "getPreparePerfJsonObject", "org/json/JSONException", ProfileManager.VERSION);
                                                jSONObject = null;
                                            }
                                            JSONObject jSONObjectLIZ = C435640Gvv.LIZ(jSONObject3, jSONObject);
                                            HashMap map = new HashMap();
                                            map.put("duration", Long.valueOf(jCurrentTimeMillis2));
                                            Iterator<String> itKeys = jSONObjectLIZ.keys();
                                            while (itKeys.hasNext()) {
                                                String next = itKeys.next();
                                                try {
                                                    map.put(next, jSONObjectLIZ.get(next));
                                                } catch (JSONException e4) {
                                                    CatcherTrace.reportThrowable(e4, "c.b.ly.we.in.TTWebContext$9", "olo", "org/json/JSONException", ProfileManager.VERSION);
                                                }
                                            }
                                            EventStatistics.LIZLLL("ttwebview_sdk_effectiveness", map, new HashMap());
                                        }
                                    }
                                }
                                C21700119pU.LIZ(LoadEventType.OnLoad_Success);
                                String strLJII = Setting.LIZLLL().LJII("sdk_download_url");
                                if (TextUtils.isEmpty(strLJII)) {
                                    zLIZLLL = false;
                                } else {
                                    zLIZLLL = C21700719pa.LIZLLL(strLJII);
                                }
                                EventStatistics.LJI(EventType.LOAD_RESULT, str2, zLIZLLL);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("[Load] Load ttwebview finish. loadso: ");
                                sb4.append(str2);
                                sb4.append(" isMainProcess ");
                                sb4.append(zLIZIZ);
                                C21704019q7.LIZLLL(StringBuilderCache.release(sb4));
                                String string = TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("prevSo", "");
                                if (!c21702819pv32.LJIIIZ() || !str2.equals(string)) {
                                    C1281280jL1.LIZ().LIZ.storeInt("count_renderer_unable_to_start", 0);
                                }
                                C21702119po.LIZ(str2);
                                SdkSharedPrefs sdkSharedPrefs2 = C21702119po.LIZIZ;
                                String string2 = sdkSharedPrefs2.LIZIZ.getString("prevSo", "");
                                if (Objects.equals(string2, "")) {
                                    string2 = "0";
                                }
                                HashMap map2 = new HashMap();
                                map2.put("upto_so", Setting.LIZLLL().LJIIIIZZ("sdk_upto_so_versioncode", "0620010001"));
                                map2.put("prepare", C21702119po.LIZIZ());
                                map2.put(TrackLoadSettingsAtom.TYPE, C21702119po.LIZ.get().getEventName());
                                String string3 = sdkSharedPrefs2.LIZIZ.getString("settingError", "");
                                if (Objects.equals(string3, "")) {
                                    string3 = EventType.SETTING_SUCCESS.getEventName();
                                }
                                map2.put("setting", string3);
                                map2.put("prev_so", string2);
                                if (!Objects.equals(str2, string2)) {
                                    sdkSharedPrefs2.LIZIZ.edit().putString("prevSo", str2).apply();
                                }
                                if (sdkSharedPrefs2.LIZIZ.getBoolean("has_changed_last_modified", false)) {
                                    map2.put("has_changed_last_modified", Boolean.TRUE);
                                }
                                C21703219pz c21703219pz = C21703219pz.LJ;
                                synchronized (c21703219pz) {
                                    if (c21703219pz.LIZ != 0 || c21703219pz.LIZIZ != 0 || c21703219pz.LIZJ != 0 || c21703219pz.LIZLLL) {
                                        HashMap map3 = new HashMap();
                                        map3.put("loadUrl", Integer.valueOf(c21703219pz.LIZ));
                                        map3.put("onPageStarted", Integer.valueOf(c21703219pz.LIZIZ));
                                        map3.put("onPageFinished", Integer.valueOf(c21703219pz.LIZJ));
                                        map3.putAll(map2);
                                        EventStatistics.LIZLLL("ttwebview_pv", map3, new HashMap());
                                        c21703219pz.LIZ = 0;
                                        c21703219pz.LIZIZ = 0;
                                        c21703219pz.LIZJ = 0;
                                        c21703219pz.LIZLLL = false;
                                    }
                                }
                                if (zLIZIZ) {
                                    if (Setting.LIZLLL().LIZJ("sdk_enable_delete_expired_dex_file", true)) {
                                        String str5 = c21702819pv32.b;
                                        if (!TextUtils.isEmpty(str5)) {
                                            File file = new File(TTWebContext.getInstance().LIZ.getDir("dex", 0).getAbsolutePath());
                                            if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                                                for (File file2 : fileArrListFiles) {
                                                    if (!file2.getName().contains(str5)) {
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c21706119qS2.LIZIZ.getClass();
                                    if (!TTWebContext.LJJIJL && (TTWebContext.LJJIIJ == TTWebSdk.LoadPolicy.builtin_and_online || TTWebContext.LJJIIJ == TTWebSdk.LoadPolicy.online_only)) {
                                        if (TTWebContext.LJJJJI.get()) {
                                            Setting.LIZLLL().LJIIIZ();
                                        } else {
                                            String strLJIIIIZZ = Setting.LIZLLL().LJIIIIZZ("sdk_upto_so_versioncode", "0620010001");
                                            Setting settingLIZLLL = Setting.LIZLLL();
                                            settingLIZLLL.getClass();
                                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                                            SdkSharedPrefs sdkSharedPrefs3 = Setting.LJIILL;
                                            long j2 = sdkSharedPrefs3.LIZIZ.getLong("last_update_time", 0L);
                                            if (j2 > 0) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (jCurrentTimeMillis3 - j2 > TimeUnit.HOURS.toMillis(settingLIZLLL.LJ(24, "sdk_config_update_interval_hours"))) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            boolean z8 = sdkSharedPrefs3.LIZIZ.getBoolean("json_config_retry_flag", false);
                                            if (jCurrentTimeMillis3 - sdkSharedPrefs3.LIZIZ.getLong("last_crash_time", 0L) < Setting.LJIJJ) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            if (!z4) {
                                                C21704019q7.LIZLLL("[Settings] Local config does not exist, need to update.");
                                                settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_NO_CONFIG);
                                            } else if (z8) {
                                                C21704019q7.LIZLLL("[Settings] Retry flag is set, need to update.");
                                                settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_RETRY);
                                            } else if (z5) {
                                                C21704019q7.LIZLLL("[Settings] Long time no update (more than 7 days), need to update.");
                                                settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_LONG_TIME);
                                            } else if (z6) {
                                                C21704019q7.LIZLLL("[Settings] Recent crash detected (within 1 day), need to update.");
                                                settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_CRASH);
                                            } else if (!str2.equals(strLJIIIIZZ)) {
                                                C21704019q7.LIZLLL("[Settings] Start to prepare so without settings request.");
                                                Setting.LIZLLL().LJIILIIL(5000L);
                                            } else {
                                                C21704019q7.LIZLLL("[Settings] No need for settings request and preparing so.");
                                            }
                                            C21704019q7.LIZLLL("[Settings] shouldUpdateConfig is true. Start to request settings.");
                                            Setting.LIZLLL().LJIIIZ();
                                        }
                                    } else {
                                        C21704019q7.LIZLLL("[Settings] Settings is not initialized by host.");
                                    }
                                    c21706119qS2.LIZIZ.getSdkSharedPrefs().LJIIZILJ(str2, c21702819pv32.b, c21706119qS2.LIZ.d);
                                    String strLJII2 = Setting.LIZLLL().LJII("sdk_upto_so_versioncode");
                                    if (!strLJII2.equals(str2)) {
                                        EventStatistics.LJI(EventType.SO_UPDATE_FAILED, strLJII2, zLIZLLL);
                                    } else {
                                        SharedPreferences sharedPreferences = c21706119qS2.LIZIZ.getSdkSharedPrefs().LIZIZ;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("so_update_status");
                                        sb5.append(strLJII2);
                                        if (sharedPreferences.getBoolean(StringBuilderCache.release(sb5), false)) {
                                            EventStatistics.LJI(EventType.SO_UPDATE_SUCCESS, strLJII2, zLIZLLL);
                                        }
                                    }
                                    TTWebContext.LJIL(5000L, new Runnable() { // from class: X.19pX
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            /*
                                                Method dump skipped, instructions count: 567
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21700419pX.run():void");
                                        }
                                    });
                                }
                                C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => onLoad end");
                            }
                        });
                        EventStatistics.LJ(EventType.LOAD_TRACE_EVENT_CALLBACK, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => doCrossProcessInitialization End");
                        throw th;
                    }
                }
            } else {
                if (LJIILLIIL(loadInfo)) {
                    EventStatistics.LJ(EventType.LOAD_TRACE_EVENT_CREATE_PROVIDER, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    C21702319pq.LIZLLL();
                    String str2 = loadInfo.b;
                    if (LJIIJJI(loadInfo)) {
                        EventStatistics.LJ(EventType.LOAD_TRACE_EVENT_SYNC_PROCESS, Long.valueOf(System.currentTimeMillis() - C21702319pq.LJFF));
                    } else {
                        C21704119q8.LIZIZ("Sync process state failed.");
                        EventStatistics.LJ(EventType.LOAD_ERROR_SYNC_PROCESS, null);
                    }
                    jCurrentTimeMillis = System.currentTimeMillis();
                    C21702819pv c21702819pv4 = LJIILL;
                    c21702819pv4.LJIILL(loadInfo);
                    if ((!loadInfo.LJII()) && c21702819pv4.LJIIIZ()) {
                        C21700119pU.LIZ(LoadEventType.DoCrossProcessInitialization_load_ttwebview);
                        if (!str2.equals(loadInfo.b)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C21702319pq.LJI();
                        if (LIZIZ() || ((z && !loadInfo.LIZJ(new C21701219pf(LoadEventType.Default_Type))) || !LIZLLL(loadInfo))) {
                            z2 = true;
                            EventType eventType = EventType.LOAD_SYNC_SO_VERSION_ERROR;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(loadInfo.a);
                            sb2.append(':');
                            sb2.append(c21702819pv4.a);
                            EventStatistics.LJ(eventType, StringBuilderCache.release(sb2));
                        }
                        z3 = z2;
                        if (z3) {
                        }
                    }
                }
                c21702819pv2 = LJIILL;
                if (!c21702819pv2.LJIIIIZZ() && !LJJ()) {
                    throw new RuntimeException("Create system provider error.");
                }
                c21702819pv2.LJIIJJI();
                TTWebContext.LJJ(new Runnable() { // from class: X.19pi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        String str22;
                        boolean zLIZLLL;
                        boolean z4;
                        boolean z5;
                        boolean z6;
                        File[] fileArrListFiles;
                        JSONObject jSONObject;
                        InterfaceC21708019ql interfaceC21708019ql = c21706119qS;
                        final C21702819pv c21702819pv32 = LibraryLoader.LJIILL;
                        final boolean z7 = z3;
                        final C21706119qS c21706119qS2 = (C21706119qS) interfaceC21708019ql;
                        c21706119qS2.getClass();
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("TTWebContext onLoad callback type ");
                        sb22.append(c21702819pv32.c.getName());
                        sb22.append(" md5 ");
                        sb22.append(c21702819pv32.b);
                        sb22.append(" hasError ");
                        sb22.append(z7);
                        C21704119q8.LIZLLL(StringBuilderCache.release(sb22));
                        boolean zLIZIZ = C439990H7a.LIZIZ(c21706119qS2.LIZIZ.LIZ);
                        if (c21702819pv32.LJIIIZ()) {
                            str22 = c21702819pv32.a;
                        } else {
                            str22 = "0620010001";
                        }
                        EventStatistics.LJ(EventType.WEBVIEW_TYPE, c21702819pv32.c.getName());
                        EventStatistics.LJ(EventType.LOADED_SO_VERSION, str22);
                        EventStatistics.LJ(EventType.LOADED_SO_VERSION_EX, str22);
                        if (c21702819pv32.LJIIIZ()) {
                            String str3 = c21702819pv32.a;
                            SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
                            sdkSharedPrefs.getClass();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("effect_begin_time_");
                            sb3.append(str3);
                            String strRelease = StringBuilderCache.release(sb3);
                            long j = sdkSharedPrefs.LIZIZ.getLong(strRelease, 0L);
                            sdkSharedPrefs.LIZIZ.edit().remove(strRelease).apply();
                            if (j != 0) {
                                long jCurrentTimeMillis2 = (System.currentTimeMillis() - j) / 1000;
                                if (jCurrentTimeMillis2 > 0) {
                                    EventStatistics.LJ(EventType.EFFECT_DURATION, Long.valueOf(jCurrentTimeMillis2));
                                    JSONObject jSONObject2 = CoreLifeCycle.LIZ;
                                    Bundle bundle2 = C21702319pq.LIZIZ;
                                    JSONObject jSONObject3 = new JSONObject();
                                    for (String str4 : bundle2.keySet()) {
                                        try {
                                            jSONObject3.put(str4, JSONObject.wrap(bundle2.get(str4)));
                                        } catch (JSONException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.CoreLifeCycle", "getLoadEvent", "org/json/JSONException", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        }
                                    }
                                    try {
                                        jSONObject3.put("version", LibraryLoader.LJIILL.a);
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.ly.we.uti.CoreLifeCycle", "getLoadEvent", "org/json/JSONException", ProfileManager.VERSION);
                                    }
                                    try {
                                        jSONObject = new JSONObject(TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("NewVersionPrepareData", ""));
                                    } catch (JSONException e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.ly.we.in.SdkSharedPrefs", "getPreparePerfJsonObject", "org/json/JSONException", ProfileManager.VERSION);
                                        jSONObject = null;
                                    }
                                    JSONObject jSONObjectLIZ = C435640Gvv.LIZ(jSONObject3, jSONObject);
                                    HashMap map = new HashMap();
                                    map.put("duration", Long.valueOf(jCurrentTimeMillis2));
                                    Iterator<String> itKeys = jSONObjectLIZ.keys();
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        try {
                                            map.put(next, jSONObjectLIZ.get(next));
                                        } catch (JSONException e4) {
                                            CatcherTrace.reportThrowable(e4, "c.b.ly.we.in.TTWebContext$9", "olo", "org/json/JSONException", ProfileManager.VERSION);
                                        }
                                    }
                                    EventStatistics.LIZLLL("ttwebview_sdk_effectiveness", map, new HashMap());
                                }
                            }
                        }
                        C21700119pU.LIZ(LoadEventType.OnLoad_Success);
                        String strLJII = Setting.LIZLLL().LJII("sdk_download_url");
                        if (TextUtils.isEmpty(strLJII)) {
                            zLIZLLL = false;
                        } else {
                            zLIZLLL = C21700719pa.LIZLLL(strLJII);
                        }
                        EventStatistics.LJI(EventType.LOAD_RESULT, str22, zLIZLLL);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[Load] Load ttwebview finish. loadso: ");
                        sb4.append(str22);
                        sb4.append(" isMainProcess ");
                        sb4.append(zLIZIZ);
                        C21704019q7.LIZLLL(StringBuilderCache.release(sb4));
                        String string = TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("prevSo", "");
                        if (!c21702819pv32.LJIIIZ() || !str22.equals(string)) {
                            C1281280jL1.LIZ().LIZ.storeInt("count_renderer_unable_to_start", 0);
                        }
                        C21702119po.LIZ(str22);
                        SdkSharedPrefs sdkSharedPrefs2 = C21702119po.LIZIZ;
                        String string2 = sdkSharedPrefs2.LIZIZ.getString("prevSo", "");
                        if (Objects.equals(string2, "")) {
                            string2 = "0";
                        }
                        HashMap map2 = new HashMap();
                        map2.put("upto_so", Setting.LIZLLL().LJIIIIZZ("sdk_upto_so_versioncode", "0620010001"));
                        map2.put("prepare", C21702119po.LIZIZ());
                        map2.put(TrackLoadSettingsAtom.TYPE, C21702119po.LIZ.get().getEventName());
                        String string3 = sdkSharedPrefs2.LIZIZ.getString("settingError", "");
                        if (Objects.equals(string3, "")) {
                            string3 = EventType.SETTING_SUCCESS.getEventName();
                        }
                        map2.put("setting", string3);
                        map2.put("prev_so", string2);
                        if (!Objects.equals(str22, string2)) {
                            sdkSharedPrefs2.LIZIZ.edit().putString("prevSo", str22).apply();
                        }
                        if (sdkSharedPrefs2.LIZIZ.getBoolean("has_changed_last_modified", false)) {
                            map2.put("has_changed_last_modified", Boolean.TRUE);
                        }
                        C21703219pz c21703219pz = C21703219pz.LJ;
                        synchronized (c21703219pz) {
                            if (c21703219pz.LIZ != 0 || c21703219pz.LIZIZ != 0 || c21703219pz.LIZJ != 0 || c21703219pz.LIZLLL) {
                                HashMap map3 = new HashMap();
                                map3.put("loadUrl", Integer.valueOf(c21703219pz.LIZ));
                                map3.put("onPageStarted", Integer.valueOf(c21703219pz.LIZIZ));
                                map3.put("onPageFinished", Integer.valueOf(c21703219pz.LIZJ));
                                map3.putAll(map2);
                                EventStatistics.LIZLLL("ttwebview_pv", map3, new HashMap());
                                c21703219pz.LIZ = 0;
                                c21703219pz.LIZIZ = 0;
                                c21703219pz.LIZJ = 0;
                                c21703219pz.LIZLLL = false;
                            }
                        }
                        if (zLIZIZ) {
                            if (Setting.LIZLLL().LIZJ("sdk_enable_delete_expired_dex_file", true)) {
                                String str5 = c21702819pv32.b;
                                if (!TextUtils.isEmpty(str5)) {
                                    File file = new File(TTWebContext.getInstance().LIZ.getDir("dex", 0).getAbsolutePath());
                                    if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                                        for (File file2 : fileArrListFiles) {
                                            if (!file2.getName().contains(str5)) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                            }
                                        }
                                    }
                                }
                            }
                            c21706119qS2.LIZIZ.getClass();
                            if (!TTWebContext.LJJIJL && (TTWebContext.LJJIIJ == TTWebSdk.LoadPolicy.builtin_and_online || TTWebContext.LJJIIJ == TTWebSdk.LoadPolicy.online_only)) {
                                if (TTWebContext.LJJJJI.get()) {
                                    Setting.LIZLLL().LJIIIZ();
                                } else {
                                    String strLJIIIIZZ = Setting.LIZLLL().LJIIIIZZ("sdk_upto_so_versioncode", "0620010001");
                                    Setting settingLIZLLL = Setting.LIZLLL();
                                    settingLIZLLL.getClass();
                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    SdkSharedPrefs sdkSharedPrefs3 = Setting.LJIILL;
                                    long j2 = sdkSharedPrefs3.LIZIZ.getLong("last_update_time", 0L);
                                    if (j2 > 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (jCurrentTimeMillis3 - j2 > TimeUnit.HOURS.toMillis(settingLIZLLL.LJ(24, "sdk_config_update_interval_hours"))) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    boolean z8 = sdkSharedPrefs3.LIZIZ.getBoolean("json_config_retry_flag", false);
                                    if (jCurrentTimeMillis3 - sdkSharedPrefs3.LIZIZ.getLong("last_crash_time", 0L) < Setting.LJIJJ) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (!z4) {
                                        C21704019q7.LIZLLL("[Settings] Local config does not exist, need to update.");
                                        settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_NO_CONFIG);
                                    } else if (z8) {
                                        C21704019q7.LIZLLL("[Settings] Retry flag is set, need to update.");
                                        settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_RETRY);
                                    } else if (z5) {
                                        C21704019q7.LIZLLL("[Settings] Long time no update (more than 7 days), need to update.");
                                        settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_LONG_TIME);
                                    } else if (z6) {
                                        C21704019q7.LIZLLL("[Settings] Recent crash detected (within 1 day), need to update.");
                                        settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_CRASH);
                                    } else if (!str22.equals(strLJIIIIZZ)) {
                                        C21704019q7.LIZLLL("[Settings] Start to prepare so without settings request.");
                                        Setting.LIZLLL().LJIILIIL(5000L);
                                    } else {
                                        C21704019q7.LIZLLL("[Settings] No need for settings request and preparing so.");
                                    }
                                    C21704019q7.LIZLLL("[Settings] shouldUpdateConfig is true. Start to request settings.");
                                    Setting.LIZLLL().LJIIIZ();
                                }
                            } else {
                                C21704019q7.LIZLLL("[Settings] Settings is not initialized by host.");
                            }
                            c21706119qS2.LIZIZ.getSdkSharedPrefs().LJIIZILJ(str22, c21702819pv32.b, c21706119qS2.LIZ.d);
                            String strLJII2 = Setting.LIZLLL().LJII("sdk_upto_so_versioncode");
                            if (!strLJII2.equals(str22)) {
                                EventStatistics.LJI(EventType.SO_UPDATE_FAILED, strLJII2, zLIZLLL);
                            } else {
                                SharedPreferences sharedPreferences = c21706119qS2.LIZIZ.getSdkSharedPrefs().LIZIZ;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("so_update_status");
                                sb5.append(strLJII2);
                                if (sharedPreferences.getBoolean(StringBuilderCache.release(sb5), false)) {
                                    EventStatistics.LJI(EventType.SO_UPDATE_SUCCESS, strLJII2, zLIZLLL);
                                }
                            }
                            TTWebContext.LJIL(5000L, new Runnable() { // from class: X.19pX
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    /*
                                        Method dump skipped, instructions count: 567
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21700419pX.run():void");
                                }
                            });
                        }
                        C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => onLoad end");
                    }
                });
                EventStatistics.LJ(EventType.LOAD_TRACE_EVENT_CALLBACK, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => doCrossProcessInitialization End");
            }
            LJIILL.LJIILIIL();
            TTWebContext.LJIIIZ().LIZIZ = CameraPositionSearchWaitTime.DEFAULT;
            c21702819pv2 = LJIILL;
            if (!c21702819pv2.LJIIIIZZ()) {
            }
            c21702819pv2.LJIIJJI();
            TTWebContext.LJJ(new Runnable() { // from class: X.19pi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String str22;
                    boolean zLIZLLL;
                    boolean z4;
                    boolean z5;
                    boolean z6;
                    File[] fileArrListFiles;
                    JSONObject jSONObject;
                    InterfaceC21708019ql interfaceC21708019ql = c21706119qS;
                    final C21702819pv c21702819pv32 = LibraryLoader.LJIILL;
                    final boolean z7 = z3;
                    final C21706119qS c21706119qS2 = (C21706119qS) interfaceC21708019ql;
                    c21706119qS2.getClass();
                    StringBuilder sb22 = StringBuilderCache.get();
                    sb22.append("TTWebContext onLoad callback type ");
                    sb22.append(c21702819pv32.c.getName());
                    sb22.append(" md5 ");
                    sb22.append(c21702819pv32.b);
                    sb22.append(" hasError ");
                    sb22.append(z7);
                    C21704119q8.LIZLLL(StringBuilderCache.release(sb22));
                    boolean zLIZIZ = C439990H7a.LIZIZ(c21706119qS2.LIZIZ.LIZ);
                    if (c21702819pv32.LJIIIZ()) {
                        str22 = c21702819pv32.a;
                    } else {
                        str22 = "0620010001";
                    }
                    EventStatistics.LJ(EventType.WEBVIEW_TYPE, c21702819pv32.c.getName());
                    EventStatistics.LJ(EventType.LOADED_SO_VERSION, str22);
                    EventStatistics.LJ(EventType.LOADED_SO_VERSION_EX, str22);
                    if (c21702819pv32.LJIIIZ()) {
                        String str3 = c21702819pv32.a;
                        SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
                        sdkSharedPrefs.getClass();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("effect_begin_time_");
                        sb3.append(str3);
                        String strRelease = StringBuilderCache.release(sb3);
                        long j = sdkSharedPrefs.LIZIZ.getLong(strRelease, 0L);
                        sdkSharedPrefs.LIZIZ.edit().remove(strRelease).apply();
                        if (j != 0) {
                            long jCurrentTimeMillis2 = (System.currentTimeMillis() - j) / 1000;
                            if (jCurrentTimeMillis2 > 0) {
                                EventStatistics.LJ(EventType.EFFECT_DURATION, Long.valueOf(jCurrentTimeMillis2));
                                JSONObject jSONObject2 = CoreLifeCycle.LIZ;
                                Bundle bundle2 = C21702319pq.LIZIZ;
                                JSONObject jSONObject3 = new JSONObject();
                                for (String str4 : bundle2.keySet()) {
                                    try {
                                        jSONObject3.put(str4, JSONObject.wrap(bundle2.get(str4)));
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.CoreLifeCycle", "getLoadEvent", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                }
                                try {
                                    jSONObject3.put("version", LibraryLoader.LJIILL.a);
                                } catch (JSONException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.ly.we.uti.CoreLifeCycle", "getLoadEvent", "org/json/JSONException", ProfileManager.VERSION);
                                }
                                try {
                                    jSONObject = new JSONObject(TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("NewVersionPrepareData", ""));
                                } catch (JSONException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.ly.we.in.SdkSharedPrefs", "getPreparePerfJsonObject", "org/json/JSONException", ProfileManager.VERSION);
                                    jSONObject = null;
                                }
                                JSONObject jSONObjectLIZ = C435640Gvv.LIZ(jSONObject3, jSONObject);
                                HashMap map = new HashMap();
                                map.put("duration", Long.valueOf(jCurrentTimeMillis2));
                                Iterator<String> itKeys = jSONObjectLIZ.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    try {
                                        map.put(next, jSONObjectLIZ.get(next));
                                    } catch (JSONException e4) {
                                        CatcherTrace.reportThrowable(e4, "c.b.ly.we.in.TTWebContext$9", "olo", "org/json/JSONException", ProfileManager.VERSION);
                                    }
                                }
                                EventStatistics.LIZLLL("ttwebview_sdk_effectiveness", map, new HashMap());
                            }
                        }
                    }
                    C21700119pU.LIZ(LoadEventType.OnLoad_Success);
                    String strLJII = Setting.LIZLLL().LJII("sdk_download_url");
                    if (TextUtils.isEmpty(strLJII)) {
                        zLIZLLL = false;
                    } else {
                        zLIZLLL = C21700719pa.LIZLLL(strLJII);
                    }
                    EventStatistics.LJI(EventType.LOAD_RESULT, str22, zLIZLLL);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[Load] Load ttwebview finish. loadso: ");
                    sb4.append(str22);
                    sb4.append(" isMainProcess ");
                    sb4.append(zLIZIZ);
                    C21704019q7.LIZLLL(StringBuilderCache.release(sb4));
                    String string = TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("prevSo", "");
                    if (!c21702819pv32.LJIIIZ() || !str22.equals(string)) {
                        C1281280jL1.LIZ().LIZ.storeInt("count_renderer_unable_to_start", 0);
                    }
                    C21702119po.LIZ(str22);
                    SdkSharedPrefs sdkSharedPrefs2 = C21702119po.LIZIZ;
                    String string2 = sdkSharedPrefs2.LIZIZ.getString("prevSo", "");
                    if (Objects.equals(string2, "")) {
                        string2 = "0";
                    }
                    HashMap map2 = new HashMap();
                    map2.put("upto_so", Setting.LIZLLL().LJIIIIZZ("sdk_upto_so_versioncode", "0620010001"));
                    map2.put("prepare", C21702119po.LIZIZ());
                    map2.put(TrackLoadSettingsAtom.TYPE, C21702119po.LIZ.get().getEventName());
                    String string3 = sdkSharedPrefs2.LIZIZ.getString("settingError", "");
                    if (Objects.equals(string3, "")) {
                        string3 = EventType.SETTING_SUCCESS.getEventName();
                    }
                    map2.put("setting", string3);
                    map2.put("prev_so", string2);
                    if (!Objects.equals(str22, string2)) {
                        sdkSharedPrefs2.LIZIZ.edit().putString("prevSo", str22).apply();
                    }
                    if (sdkSharedPrefs2.LIZIZ.getBoolean("has_changed_last_modified", false)) {
                        map2.put("has_changed_last_modified", Boolean.TRUE);
                    }
                    C21703219pz c21703219pz = C21703219pz.LJ;
                    synchronized (c21703219pz) {
                        if (c21703219pz.LIZ != 0 || c21703219pz.LIZIZ != 0 || c21703219pz.LIZJ != 0 || c21703219pz.LIZLLL) {
                            HashMap map3 = new HashMap();
                            map3.put("loadUrl", Integer.valueOf(c21703219pz.LIZ));
                            map3.put("onPageStarted", Integer.valueOf(c21703219pz.LIZIZ));
                            map3.put("onPageFinished", Integer.valueOf(c21703219pz.LIZJ));
                            map3.putAll(map2);
                            EventStatistics.LIZLLL("ttwebview_pv", map3, new HashMap());
                            c21703219pz.LIZ = 0;
                            c21703219pz.LIZIZ = 0;
                            c21703219pz.LIZJ = 0;
                            c21703219pz.LIZLLL = false;
                        }
                    }
                    if (zLIZIZ) {
                        if (Setting.LIZLLL().LIZJ("sdk_enable_delete_expired_dex_file", true)) {
                            String str5 = c21702819pv32.b;
                            if (!TextUtils.isEmpty(str5)) {
                                File file = new File(TTWebContext.getInstance().LIZ.getDir("dex", 0).getAbsolutePath());
                                if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                                    for (File file2 : fileArrListFiles) {
                                        if (!file2.getName().contains(str5)) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                        }
                                    }
                                }
                            }
                        }
                        c21706119qS2.LIZIZ.getClass();
                        if (!TTWebContext.LJJIJL && (TTWebContext.LJJIIJ == TTWebSdk.LoadPolicy.builtin_and_online || TTWebContext.LJJIIJ == TTWebSdk.LoadPolicy.online_only)) {
                            if (TTWebContext.LJJJJI.get()) {
                                Setting.LIZLLL().LJIIIZ();
                            } else {
                                String strLJIIIIZZ = Setting.LIZLLL().LJIIIIZZ("sdk_upto_so_versioncode", "0620010001");
                                Setting settingLIZLLL = Setting.LIZLLL();
                                settingLIZLLL.getClass();
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                SdkSharedPrefs sdkSharedPrefs3 = Setting.LJIILL;
                                long j2 = sdkSharedPrefs3.LIZIZ.getLong("last_update_time", 0L);
                                if (j2 > 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (jCurrentTimeMillis3 - j2 > TimeUnit.HOURS.toMillis(settingLIZLLL.LJ(24, "sdk_config_update_interval_hours"))) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                boolean z8 = sdkSharedPrefs3.LIZIZ.getBoolean("json_config_retry_flag", false);
                                if (jCurrentTimeMillis3 - sdkSharedPrefs3.LIZIZ.getLong("last_crash_time", 0L) < Setting.LJIJJ) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (!z4) {
                                    C21704019q7.LIZLLL("[Settings] Local config does not exist, need to update.");
                                    settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_NO_CONFIG);
                                } else if (z8) {
                                    C21704019q7.LIZLLL("[Settings] Retry flag is set, need to update.");
                                    settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_RETRY);
                                } else if (z5) {
                                    C21704019q7.LIZLLL("[Settings] Long time no update (more than 7 days), need to update.");
                                    settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_LONG_TIME);
                                } else if (z6) {
                                    C21704019q7.LIZLLL("[Settings] Recent crash detected (within 1 day), need to update.");
                                    settingLIZLLL.LJIILJJIL(Setting.RequestSource.LAUNCH_CRASH);
                                } else if (!str22.equals(strLJIIIIZZ)) {
                                    C21704019q7.LIZLLL("[Settings] Start to prepare so without settings request.");
                                    Setting.LIZLLL().LJIILIIL(5000L);
                                } else {
                                    C21704019q7.LIZLLL("[Settings] No need for settings request and preparing so.");
                                }
                                C21704019q7.LIZLLL("[Settings] shouldUpdateConfig is true. Start to request settings.");
                                Setting.LIZLLL().LJIIIZ();
                            }
                        } else {
                            C21704019q7.LIZLLL("[Settings] Settings is not initialized by host.");
                        }
                        c21706119qS2.LIZIZ.getSdkSharedPrefs().LJIIZILJ(str22, c21702819pv32.b, c21706119qS2.LIZ.d);
                        String strLJII2 = Setting.LIZLLL().LJII("sdk_upto_so_versioncode");
                        if (!strLJII2.equals(str22)) {
                            EventStatistics.LJI(EventType.SO_UPDATE_FAILED, strLJII2, zLIZLLL);
                        } else {
                            SharedPreferences sharedPreferences = c21706119qS2.LIZIZ.getSdkSharedPrefs().LIZIZ;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("so_update_status");
                            sb5.append(strLJII2);
                            if (sharedPreferences.getBoolean(StringBuilderCache.release(sb5), false)) {
                                EventStatistics.LJI(EventType.SO_UPDATE_SUCCESS, strLJII2, zLIZLLL);
                            }
                        }
                        TTWebContext.LJIL(5000L, new Runnable() { // from class: X.19pX
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                /*
                                    Method dump skipped, instructions count: 567
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21700419pX.run():void");
                            }
                        });
                    }
                    C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => onLoad end");
                }
            });
            EventStatistics.LJ(EventType.LOAD_TRACE_EVENT_CALLBACK, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            C21704119q8.LIZLLL("call TTWebContext startImpl tryLoadTTWebView => doCrossProcessInitialization End");
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static boolean LIZ(Context context, String str, String[] strArr) {
        int i = 0;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.BaseDexClassLoader");
            try {
                int length = strArr.length;
                Object[] objArr = new Object[length];
                int iLJIIZILJ = LJIIZILJ(strArr, str, context, objArr);
                ClassLoader classLoader = context.getClassLoader();
                PathClassLoader pathClassLoader = null;
                int length2 = 0;
                Object objLJII = null;
                while (classLoader != null) {
                    if (classLoader instanceof PathClassLoader) {
                        pathClassLoader = (PathClassLoader) classLoader;
                        objLJII = LJII(LJIIIIZZ(pathClassLoader));
                        length2 = Array.getLength(objLJII);
                        if (length2 > 0) {
                            break;
                        }
                    }
                    classLoader = classLoader.getParent();
                }
                C21704019q7.LIZLLL("[Load] Start add this path to AppClassloader(" + classLoader.hashCode() + "): " + strArr[1]);
                if (length2 > 0 && pathClassLoader != null) {
                    Object objNewInstance = Array.newInstance(Array.get(objLJII, 0).getClass(), length2 + iLJIIZILJ);
                    int i2 = 0;
                    int i3 = 0;
                    while (i2 < length) {
                        Object obj = objArr[i2];
                        int length3 = Array.getLength(obj);
                        while (i < length3) {
                            Array.set(objNewInstance, i3, Array.get(obj, i));
                            i++;
                            i3++;
                        }
                        i2++;
                        i = 0;
                    }
                    while (i < Array.getLength(objLJII)) {
                        Array.set(objNewInstance, iLJIIZILJ + i, Array.get(objLJII, i));
                        i++;
                    }
                    Object objLJIIIIZZ = LJIIIIZZ(pathClassLoader);
                    Field declaredField = objLJIIIIZZ.getClass().getDeclaredField("dexElements");
                    declaredField.setAccessible(true);
                    declaredField.set(objLJIIIIZZ, objNewInstance);
                    return true;
                }
                C21704019q7.LIZIZ("[Load] addClassesToClassLoader can't find right classloader!");
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.we.in.LibraryLoader", "addClassesToClassLoader", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                C21704019q7.LIZJ("addClassesToClassLoader error. ", th);
                C21695619ol.LIZ("addClassesToCLassLoader:" + th.toString());
                return false;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ly.we.in.LibraryLoader", "addClassesToClassLoader", "java/lang/Throwable", ProfileManager.VERSION);
            C21704019q7.LIZIZ("Can't find BaseDexClassLoader");
            return false;
        }
    }

    public static int LJIIZILJ(String[] strArr, String str, Context context, Object[] objArr) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        int length;
        if (Build.VERSION.SDK_INT >= 30) {
            length = 0;
            for (int i = 0; i < strArr.length; i++) {
                try {
                    Constructor declaredConstructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.DexPathList").getDeclaredConstructor(ClassLoader.class, String.class, String.class, File.class);
                    declaredConstructor.setAccessible(true);
                    new File(strArr[i]).setReadOnly();
                    Object objLJII = LJII(declaredConstructor.newInstance(context.getClassLoader(), strArr[i], null, null));
                    objArr[i] = objLJII;
                    length += Array.getLength(objLJII);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryLoader", "makeDexElements", "java/lang/Exception", ProfileManager.VERSION);
                    C21704019q7.LIZJ("makeDexElements error:", e);
                }
            }
        } else {
            length = 0;
            for (int i2 = 0; i2 < strArr.length; i2++) {
                Object objLJII2 = LJII(LJIIIIZZ(new DexClassLoader(strArr[i2], str, null, context.getClassLoader())));
                objArr[i2] = objLJII2;
                length += Array.getLength(objLJII2);
            }
        }
        return length;
    }
}
