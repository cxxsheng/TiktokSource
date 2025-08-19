package com.bytedance.ilasdk.internal;

import X.AbstractC1867680yap;
import X.AbstractC1867800yb1;
import X.AbstractC1867850yb6;
import X.C1148550fsw;
import X.C1775490wC8;
import X.C1775920wCp;
import X.C1775980wCv;
import X.C1776000wCx;
import X.C1776040wD1;
import X.C1776120wD9;
import X.C1808670x3e;
import X.C1867660yan;
import X.C1867690yaq;
import X.C1867780yaz;
import X.C1867820yb3;
import X.C1867920ybD;
import X.C1867940ybF;
import X.C1867980ybJ;
import X.C676560QYx;
import X.InterfaceC1148510fss;
import X.InterfaceC1775500wC9;
import X.InterfaceC1775990wCw;
import X.InterfaceC1867830yb4;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.jni.ABSettingManager;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.CommonCallbackDelegate;
import com.bytedance.ilasdk.jni.Config;
import com.bytedance.ilasdk.jni.ExtraFrameDelegate;
import com.bytedance.ilasdk.jni.FaceClusterVector;
import com.bytedance.ilasdk.jni.ILASDKDouyin;
import com.bytedance.ilasdk.jni.ILASDKError;
import com.bytedance.ilasdk.jni.IntVector;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.ilasdk.jni.ModelType;
import com.bytedance.ilasdk.jni.ModelTypeSet;
import com.bytedance.ilasdk.jni.MomentConfigVector;
import com.bytedance.ilasdk.jni.MomentOrderType;
import com.bytedance.ilasdk.jni.MomentVector;
import com.bytedance.ilasdk.jni.Scan;
import com.bytedance.ilasdk.jni.Search;
import com.bytedance.ilasdk.jni.SearchQuery;
import com.bytedance.ilasdk.jni.SearchResultEx;
import com.bytedance.ilasdk.jni.StringAssetMap;
import com.bytedance.ilasdk.jni.StringIntMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.ilasdk.jni.TimeClusterVector;
import com.bytedance.librarian.Librarian;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes32.dex */
public final class ILASDKImpl implements InterfaceC1867830yb4, InterfaceC1148510fss {
    public static Context LIZLLL;
    public static Context LJ;
    public static boolean LJFF;
    public static Config LJII;
    public static Scan LJIIIIZZ;
    public static Search LJIIIZ;
    public static String LJIIJ;
    public static C1775490wC8 LJIIJJI;
    public static C1775920wCp LJIIL;
    public static C1776000wCx LJIILIIL;
    public static C1808670x3e LJIILJJIL;
    public static C1776120wD9 LJIILL;
    public static C1867980ybJ LJIILLIIL;
    public static C1867660yan LJIIZILJ;
    public static ModelManager LJIJ;
    public static C1775980wCv LJIJI;
    public static C1867920ybD LJIJJ;
    public static final ILASDKImpl LIZIZ = new ILASDKImpl();
    public static final String[] LIZJ = {"wcdb2", "ILASDK"};
    public static final Object LJI = new Object();

    public static Context LJI() {
        Context context = LIZLLL;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            return null;
        }
        return context;
    }

    public final double LJIIJ() {
        Scan scan = LJIIIIZZ;
        if (scan != null) {
            return scan.QueryScanCoverage();
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // X.InterfaceC1867830yb4
    @Deprecated(message = "deprecated from 17.8.1")
    public final ILASDKError LIZIZ() {
        int iSwigValue;
        Integer numValueOf;
        Boolean boolValueOf = null;
        if (ABSettingManager.instance().EnableDownloadModelScene()) {
            ModelTypeSet modelTypeSet = new ModelTypeSet();
            modelTypeSet.add(ModelType.kTTFace);
            Scan scan = LJIIIIZZ;
            if (scan != null) {
                boolValueOf = Boolean.valueOf(scan.CachedModels(modelTypeSet));
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return ILASDKError.kILASucc;
            }
            CommonCallbackDelegate commonCallbackDelegate = new CommonCallbackDelegate() { // from class: X.0yaw
                @Override // com.bytedance.ilasdk.jni.CommonCallbackDelegate
                public final void Callback(int i) {
                    super.Callback(i);
                    C1867780yaz.LIZ.getClass();
                    C1867780yaz.LIZIZ(this);
                }
            };
            C1867780yaz.LIZ.getClass();
            C1867780yaz.LIZ(commonCallbackDelegate);
            Scan scan2 = LJIIIIZZ;
            if (scan2 != null) {
                scan2.DownloadModels(modelTypeSet, commonCallbackDelegate);
            }
            return ILASDKError.kILAModelDownloadFailure;
        }
        ModelManager modelManager = LJIJ;
        if (modelManager != null && (numValueOf = Integer.valueOf(modelManager.VerifyIntegrity())) != null) {
            iSwigValue = numValueOf.intValue();
        } else {
            iSwigValue = ILASDKError.kILAModelDownloadFailure.swigValue();
        }
        ILASDKError iLASDKError = ILASDKError.kILASucc;
        if (iSwigValue == iLASDKError.swigValue()) {
            return iLASDKError;
        }
        ILASDKError iLASDKError2 = ILASDKError.kILAModelDownloadFailure;
        if (iSwigValue == iLASDKError2.swigValue()) {
            return iLASDKError2;
        }
        ILASDKError iLASDKError3 = ILASDKError.kILAModelDownloading;
        if (iSwigValue != iLASDKError3.swigValue()) {
            iLASDKError3 = ILASDKError.kILAModelInvalidate;
            if (iSwigValue != iLASDKError3.swigValue()) {
                return iLASDKError2;
            }
        }
        return iLASDKError3;
    }

    @Override // X.InterfaceC1867830yb4
    public final int LIZ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Scan scan = LJIIIIZZ;
        if (scan != null) {
            return scan.CancelTask(taskId);
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public final SearchResultEx LJIILIIL(SearchQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        Search search = LJIIIZ;
        if (search != null) {
            SearchResultEx searchResultExSearchWithQuery = search.SearchWithQuery(query, null);
            Intrinsics.checkNotNullExpressionValue(searchResultExSearchWithQuery, "checkNotNull(search).SearchWithQuery(query, null)");
            return searchResultExSearchWithQuery;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public final StringAssetMap LJIIIIZZ(List<String> assetIds) {
        Intrinsics.checkNotNullParameter(assetIds, "assetIds");
        Scan scan = LJIIIIZZ;
        if (scan != null) {
            StringVector stringVector = new StringVector();
            stringVector.addAll(assetIds);
            StringAssetMap stringAssetMapQueryAsset = scan.QueryAsset(stringVector);
            Intrinsics.checkNotNullExpressionValue(stringAssetMapQueryAsset, "checkNotNull(scan).Query…dAll(assetIds)\n        })");
            return stringAssetMapQueryAsset;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public static boolean LJIILJJIL(Context context) {
        Context applicationContext;
        Object objCreateFailure;
        synchronized (LJI) {
            boolean z = LJFF;
            if (z) {
                return z;
            }
            if (context == null) {
                applicationContext = null;
            } else {
                applicationContext = context.getApplicationContext();
            }
            LJ = applicationContext;
            int i = 0;
            if (applicationContext == null) {
                return false;
            }
            try {
                String[] strArr = LIZJ;
                int length = strArr.length;
                int i2 = 0;
                while (i2 < length) {
                    String str = strArr[i2];
                    i2++;
                    Librarian.LJFF(str, true, LJ);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ila.in.ILASDKImpl", "tryPreLoadLibraries", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                String[] strArr2 = LIZJ;
                int length2 = strArr2.length;
                boolean z2 = false;
                while (i < length2) {
                    String str2 = strArr2[i];
                    i++;
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str2);
                        if (!z2) {
                            LJFF = true;
                        }
                    } finally {
                        try {
                        } catch (Throwable th2) {
                        }
                    }
                }
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                LJFF = true;
            }
            Result.m1873isSuccessimpl(objCreateFailure);
            return LJFF;
        }
    }

    public static int LJII(C1867820yb3 config) throws IOException {
        Object objCreateFailure;
        Object objCreateFailure2;
        String canonicalPath;
        ModelManager modelManager;
        InputStream inputStreamOpen;
        Intrinsics.checkNotNullParameter(config, "config");
        ILASDKError iLASDKError = ILASDKError.kILASucc;
        Context applicationContext = config.LIZ.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "config.context.applicationContext");
        LIZLLL = applicationContext;
        InterfaceC1775500wC9 interfaceC1775500wC9 = config.LJIJI;
        try {
            int i = 4;
            if (config.LJIIZILJ) {
                String[] strArr = LIZJ;
                int length = strArr.length;
                int i2 = 0;
                while (i2 < length) {
                    String str = strArr[i2];
                    i2++;
                    if (interfaceC1775500wC9 != null) {
                        interfaceC1775500wC9.print(4, "ILASDK", Intrinsics.stringPlus("loadLibrary ", str));
                    }
                    Context context = LIZLLL;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appContext");
                        context = null;
                    }
                    Librarian.LJFF(str, true, context);
                }
            } else {
                String[] strArr2 = LIZJ;
                int length2 = strArr2.length;
                int i3 = 0;
                boolean z = false;
                while (i3 < length2) {
                    String str2 = strArr2[i3];
                    i3++;
                    if (interfaceC1775500wC9 != null) {
                        try {
                            interfaceC1775500wC9.print(i, "ILASDK", Intrinsics.stringPlus("loadLibrary ", str2));
                        } catch (Throwable th) {
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.ila.in.ILASDKImpl", "lolib3", "java/lang/Throwable", ProfileManager.VERSION);
                                if (interfaceC1775500wC9 != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("loadLibrary ");
                                    sb.append(str2);
                                    sb.append(" failed!!!, skip ~~ error message: ");
                                    sb.append((Object) th.getMessage());
                                    interfaceC1775500wC9.print(3, "ILASDK", StringBuilderCache.release(sb));
                                }
                                z = true;
                                i = 4;
                            } catch (Throwable th2) {
                                if (!z) {
                                    synchronized (LJI) {
                                        LJFF = true;
                                    }
                                }
                                throw th2;
                            }
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str2);
                    if (z) {
                        continue;
                    } else {
                        synchronized (LJI) {
                            LJFF = true;
                        }
                    }
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.ila.in.ILASDKImpl", "lolib3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null && interfaceC1775500wC9 != null) {
            interfaceC1775500wC9.print(3, "ILASDK", Intrinsics.stringPlus("loadLibraries failed!!!, message: ", thM1869exceptionOrNullimpl.getMessage()));
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            if (interfaceC1775500wC9 != null) {
                interfaceC1775500wC9.print(3, "ILASDK", "loadLibraries success!!!");
            }
            synchronized (LJI) {
                LJFF = true;
            }
        }
        if (!Result.m1873isSuccessimpl(objCreateFailure)) {
            return ILASDKError.kILAAndroidLoadSoFailed.swigValue();
        }
        C1775490wC8 c1775490wC8 = new C1775490wC8(config.LJIJI);
        LJIIJJI = c1775490wC8;
        ILASDKDouyin.UpdateLoggerDelegate(c1775490wC8);
        InterfaceC1775990wCw interfaceC1775990wCw = config.LJIJJLI;
        if (interfaceC1775990wCw != null) {
            C1775980wCv c1775980wCv = new C1775980wCv(interfaceC1775990wCw);
            LJIJI = c1775980wCv;
            ILASDKDouyin.UpdateABSettingDelegate(c1775980wCv);
        } else {
            InterfaceC1775500wC9 interfaceC1775500wC92 = config.LJIJI;
            if (interfaceC1775500wC92 != null) {
                interfaceC1775500wC92.print(6, "ILASDK", "not init ab setting delegate!!!!");
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        LIZIZ.getClass();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(LJI()).getAbsolutePath());
        sb2.append((Object) File.separator);
        sb2.append("search");
        String strRelease = StringBuilderCache.release(sb2);
        File file = new File(strRelease);
        if (!file.exists()) {
            file.mkdirs();
        }
        LJIIJ = strRelease;
        try {
            Context context2 = LIZLLL;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context2 = null;
            }
            inputStreamOpen = context2.getApplicationContext().getAssets().open("js_clip128_v1.0.model");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "appContext.applicationCo…(\"js_clip128_v1.0.model\")");
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.ila.in.ILASDKImpl", "copySearchModels", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th4);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(LJIIJ, "js_clip128_v1.0.model"));
            try {
                byte[] bArr = new byte[32768];
                while (true) {
                    int i4 = inputStreamOpen.read(bArr);
                    if (i4 == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i4);
                }
                fileOutputStream.flush();
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(inputStreamOpen, null);
                objCreateFailure2 = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure2);
                Result.m1869exceptionOrNullimpl(objCreateFailure2);
                Config config2 = new Config(config.LJIIIIZZ, config.LIZIZ);
                config2.setApp_name_(config.LIZJ);
                config2.setApp_version_(config.LIZLLL);
                config2.setDevice_id_(config.LJ);
                config2.setDevice_name_(config.LJI);
                config2.setDevice_type_(config.LJFF);
                config2.setIs_rough(config.LJIILL);
                config2.setCv_thread_num_(config.LJIIL);
                config2.setDecode_queue_length_(config.LJIIJ);
                config2.setVideo_max_frame_(config.LJIIJJI);
                config2.setFrame_height_(config.LJIILJJIL);
                config2.setFrame_width_(config.LJIILIIL);
                LIZIZ.getClass();
                File parentFile = LJI().getDatabasePath("foo").getParentFile();
                if (parentFile == null) {
                    canonicalPath = null;
                } else {
                    canonicalPath = parentFile.getCanonicalPath();
                }
                String str3 = File.separator;
                config2.setDb_path_(Intrinsics.stringPlus(canonicalPath, str3));
                config2.setSearch_model_path_(Intrinsics.stringPlus(LJIIJ, str3));
                config2.setAuto_trigger_scan_(config.LJIIIZ);
                config2.setModel_cache_dir_(config.LJII);
                config2.setEnable_strategy_(config.LJIILLIIL);
                LJII = config2;
                LJIILIIL = new C1776000wCx(config.LJIJJ);
                LJIILJJIL = new C1808670x3e();
                LJIILLIIL = new C1867980ybJ();
                LJIIL = new C1775920wCp();
                LJIJJ = new C1867920ybD();
                LJIILL = new C1776120wD9();
                LJIIZILJ = new C1867660yan();
                LJIJ = new ModelManager(new C1776040wD1(config.LJIJ));
                ILASDKDouyin.UpdateTeaDelegate(LJIILIIL);
                ILASDKDouyin.UpdateMonitorDelegate(LJIILJJIL);
                C1148550fsw c1148550fsw = C1867940ybF.LIZIZ;
                c1148550fsw.LIZ().LIZ = config;
                ILASDKDouyin.UpdateNetworkDelegate(c1148550fsw.LIZ());
                Scan scanCreateScan = ILASDKDouyin.CreateScan(LJII, LJIJ);
                LJIIIIZZ = scanCreateScan;
                if (scanCreateScan != null) {
                    scanCreateScan.UpdateAssetCmp(LJIILLIIL);
                    scanCreateScan.UpdateDecodeAsset(LJIIL);
                    scanCreateScan.UpdateExtraFrame(LJIIZILJ);
                    scanCreateScan.UpdateReadAssetLatLng(LJIILL);
                    if (ABSettingManager.instance().EnableDownloadModelScene() && (modelManager = LJIJ) != null) {
                        modelManager.LJFF();
                    }
                }
                C1775490wC8 c1775490wC82 = LJIIJJI;
                if (c1775490wC82 != null) {
                    c1775490wC82.Log(LogSeverity.kLogInfo.swigValue(), "ILASDK", Intrinsics.stringPlus("init scan: ", LJIIIIZZ));
                }
                Scan scan = LJIIIIZZ;
                if (scan == null) {
                    return ILASDKError.kILAAndroidScanNullPtr.swigValue();
                }
                Search searchCreateSearch = ILASDKDouyin.CreateSearch(LJII, scan);
                LJIIIZ = searchCreateSearch;
                if (searchCreateSearch == null) {
                    ILASDKError iLASDKError2 = ILASDKError.kILAAndroidSearchNullPtr;
                    C1775490wC8 c1775490wC83 = LJIIJJI;
                    if (c1775490wC83 != null) {
                        c1775490wC83.Log(LogSeverity.kLogError.swigValue(), "ILASDK", Intrinsics.stringPlus("initSearch fail status: ", iLASDKError2));
                    }
                    return iLASDKError2.swigValue();
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ILASDKImpl$removeOldDBFile$1(null), 2, null);
                C1775490wC8 c1775490wC84 = LJIIJJI;
                if (c1775490wC84 != null) {
                    c1775490wC84.print(LogSeverity.kLogInfo.swigValue(), "ILASDK", "init complete!");
                    return iLASDKError.swigValue();
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            } finally {
                th = th;
            }
        } finally {
            th = th;
        }
    }

    @Override // X.InterfaceC1867830yb4
    public final void LIZLLL(Function0<Unit> function0, Function1<? super Exception, Unit> function1) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ILASDKImpl$downloadModels$1(function0, function1, null), 2, null);
    }

    public final StringVector LJFF(StringVector assetIds, float f) {
        Intrinsics.checkNotNullParameter(assetIds, "assetIds");
        Scan scan = LJIIIIZZ;
        if (scan != null) {
            StringVector stringVectorFilterSimilarity = scan.FilterSimilarity(assetIds, f);
            Intrinsics.checkNotNullExpressionValue(stringVectorFilterSimilarity, "checkNotNull(scan).Filte…rity(assetIds, threshold)");
            return stringVectorFilterSimilarity;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public final FaceClusterVector LJIIJJI(IntVector clusterIds, int i) {
        Intrinsics.checkNotNullParameter(clusterIds, "clusterIds");
        Search search = LJIIIZ;
        if (search != null) {
            FaceClusterVector faceClusterVectorSearchFaceCluster = search.SearchFaceCluster(clusterIds, i);
            Intrinsics.checkNotNullExpressionValue(faceClusterVectorSearchFaceCluster, "checkNotNull(search).Sea…er(clusterIds, assetSize)");
            return faceClusterVectorSearchFaceCluster;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public final TimeClusterVector LJIIL(int i, List timeClusterName) {
        Intrinsics.checkNotNullParameter(timeClusterName, "timeClusterName");
        Search search = LJIIIZ;
        if (search != null) {
            TimeClusterVector timeClusterVectorSearchTimeCluster = search.SearchTimeCluster(new StringVector(timeClusterName), i);
            Intrinsics.checkNotNullExpressionValue(timeClusterVectorSearchTimeCluster, "checkNotNull(search).Sea…ClusterName), filterSize)");
            return timeClusterVectorSearchTimeCluster;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public final MomentVector LJIIIZ(String momentKey, MomentOrderType orderType, boolean z) {
        Intrinsics.checkNotNullParameter(momentKey, "momentKey");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        Scan scan = LJIIIIZZ;
        if (scan != null) {
            MomentVector momentVectorQueryMoment = scan.QueryMoment(momentKey, orderType, z);
            Intrinsics.checkNotNullExpressionValue(momentVectorQueryMoment, "checkNotNull(scan).Query…ntKey, orderType, isLike)");
            return momentVectorQueryMoment;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // X.InterfaceC1867830yb4
    public final String LIZJ(AssetVector assets, C1867690yaq scanTaskParams, final AbstractC1867680yap onProgress, final AbstractC1867800yb1 onFinish) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(scanTaskParams, "scanTaskParams");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        final ExtraFrameDelegate extraDelegate = scanTaskParams.getExtra_frame_();
        AbstractC1867800yb1 abstractC1867800yb1 = new AbstractC1867800yb1() { // from class: X.0yb2
            @Override // X.AbstractC1867800yb1
            public final void LIZ(int i, StringVector result, StringIntMap failed) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(failed, "failed");
                onFinish.LIZ(i, result, failed);
                C1867780yaz c1867780yaz = C1867780yaz.LIZ;
                ExtraFrameDelegate extraDelegate2 = extraDelegate;
                Intrinsics.checkNotNullExpressionValue(extraDelegate2, "extraDelegate");
                Object[] objArr = {extraDelegate2, onProgress, onFinish, this};
                c1867780yaz.getClass();
                C1867780yaz.LIZIZ(objArr);
            }
        };
        C1867780yaz c1867780yaz = C1867780yaz.LIZ;
        Intrinsics.checkNotNullExpressionValue(extraDelegate, "extraDelegate");
        c1867780yaz.getClass();
        C1867780yaz.LIZ(extraDelegate, onProgress, onFinish, abstractC1867800yb1);
        Scan scan = LJIIIIZZ;
        if (scan != null) {
            String strCVRecognize = scan.CVRecognize(assets, scanTaskParams, onProgress, abstractC1867800yb1);
            Intrinsics.checkNotNullExpressionValue(strCVRecognize, "checkNotNull(scan).CVRec…nProgress, finishWrapper)");
            return strCVRecognize;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public final void LJ(AssetVector assets, MomentConfigVector strategies, C676560QYx progress, AbstractC1867850yb6 finish, int i) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(strategies, "strategies");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(finish, "finish");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ILASDKImpl$aggregate$1(strategies, progress, finish, assets, i, false, null), 2, null);
    }
}
