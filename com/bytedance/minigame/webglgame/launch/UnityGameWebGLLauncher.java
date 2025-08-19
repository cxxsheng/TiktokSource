package com.bytedance.minigame.webglgame.launch;

import X.C472290IXg;
import X.C472300IXh;
import X.C480980Imr;
import X.C483820IrR;
import X.C491680J9v;
import X.C496360JRv;
import X.InterfaceC492940JEr;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.bdp.unitycontainer.loading.LoadingErrorCode;
import com.bytedance.minigame.common.UnityGameFileLockHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.stark.container.utils.JsonConverter;
import com.bytedance.minigame.webglgame.WebGlGameLoadingState;
import com.bytedance.minigame.webglgame.config.StarkWebGLConfig;
import com.bytedance.minigame.webglgame.debug.StarkDebugUtil;
import com.bytedance.minigame.webglgame.debug.StarkWebGLLocalDebug;
import com.bytedance.minigame.webglgame.event.StarkWebGLEvent;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResComm;
import com.bytedance.minigame.webglgame.model.StarkWebGLFileInfo;
import com.bytedance.minigame.webglgame.model.StarkWebGLPackage;
import com.bytedance.minigame.webglgame.model.UnityJsModel;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS101S0210000_11;
import kotlin.jvm.internal.ALambdaS17S0220000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UnityGameWebGLLauncher {
    public static final Companion Companion = new Companion();
    public static final String TAG = "UnityGameWebGLLauncher";
    public BdpAppContext appContext;
    public String appId;
    public final Context context;
    public String downloadDirs;
    public Map<String, String> downloadedMetaInfo;
    public boolean enablePreloadFence;
    public final MiniAppFileDao fileDao;
    public final C472300IXh gameEngineInfo;
    public final boolean isPreload;
    public boolean isPreloadPkg;
    public MiniGameLaunchViewService loadingView;
    public IBdpScGameService scGameService;
    public final UnityJsModel webGLModel;
    public StarkWebGLConfig webglConfig;
    public StarkWebGLPackage webglPackage;

    public static final class Companion {
    }

    public interface StarkWebGLLauncherListener {
        void launchGame(UnityJsModel unityJsModel, Map<String, Object> map);
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UnityWebGLResComm.FileType.values().length];
            try {
                iArr[UnityWebGLResComm.FileType.JSCore.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.web4.lau.UnityGameWebGLLauncher$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[UnityWebGLResComm.FileType.Godot_JSCore.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.web4.lau.UnityGameWebGLLauncher$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[UnityWebGLResComm.FileType.WebGLPackage.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.web4.lau.UnityGameWebGLLauncher$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[UnityWebGLResComm.FileType.RuntimeLibrary.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.web4.lau.UnityGameWebGLLauncher$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final UnityJsModel getWebGLModel() {
        return this.webGLModel;
    }

    public final boolean isPreloadPkg() {
        return this.isPreloadPkg;
    }

    public final void start() {
        getLaunchChain().start();
    }

    public void onPkgLoadBegin() {
        BdpLogger.i(TAG, "onPkgLoadBegin");
    }

    private final String getDownloadCachePath() {
        return C480980Imr.LIZIZ(StarkWebGLPaths.INSTANCE.getDataRootDir(this.fileDao.metaInfo.appId), ".download_cache_package");
    }

    private final String getRequestType() {
        if (this.fileDao.metaInfo.triggerType.getMainType() == RequestType.preload) {
            return "preload";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    private final Map<String, String> getJsCodeAndPkgResCacheInfo() {
        UnityWebGLResComm unityWebGLResComm = UnityWebGLResComm.INSTANCE;
        Map<String, String> downloadCacheInfo = unityWebGLResComm.readDownloadCacheInfo(getDownloadCachePath());
        downloadCacheInfo.putAll(unityWebGLResComm.readDownloadCacheInfo(unityWebGLResComm.newJsCoreCacheHashPath()));
        downloadCacheInfo.putAll(unityWebGLResComm.readDownloadCacheInfo(unityWebGLResComm.godotJsCoreCacheHasPath()));
        return downloadCacheInfo;
    }

    public final String getDownloadOutputDir() {
        if (!TextUtils.isEmpty(this.downloadDirs)) {
            return this.downloadDirs;
        }
        String tempDir = StarkWebGLPaths.INSTANCE.getTempDir(this.fileDao.metaInfo.appId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download_");
        sb.append(System.nanoTime());
        String strLIZIZ = C480980Imr.LIZIZ(tempDir, StringBuilderCache.release(sb));
        this.downloadDirs = strLIZIZ;
        return strLIZIZ;
    }

    public final Chain<Unit> getLaunchChain() {
        boolean zEnablePreloadFenceDelay = false;
        BdpLogger.d(TAG, "start!");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.scGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
        this.appId = this.fileDao.metaInfo.appId;
        IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
        if (iBdpScGameService != null) {
            zEnablePreloadFenceDelay = iBdpScGameService.enablePreloadFenceDelay();
        }
        this.enablePreloadFence = zEnablePreloadFenceDelay;
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        return chainCreate.join(new ALambdaS948S0100000_11(this, 308)).map(new ALambdaS948S0100000_11(this, 309)).join(new ALambdaS587S0200000_11(this, (UnityGameWebGLLauncher) linkedHashMap, (Map<String, Object>) 145)).map(new ALambdaS948S0100000_11(linkedHashMap, (Map<String, Object>) 310));
    }

    public final StarkWebGLPackage getWebGLPackage() {
        try {
            String strOptString = this.fileDao.metaInfo.getOriginData().optString("version_state_json");
            if (strOptString == null) {
                strOptString = "";
            }
            String strOptString2 = new JSONObject(strOptString).optString("webgl_package_android");
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("webgl package info: ");
            sb.append(strOptString2);
            BdpLogger.d(str, StringBuilderCache.release(sb));
            return (StarkWebGLPackage) JsonConverter.fromJson(strOptString2, StarkWebGLPackage.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.lau.uni20", "gweglpac", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getWebGLPackage failed, invalid json: ");
            sb2.append(e.getLocalizedMessage());
            BdpLogger.e(str2, StringBuilderCache.release(sb2));
            return null;
        }
    }

    public final void setGameLoadingView(MiniGameLaunchViewService miniGameLaunchViewService) {
        this.loadingView = miniGameLaunchViewService;
    }

    public final void setPreloadPkg(boolean z) {
        this.isPreloadPkg = z;
    }

    public final void setAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final boolean checkValidLegacy(boolean z) {
        String entry;
        StarkWebGLFileInfo jsCore;
        StarkWebGLPackage starkWebGLPackage = this.webglPackage;
        if (starkWebGLPackage != null && starkWebGLPackage.isValid()) {
            String hostAbi = HostAppInfoUtil.getHostInfo().getHostAbi();
            Intrinsics.checkNotNullExpressionValue(hostAbi, "getHostInfo().hostAbi");
            boolean zEquals = TextUtils.equals(hostAbi, "arm64-v8a");
            StarkWebGLConfig starkWebGLConfig = this.webglConfig;
            if ((starkWebGLConfig == null || !Intrinsics.areEqual(starkWebGLConfig.getEnableArm32(), Boolean.TRUE)) && !zEquals) {
                onError("WebGL: OS arch not support", LaunchSchedulerListener.UCResult.OSArchNotSupport);
                return false;
            }
            if (z) {
                StarkWebGLConfig starkWebGLConfig2 = this.webglConfig;
                String url = null;
                if (starkWebGLConfig2 != null) {
                    entry = starkWebGLConfig2.getEntry();
                } else {
                    entry = null;
                }
                if (TextUtils.isEmpty(entry)) {
                    onError("WebGL: get WebGL config failed", LaunchSchedulerListener.UCResult.WebGLPackageInvalid);
                    return false;
                }
                StarkWebGLConfig starkWebGLConfig3 = this.webglConfig;
                if (starkWebGLConfig3 != null && (jsCore = starkWebGLConfig3.getJsCore()) != null) {
                    url = jsCore.getUrl();
                }
                if (TextUtils.isEmpty(url)) {
                    onError("WebGL: jscore invalid", LaunchSchedulerListener.UCResult.WebGLPackageInvalid);
                    return false;
                }
            }
            return true;
        }
        onError("WebGL package info invalid", LaunchSchedulerListener.UCResult.WebGLPackageInvalid);
        return false;
    }

    public final Map<String, Object> setUpDownloadedFileWithLock(final List<UnityWebGLResComm.DownloadFileTask> list) {
        MiniAppMetaInfo miniAppMetaInfo = this.fileDao.metaInfo;
        final String str = miniAppMetaInfo.appId;
        final String strName = miniAppMetaInfo.getVersionType().name();
        final String str2 = this.fileDao.metaInfo.version;
        try {
            return (Map) UnityGameFileLockHelper.lockToRunWithResult(StarkWebGLPaths.INSTANCE.getDataRootDir(str), str, new Callable() { // from class: com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher.setUpDownloadedFileWithLock.1
                @Override // java.util.concurrent.Callable
                public final Map<String, Object> call() {
                    return UnityGameWebGLLauncher.this.setupDownloadedFiles(str, strName, str2, list);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.lau.uni20", "seupdow3fiwloc2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lock to unzip failed: ");
            sb.append(e.getMessage());
            StringBuilderCache.release(sb);
            return new LinkedHashMap();
        }
    }

    public final void writeCacheInfo(Map<String, String> map) {
        String str = map.get("jscore.zip");
        if (!TextUtils.isEmpty(str)) {
            UnityWebGLResComm unityWebGLResComm = UnityWebGLResComm.INSTANCE;
            String strNewJsCoreCacheHashPath = unityWebGLResComm.newJsCoreCacheHashPath();
            Intrinsics.checkNotNull(str);
            unityWebGLResComm.writeDownloadCacheInfo(strNewJsCoreCacheHashPath, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("jscore.zip", str)));
        }
        String str2 = map.get("godot_jscore.zip");
        if (!TextUtils.isEmpty(str2)) {
            UnityWebGLResComm unityWebGLResComm2 = UnityWebGLResComm.INSTANCE;
            String strGodotJsCoreCacheHasPath = unityWebGLResComm2.godotJsCoreCacheHasPath();
            Intrinsics.checkNotNull(str2);
            unityWebGLResComm2.writeDownloadCacheInfo(strGodotJsCoreCacheHasPath, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("godot_jscore.zip", str2)));
        }
        UnityWebGLResComm.INSTANCE.writeDownloadCacheInfo(getDownloadCachePath(), map);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setupRuntimeLibraries(java.lang.String r13) {
        /*
            r12 = this;
            java.io.File r1 = new java.io.File
            r1.<init>(r13)
            boolean r0 = r1.exists()
            if (r0 != 0) goto Lc
            return
        Lc:
            java.io.File[] r9 = r1.listFiles()
            r8 = 1
            r7 = 0
            if (r9 == 0) goto Ld6
            int r0 = r9.length
            if (r0 == 0) goto Ld6
            com.bytedance.minigame.webglgame.storage.StarkWebGLPaths r0 = com.bytedance.minigame.webglgame.storage.StarkWebGLPaths.INSTANCE
            java.lang.String r6 = r0.getLibraryDir()
            X.C491680J9v.LIZIZ(r6)
            java.lang.String r3 = com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher.TAG
            java.lang.Object[] r2 = new java.lang.Object[r8]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setupRuntimeLibraries - total libs: "
            r1.append(r0)
            int r0 = r9.length
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r7] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r3, r2)
            int r5 = r9.length
            r4 = 0
        L3c:
            if (r4 >= r5) goto Ld5
            r10 = r9[r4]
            boolean r0 = r10.isFile()
            if (r0 == 0) goto Lb7
            java.lang.String r3 = r10.getName()
            java.lang.String r0 = "lib.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r2 = 0
            java.lang.String r1 = ".so"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r3, r1, r7, r0, r2)
            if (r0 == 0) goto Lb7
            java.io.File r2 = new java.io.File
            java.lang.String r0 = r10.getName()
            r2.<init>(r6, r0)
            java.lang.String r3 = com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher.TAG
            java.lang.Object[] r11 = new java.lang.Object[r8]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "move "
            r1.append(r0)
            java.lang.String r0 = r10.getAbsolutePath()
            r1.append(r0)
            java.lang.String r0 = " to "
            r1.append(r0)
            java.lang.String r0 = r2.getAbsolutePath()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r11[r7] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r3, r11)
            java.io.File r1 = r2.getParentFile()
            java.lang.String r0 = r2.getName()
            boolean r0 = X.C1267430iyg.LIZIZ(r10, r1, r0)
            if (r0 != 0) goto Lb4
            java.lang.Object[] r2 = new java.lang.Object[r8]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "failed to move file: "
            r1.append(r0)
            java.lang.String r0 = r10.getAbsolutePath()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r7] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r3, r2)
        Lb4:
            int r4 = r4 + 1
            goto L3c
        Lb7:
            java.lang.String r3 = com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher.TAG
            java.lang.Object[] r2 = new java.lang.Object[r8]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r10.getAbsolutePath()
            r1.append(r0)
            java.lang.String r0 = " not valid, skipped."
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r7] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.w(r3, r2)
            goto Lb4
        Ld5:
            return
        Ld6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher.setupRuntimeLibraries(java.lang.String):void");
    }

    public final <T> Chain<T> preloadMilestonCheck(final T t2) {
        long jWhenCanUnityWebglPreload;
        if (this.enablePreloadFence && this.isPreloadPkg) {
            IBdpScGameService iBdpScGameService = this.scGameService;
            if (iBdpScGameService != null && iBdpScGameService.checkUnityGameAlreadyLoaded(this.appId)) {
                BdpLogger.i(TAG, "cancel preload chain");
                return (Chain<T>) Chain.Companion.create().map(AFLambdaS424S0000000_11.get$arr$(125));
            }
            IBdpScGameService iBdpScGameService2 = this.scGameService;
            if (iBdpScGameService2 != null) {
                jWhenCanUnityWebglPreload = iBdpScGameService2.whenCanUnityWebglPreload();
            } else {
                jWhenCanUnityWebglPreload = 0;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis < jWhenCanUnityWebglPreload) {
                long j = jWhenCanUnityWebglPreload - jCurrentTimeMillis;
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delay preload chain ");
                sb.append(j);
                sb.append("ms");
                BdpLogger.i(str, StringBuilderCache.release(sb));
                Chain<Object> chainCreate = Chain.Companion.create();
                chainCreate.postOnIO(j);
                return (Chain<T>) chainCreate.map(new Function2<Flow, Object, T>() { // from class: com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher.preloadMilestonCheck.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Flow flow, Object obj) {
                        Flow map = flow;
                        Intrinsics.checkNotNullParameter(map, "$this$map");
                        return t2;
                    }
                });
            }
            BdpLogger.i(TAG, "no need to delay preload chain, continue");
            return Chain.Companion.simple(t2);
        }
        return Chain.Companion.simple(t2);
    }

    public final void setupWebGLEntryPath(String str) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webgl entry path: ");
        sb.append(str);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        if (StarkDebugUtil.INSTANCE.isDebugMode(this.webGLModel)) {
            StarkWebGLLocalDebug starkWebGLLocalDebug = StarkWebGLLocalDebug.INSTANCE;
            if (!TextUtils.isEmpty(starkWebGLLocalDebug.getDebugUrl())) {
                String debugUrl = starkWebGLLocalDebug.getDebugUrl();
                Intrinsics.checkNotNull(debugUrl);
                if (StringsKt__StringsJVMKt.startsWith$default(debugUrl, "http", false, 2, null)) {
                    UnityJsModel unityJsModel = this.webGLModel;
                    String debugUrl2 = starkWebGLLocalDebug.getDebugUrl();
                    Intrinsics.checkNotNull(debugUrl2);
                    unityJsModel.setIndex(debugUrl2);
                    return;
                }
            }
        }
        StarkWebGLConfig starkWebGLConfig = this.webglConfig;
        Intrinsics.checkNotNull(starkWebGLConfig);
        String entry = starkWebGLConfig.getEntry();
        Intrinsics.checkNotNull(entry);
        StarkWebGLPackage starkWebGLPackage = this.webglPackage;
        Intrinsics.checkNotNull(starkWebGLPackage);
        Boolean usingPackageUrl = starkWebGLPackage.getUsingPackageUrl();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(usingPackageUrl, bool)) {
            StarkWebGLPackage starkWebGLPackage2 = this.webglPackage;
            Intrinsics.checkNotNull(starkWebGLPackage2);
            entry = starkWebGLPackage2.getIndex();
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(entry, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(entry, "https://", false, 2, null)) {
            StarkWebGLPackage starkWebGLPackage3 = this.webglPackage;
            Intrinsics.checkNotNull(starkWebGLPackage3);
            if (Intrinsics.areEqual(starkWebGLPackage3.getUsingPackageUrl(), bool)) {
                UnityJsModel unityJsModel2 = this.webGLModel;
                StarkWebGLPaths starkWebGLPaths = StarkWebGLPaths.INSTANCE;
                MiniAppMetaInfo miniAppMetaInfo = this.fileDao.metaInfo;
                unityJsModel2.setIndex(C480980Imr.LIZIZ(starkWebGLPaths.getPackageDir(miniAppMetaInfo.appId, miniAppMetaInfo.getVersionType().name(), this.fileDao.metaInfo.version), entry));
                return;
            }
            this.webGLModel.setIndex(str);
            return;
        }
        this.webGLModel.setIndex(entry);
    }

    public final String downloadFiles(List<UnityWebGLResComm.DownloadFileTask> list) {
        String url;
        if (list.isEmpty()) {
            BdpLogger.i(TAG, "webGL not need download!");
            return null;
        }
        String downloadOutputDir = getDownloadOutputDir();
        C491680J9v.LIZLLL(new File(downloadOutputDir));
        MiniGameLaunchViewService miniGameLaunchViewService = this.loadingView;
        if (miniGameLaunchViewService != null) {
            miniGameLaunchViewService.updateGameLoadProgress(WebGlGameLoadingState.PKG_DOWNLOAD_START.getProgress());
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start download files... total files: ");
        sb.append(list.size());
        sb.append(", output dir: ");
        sb.append(downloadOutputDir);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        StarkWebGLEvent.INSTANCE.reportDownloadStartEvent(this.fileDao, getRequestType(), this.gameEngineInfo.LIZJ);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = WebGlGameLoadingState.PKG_DOWNLOAD_START.getProgress();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        final int progress = (WebGlGameLoadingState.PKG_DOWNLOAD_SUCCESS.getProgress() - intRef.element) / list.size();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            UnityWebGLResComm.DownloadFileTask downloadFileTask = (UnityWebGLResComm.DownloadFileTask) obj;
            StarkWebGLFileInfo fileInfo = downloadFileTask.getFileInfo();
            if (TextUtils.isEmpty(fileInfo.getFilename())) {
                fileInfo.setFilename(UnityWebGLResComm.INSTANCE.getFileNameFromUrl(fileInfo.getUrl()));
            }
            UnityWebGLResComm.DownloadResult downloadResultDownloadFile = UnityWebGLResComm.INSTANCE.downloadFile(fileInfo.getUrl(), fileInfo.getMd5(), downloadOutputDir, fileInfo.getFilename(), new Function1<Integer, Unit>() { // from class: com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher$downloadFiles$1$result$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    int iIntValue = num.intValue();
                    intRef2.element = Math.min(WebGlGameLoadingState.PKG_DOWNLOAD_SUCCESS.getProgress(), intRef.element + ((int) ((progress * iIntValue) / 100.0f)));
                    MiniGameLaunchViewService miniGameLaunchViewService2 = this.loadingView;
                    if (miniGameLaunchViewService2 != null) {
                        miniGameLaunchViewService2.updateGameLoadProgress(intRef2.element);
                    }
                    return Unit.INSTANCE;
                }
            });
            int i3 = intRef2.element;
            if (i3 <= progress) {
                i3 = progress;
            }
            intRef.element = i3;
            if (TextUtils.isEmpty(downloadResultDownloadFile.getErrMsg()) && C491680J9v.LJII(downloadResultDownloadFile.getPath())) {
                downloadFileTask.setFilePath(downloadResultDownloadFile.getPath());
                i = i2;
            } else {
                String errMsg = downloadResultDownloadFile.getErrMsg();
                if (TextUtils.isEmpty(downloadResultDownloadFile.getErrMsg())) {
                    errMsg = "download error";
                }
                StarkWebGLEvent starkWebGLEvent = StarkWebGLEvent.INSTANCE;
                MiniAppFileDao miniAppFileDao = this.fileDao;
                starkWebGLEvent.reportDownloadResultEvent(miniAppFileDao.schema, miniAppFileDao.metaInfo, false, fileInfo.getUrl(), errMsg, getRequestType(), this.gameEngineInfo.LIZJ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("file download failed: ");
                sb2.append(errMsg);
                return StringBuilderCache.release(sb2);
            }
        }
        MiniGameLaunchViewService miniGameLaunchViewService2 = this.loadingView;
        if (miniGameLaunchViewService2 != null) {
            miniGameLaunchViewService2.updateGameLoadProgress(WebGlGameLoadingState.PKG_DOWNLOAD_SUCCESS.getProgress());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.fileDao.LJFF(jCurrentTimeMillis2);
        StarkWebGLEvent starkWebGLEvent2 = StarkWebGLEvent.INSTANCE;
        MiniAppFileDao miniAppFileDao2 = this.fileDao;
        SchemaInfo schemaInfo = miniAppFileDao2.schema;
        MiniAppMetaInfo miniAppMetaInfo = miniAppFileDao2.metaInfo;
        StarkWebGLPackage starkWebGLPackage = this.webglPackage;
        if (starkWebGLPackage == null || (url = starkWebGLPackage.getUrl()) == null) {
            url = "";
        }
        starkWebGLEvent2.reportDownloadResultEvent(schemaInfo, miniAppMetaInfo, true, url, "", getRequestType(), this.gameEngineInfo.LIZJ);
        String str2 = TAG;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("download completed, total files: ");
        sb3.append(list.size());
        sb3.append(", download time cost: ");
        sb3.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb3.append(" ms");
        BdpLogger.i(str2, StringBuilderCache.release(sb3));
        return null;
    }

    public Chain<ErrorCodeEvent> launchWebGL(MiniGameLaunchViewService miniGameLaunchViewService, Map<String, Object> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("launchWebGL...");
        return chainCreate.map(AFLambdaS424S0000000_11.get$arr$(124));
    }

    public void onError(String errMsg, LaunchSchedulerListener.UCResult errCode) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launch error: ");
        sb.append(errMsg);
        BdpLogger.e(str, StringBuilderCache.release(sb));
    }

    public final void setErrorMessage(LoadingErrorCode code, String str) {
        Intrinsics.checkNotNullParameter(code, "code");
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game load fail , ");
        sb.append(code.getValue());
        sb.append(',');
        sb.append(code.getDesc());
        BdpLogger.e(str2, StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(code.getDesc())) {
                str = C496360JRv.LJIIJJI(R.string.__res_0x7f115d05);
            } else {
                str = code.getDesc();
            }
        }
        if (BdpManager.getInst().isDebugMode() || Intrinsics.areEqual("local_test", HostAppInfoUtil.getHostInfo().getChannel())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('(');
            sb2.append(code.getValue());
            sb2.append(')');
            str = StringBuilderCache.release(sb2);
        }
        MiniGameLaunchViewService miniGameLaunchViewService = this.loadingView;
        if (miniGameLaunchViewService != null) {
            String strValueOf = String.valueOf(code.getValue());
            Intrinsics.checkNotNull(str);
            miniGameLaunchViewService.showGameLoadingFail(strValueOf, str, this.context.getApplicationContext().getString(R.string.__res_0x7f115d0d), new InterfaceC492940JEr() { // from class: com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher.setErrorMessage.1
                @Override // X.InterfaceC492940JEr
                public void btnClick() {
                    String schema;
                    Context applicationContext = UnityGameWebGLLauncher.this.context.getApplicationContext();
                    MiniAppFileDao miniAppFileDao = UnityGameWebGLLauncher.this.fileDao;
                    String str3 = miniAppFileDao.metaInfo.appId;
                    SchemaInfo schemaInfo = miniAppFileDao.schema;
                    if (schemaInfo == null || (schema = schemaInfo.toSchema()) == null) {
                        schema = "";
                    }
                    C483820IrR.LJI(applicationContext, str3, schema);
                }
            });
        }
    }

    public UnityGameWebGLLauncher(Context context, MiniAppFileDao fileDao, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        this.context = context;
        this.fileDao = fileDao;
        this.isPreload = z;
        this.webGLModel = new UnityJsModel();
        this.downloadDirs = "";
        this.appId = "unkownAppId";
        this.gameEngineInfo = C472290IXg.LIZIZ(fileDao);
    }

    public final Chain<Unit> openAfterDownload(Map<String, Object> map, boolean z, boolean z2) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        Chain chainJoin = chainCreate.join(new ALambdaS948S0100000_11(this, 313)).map(new ALambdaS17S0220000_11(this, (UnityGameWebGLLauncher) map, (Map<String, Object>) z, z2, true)).join(new ALambdaS948S0100000_11(this, 314)).join(new ALambdaS587S0200000_11((Map) map, (Map<String, Object>) this, (UnityGameWebGLLauncher) 146)).join(new ALambdaS948S0100000_11(this, 315)).join(new ALambdaS101S0210000_11(this, (UnityGameWebGLLauncher) z, (boolean) map, (Map<String, Object>) 4));
        chainJoin.runOnMain();
        Chain chainJoin2 = chainJoin.join(new ALambdaS587S0200000_11(this, (UnityGameWebGLLauncher) map, (Map<String, Object>) MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        chainJoin2.postOnIO();
        return chainJoin2.join(new ALambdaS948S0100000_11(this, 316)).join(new ALambdaS948S0100000_11(this, 317)).join(new ALambdaS948S0100000_11(this, 311)).join(new ALambdaS948S0100000_11(this, 312)).certain(new ALambdaS998S0100000_11(this, 18));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.minigame.webglgame.launch.UnityWebGLResComm.DownloadFileTask> getNeedDownloadedFilesWithJsCore(java.util.Map<java.lang.String, java.lang.Object> r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher.getNeedDownloadedFilesWithJsCore(java.util.Map, boolean, boolean):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ab A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> setupDownloadedFiles(java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.List<com.bytedance.minigame.webglgame.launch.UnityWebGLResComm.DownloadFileTask> r27) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher.setupDownloadedFiles(java.lang.String, java.lang.String, java.lang.String, java.util.List):java.util.Map");
    }
}
