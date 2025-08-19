package com.bytedance.minigame.webglgame.launch;

import X.C1267430iyg;
import X.C472780IZd;
import X.C491680J9v;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.common.UnityGameFileLockHelper;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.stark.container.utils.JsonConverter;
import com.bytedance.minigame.webglgame.WebGlGameLoadingState;
import com.bytedance.minigame.webglgame.config.StarkWebGLConfig;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResComm;
import com.bytedance.minigame.webglgame.model.StarkWebGLFileInfo;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS75S0200100_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class UnityWebGLResLoader {
    public static final UnityWebGLResLoader INSTANCE = new UnityWebGLResLoader();
    public static final String TAG = "UnityWebGLResLoader";
    public static int canUseTMGCoreVersion = 3350000;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UnityWebGLResComm.FileType.values().length];
            try {
                iArr[UnityWebGLResComm.FileType.JSCore.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.web4.lau.UnityWebGLResLoader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[UnityWebGLResComm.FileType.WebGLPackage.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.web4.lau.UnityWebGLResLoader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final Chain<String> tryDownloadUnityJsCore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StarkWebGLPaths.INSTANCE.init(context);
        BdpLogger.i(TAG, "tryDownloadUnityJsCore start...");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        return chainCreate.map(AFLambdaS424S0000000_11.get$arr$(128)).map(AFLambdaS424S0000000_11.get$arr$(129)).join(AFLambdaS424S0000000_11.get$arr$(130));
    }

    public final void preloadUnityJsCore(Context context, TMGRuntime jsRuntime) {
        AbsentValue<Event> mJscLoadValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        long jCurrentTimeMillis = System.currentTimeMillis();
        StarkWebGLConfig starkWebGLConfig = (StarkWebGLConfig) JsonConverter.fromJson(String.valueOf(C472780IZd.LIZLLL("scwebgl_config_android")), StarkWebGLConfig.class);
        Boolean enableSetupEngine = starkWebGLConfig.getEnableSetupEngine();
        if (enableSetupEngine != null && !enableSetupEngine.booleanValue()) {
            mJscLoadValue = jsRuntime.getMJscLoadValue();
        } else {
            mJscLoadValue = jsRuntime.LJJIII;
        }
        StarkWebGLPaths.INSTANCE.init(context);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("sc js core load");
        chainCreate.runOnAsync();
        chainCreate.waitIfAbsent(mJscLoadValue).joinIfAbsent(jsRuntime.LJJIIJ, new ALambdaS75S0200100_11(starkWebGLConfig, jsRuntime, jCurrentTimeMillis, 7)).start();
    }

    public static final Chain prepareResource(UnityWebGLResLoader unityWebGLResLoader, List list, String str, Function0 function0) {
        if (list.isEmpty()) {
            return Chain.Companion.simple(null);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        return chainCreate.map(new ALambdaS948S0100000_11(list, (List<? extends PkgReader>) 324)).join(new ALambdaS230S1100000_11(list, (List<UnityWebGLResComm.DownloadFileTask>) str, (String) 65)).join(AFLambdaS424S0000000_11.get$arr$(NitaOptAB.OPEN_ALL)).map(new ALambdaS948S0100000_11(function0, (Function0<Chain<Throwable>>) 325)).map(new ALambdaS230S1100000_11(list, (List<UnityWebGLResComm.DownloadFileTask>) str, (String) 66));
    }

    public final String setupDownloadedFiles(String str, List<UnityWebGLResComm.DownloadFileTask> list, Function0<Unit> function0, Function1<? super Float, Unit> function1) {
        boolean zUseBrotliPreDecompress;
        String jsCoreDir;
        String str2;
        boolean z;
        String str3 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setupDownloadedFiles... task files: ");
        sb.append(list.size());
        BdpLogger.d(str3, StringBuilderCache.release(sb));
        if (function0 != null) {
            function0.invoke();
        }
        int size = list.size() + 1;
        UnityWebGLResComm unityWebGLResComm = UnityWebGLResComm.INSTANCE;
        Map<String, String> downloadCacheInfo = unityWebGLResComm.readDownloadCacheInfo(unityWebGLResComm.newJsCoreCacheHashPath());
        IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
        if (iBdpScGameService != null) {
            zUseBrotliPreDecompress = iBdpScGameService.useBrotliPreDecompress();
        } else {
            zUseBrotliPreDecompress = false;
        }
        int i = 0;
        for (UnityWebGLResComm.DownloadFileTask downloadFileTask : list) {
            if (!TextUtils.isEmpty(downloadFileTask.getFilePath()) && C1267430iyg.LIZ(downloadFileTask.getFilePath())) {
                int i2 = WhenMappings.$EnumSwitchMapping$0[downloadFileTask.getFileType().ordinal()];
                if (i2 != 1) {
                    str2 = "package.zip";
                    if (i2 != 2) {
                        jsCoreDir = StarkWebGLPaths.INSTANCE.getPackageDir(str, "", "");
                    } else {
                        jsCoreDir = StarkWebGLPaths.INSTANCE.getPackageDir(str, "", "");
                    }
                } else {
                    jsCoreDir = StarkWebGLPaths.INSTANCE.getJsCoreDir();
                    str2 = "jscore.zip";
                }
                String str4 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cacheKey: ");
                sb2.append(str2);
                sb2.append(" cacheMd5: ");
                sb2.append(downloadCacheInfo.get(str2));
                sb2.append(" fileMd5: ");
                sb2.append(downloadFileTask.getFileInfo().getMd5());
                BdpLogger.i(str4, StringBuilderCache.release(sb2));
                if (!Intrinsics.areEqual(downloadCacheInfo.get(str2), downloadFileTask.getFileInfo().getMd5())) {
                    UnityWebGLResComm unityWebGLResComm2 = UnityWebGLResComm.INSTANCE;
                    String filePath = downloadFileTask.getFilePath();
                    Intrinsics.checkNotNull(filePath);
                    if (zUseBrotliPreDecompress && downloadFileTask.getFileType() == UnityWebGLResComm.FileType.WebGLPackage) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!unityWebGLResComm2.unzipFile(filePath, jsCoreDir, true, z, null)) {
                        return "failed to unzip file: " + downloadFileTask.getFileInfo().getFilename();
                    }
                } else {
                    BdpLogger.i(str4, "not need unzip");
                }
                i++;
                float progress = (i / size) * (WebGlGameLoadingState.UN_ZIP_SUCCESS.getProgress() - WebGlGameLoadingState.UN_ZIP_START.getProgress());
                if (function1 != null) {
                    function1.invoke(Float.valueOf(progress));
                }
            } else {
                String str5 = TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("file not exist, path: ");
                sb3.append(downloadFileTask.getFilePath());
                sb3.append(", url: ");
                sb3.append(downloadFileTask.getFileInfo().getUrl());
                BdpLogger.e(str5, StringBuilderCache.release(sb3));
            }
        }
        return null;
    }

    public static final String setUpDownloadedFileWithLock(UnityWebGLResLoader unityWebGLResLoader, final String str, final List list, final Function0 function0, final Function1 function1) {
        try {
            return (String) UnityGameFileLockHelper.lockToRunWithResult(UnityWebGLResComm.INSTANCE.newJsCoreCachePath(), str, new Callable() { // from class: com.bytedance.minigame.webglgame.launch.UnityWebGLResLoader.setUpDownloadedFileWithLock.1
                @Override // java.util.concurrent.Callable
                public final String call() {
                    return UnityWebGLResLoader.INSTANCE.setupDownloadedFiles(str, list, function0, function1);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.lau.uni22", "seupdow3fiwloc2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lock to unzip failed: ");
            sb.append(e.getMessage());
            return StringBuilderCache.release(sb);
        }
    }

    public static final String downloadFiles(UnityWebGLResLoader unityWebGLResLoader, List list, String str, Function0 function0, final Function1 function1, Function3 function3) {
        if (list.isEmpty()) {
            BdpLogger.i(TAG, "webgl not need download!");
            return null;
        }
        C491680J9v.LIZLLL(new File(str));
        if (function0 != null) {
            function0.invoke();
        }
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start download files... total files: ");
        sb.append(list.size());
        sb.append(", output dir: ");
        sb.append(str);
        BdpLogger.d(str2, StringBuilderCache.release(sb));
        final Ref.IntRef intRef = new Ref.IntRef();
        final float size = 1.0f / list.size();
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
            UnityWebGLResComm.DownloadResult downloadResultDownloadFile = UnityWebGLResComm.INSTANCE.downloadFile(fileInfo.getUrl(), fileInfo.getMd5(), str, fileInfo.getFilename(), new Function1<Integer, Unit>() { // from class: com.bytedance.minigame.webglgame.launch.UnityWebGLResLoader$downloadFiles$1$result$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    int iIntValue = (int) (intRef.element + (num.intValue() * size));
                    Function1<Integer, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Integer.valueOf(iIntValue));
                    }
                    return Unit.INSTANCE;
                }
            });
            intRef.element = (int) (i2 * size * 100);
            if (TextUtils.isEmpty(downloadResultDownloadFile.getErrMsg()) && C491680J9v.LJII(downloadResultDownloadFile.getPath())) {
                downloadFileTask.setFilePath(downloadResultDownloadFile.getPath());
                i = i2;
            } else {
                String errMsg = downloadResultDownloadFile.getErrMsg();
                if (TextUtils.isEmpty(downloadResultDownloadFile.getErrMsg())) {
                    errMsg = "download error";
                }
                if (function3 != null) {
                    Boolean bool = Boolean.FALSE;
                    String url = fileInfo.getUrl();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("file download failed: ");
                    sb2.append(errMsg);
                    function3.invoke(bool, url, StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("file download failed: ");
                sb3.append(errMsg);
                return StringBuilderCache.release(sb3);
            }
        }
        if (function3 != null) {
            function3.invoke(Boolean.TRUE, null, null);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String str3 = TAG;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("download completed, total files: ");
        sb4.append(list.size());
        sb4.append(", download time cost: ");
        sb4.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb4.append(" ms");
        BdpLogger.i(str3, StringBuilderCache.release(sb4));
        return null;
    }
}
