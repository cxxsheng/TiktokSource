package com.tt.miniapp.jsbridge;

import X.C473130IaC;
import android.app.Application;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.jsworker.WorkerPrefetchSetting;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.ALambdaS11S1310000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS244S1100000_11;
import kotlin.jvm.internal.ALambdaS56S2200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS632S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class JsRuntimeCache {
    public static JsWorker mJsWorker;
    public static TMARuntime mLiveInteractRuntime;
    public static List<Pair<MiniAppFileDao, String>> mLiveUnusedPdfCache;
    public static TMARuntime mMergeLynxRuntime;
    public static List<Pair<MiniAppFileDao, String>> mMergeUnusedPdfCache;
    public static TMARuntime mOneJsRuntime;
    public static List<Pair<MiniAppFileDao, String>> mUnusedPdfCache;
    public static final JsRuntimeCache INSTANCE = new JsRuntimeCache();
    public static final String GRAPH = "__GRAPH__";
    public static final Object mOneJscLock = new Object();
    public static final Object mLiveJscLock = new Object();
    public static final Object mMergeJsRuntimeLock = new Object();
    public static boolean canSupportPdfOne = true;
    public static boolean canSupportPdfLive = true;
    public static boolean canSupportPdfMerge = true;
    public static final Lazy allowPdfCount$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(542));
    public static final Object mJsWorkerLock = new Object();
    public static final Lazy enableIdlePreload$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(543));

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TMARuntime.JsRuntimeType.values().length];
            try {
                iArr[TMARuntime.JsRuntimeType.LIVEINTERACT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.j.JsRuntimeCache$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[TMARuntime.JsRuntimeType.MERGELYNX.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.j.JsRuntimeCache$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[TMARuntime.JsRuntimeType.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.j.JsRuntimeCache$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static /* synthetic */ void getAllowPdfCount$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCanSupportPdfLive$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCanSupportPdfMerge$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCanSupportPdfOne$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEnableIdlePreload$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getGRAPH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMJsWorker$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMJsWorkerLock$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMLiveInteractRuntime$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMLiveJscLock$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMLiveUnusedPdfCache$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMMergeJsRuntimeLock$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMMergeLynxRuntime$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMMergeUnusedPdfCache$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMOneJsRuntime$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMOneJscLock$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMUnusedPdfCache$annotations() {
    }

    public final TMARuntime getOneJsRuntime() {
        return mOneJsRuntime;
    }

    @JvmStatic
    public static final void clearJsRuntimeCache() {
        BdpLogger.i("JsRuntimeCache", "clear JsRuntimeCache");
    }

    @JvmStatic
    public static final boolean existWorker() {
        JsWorker jsWorker = mJsWorker;
        if (jsWorker != null && jsWorker.getJsHandler() != null) {
            return true;
        }
        return false;
    }

    public static final int getAllowPdfCount() {
        return ((Number) allowPdfCount$delegate.getValue()).intValue();
    }

    public static final boolean getEnableIdlePreload() {
        return ((Boolean) enableIdlePreload$delegate.getValue()).booleanValue();
    }

    public final BaseBundleModel getPreloadBaseBundle() {
        TMARuntime tMARuntime = mOneJsRuntime;
        if (tMARuntime != null) {
            return tMARuntime.baseBundle;
        }
        return null;
    }

    public final void setLiveInteractRuntime(TMARuntime runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        mLiveInteractRuntime = runtime;
    }

    public final void setOneJsRuntime(TMARuntime runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        mOneJsRuntime = runtime;
    }

    @JvmStatic
    public static final boolean isLynxMergeRuntime(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return BdpAnnieConfig.LIZ(appId);
    }

    public final TMARuntime takeOneJsRuntimeForTest(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return takeOneJsRuntime(fileDao);
    }

    @JvmStatic
    public static final TMARuntime.JsRuntimeType getJSRuntimeType(SchemaInfo schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (schema.isLiveInteractTool()) {
            return TMARuntime.JsRuntimeType.LIVEINTERACT;
        }
        Lazy lazy = BdpAnnieConfig.LIZ;
        if (BdpAnnieConfig.LIZ(schema.getAppId())) {
            return TMARuntime.JsRuntimeType.MERGELYNX;
        }
        return TMARuntime.JsRuntimeType.NORMAL;
    }

    @JvmStatic
    public static final void resetAllDefine(TMARuntime tMARuntime) {
        if (!INSTANCE.isSupportPdf(tMARuntime.getJsRuntimeType())) {
            return;
        }
        tMARuntime.exeInJsc("resetAllDefine", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.JsRuntimeCache.resetAllDefine.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                jsScopedContext.eval("if(typeof resetDefine == 'function'){resetDefine();}", (String) null);
                jsScopedContext.popBoolean();
            }
        }).start();
    }

    public final boolean isSupportPdf(TMARuntime.JsRuntimeType jsRuntimeType) {
        int i = WhenMappings.$EnumSwitchMapping$0[jsRuntimeType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return canSupportPdfOne;
            }
            return canSupportPdfMerge;
        }
        return canSupportPdfLive;
    }

    @JvmStatic
    public static final void doUnusedPdfCache(List<Pair<MiniAppFileDao, String>> list) {
        if (list.isEmpty()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#doUnusedPdfCache cacheList:");
        sb.append(list.size());
        BdpLogger.i("JsRuntimeCache", StringBuilderCache.release(sb));
        Chain.Companion.create().foldJoin(0, new ALambdaS998S0100000_11(list, (List<Pair<MiniAppFileDao, String>>) 54)).start();
    }

    @JvmStatic
    public static final boolean existAvailable(TMARuntime.JsRuntimeType runtimeType) {
        Intrinsics.checkNotNullParameter(runtimeType, "runtimeType");
        int i = WhenMappings.$EnumSwitchMapping$0[runtimeType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (mOneJsRuntime == null) {
                        return false;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (mMergeLynxRuntime == null) {
                return false;
            }
        } else if (mLiveInteractRuntime == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean existReady(TMARuntime.JsRuntimeType runtimeType) {
        Intrinsics.checkNotNullParameter(runtimeType, "runtimeType");
        int i = WhenMappings.$EnumSwitchMapping$0[runtimeType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    TMARuntime tMARuntime = mOneJsRuntime;
                    if (tMARuntime == null || !tMARuntime.isJscReady()) {
                        return false;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                TMARuntime tMARuntime2 = mMergeLynxRuntime;
                if (tMARuntime2 == null || !tMARuntime2.isJscReady()) {
                    return false;
                }
            }
        } else {
            TMARuntime tMARuntime3 = mLiveInteractRuntime;
            if (tMARuntime3 == null || !tMARuntime3.isJscReady()) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final TMARuntime.JsRuntimeType getJSRuntimeType(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        SchemaInfo schemaInfo = fileDao.schema;
        if (schemaInfo != null && schemaInfo.isLiveInteractTool()) {
            return TMARuntime.JsRuntimeType.LIVEINTERACT;
        }
        Lazy lazy = BdpAnnieConfig.LIZ;
        if (BdpAnnieConfig.LIZ(fileDao.metaInfo.appId)) {
            return TMARuntime.JsRuntimeType.MERGELYNX;
        }
        return TMARuntime.JsRuntimeType.NORMAL;
    }

    @JvmStatic
    public static final void preloadJsWorker(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (!WorkerPrefetchSetting.isPreloadWorkerEnable()) {
            return;
        }
        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        miniAppBaseBundleManager.getClass();
        BaseBundleModel baseBundleModelLIZJ = MiniAppBaseBundleManager.LIZJ(application, false);
        JsWorker jsWorker = mJsWorker;
        if (jsWorker != null && jsWorker.getBaseBundle().getBaseBundleModel().getVersionInfo().getUpdateVersionInt() == baseBundleModelLIZJ.getBaseBundleModel().getVersionInfo().getUpdateVersionInt()) {
            return;
        }
        JsWorker jsWorkerTakeJsWorker = takeJsWorker(preloadId, baseBundleModelLIZJ);
        jsWorkerTakeJsWorker.workerReady().map(new ALambdaS948S0100000_11(jsWorkerTakeJsWorker, 532)).start();
    }

    @JvmStatic
    public static final TMARuntime takeLiveJsRuntime(MiniAppFileDao miniAppFileDao) {
        TMARuntime tMARuntime;
        synchronized (mLiveJscLock) {
            tMARuntime = mLiveInteractRuntime;
            mLiveInteractRuntime = null;
            if (tMARuntime != null && tMARuntime.getErrorEvent() == null && (!tMARuntime.newPdfPkgInfo.isEmpty())) {
                if (tMARuntime.newPdfPkgInfo.get(miniAppFileDao.cachePkgId) == null) {
                    resetAllDefine(tMARuntime);
                }
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, PdfEvalInfo>> it = tMARuntime.newPdfPkgInfo.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, PdfEvalInfo> next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
                    Map.Entry<String, PdfEvalInfo> entry = next;
                    if (!Intrinsics.areEqual(entry.getKey(), miniAppFileDao.cachePkgId)) {
                        it.remove();
                        if (!Intrinsics.areEqual(entry.getValue().fileDao.metaInfo.appId, miniAppFileDao.metaInfo.appId) && !entry.getValue().migration) {
                            Iterator<String> it2 = entry.getValue().paths.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(TuplesKt.to(entry.getValue().fileDao, it2.next()));
                            }
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    mLiveUnusedPdfCache = arrayList;
                }
            }
        }
        return tMARuntime;
    }

    @JvmStatic
    public static final TMARuntime takeMergeJsRuntime(MiniAppFileDao miniAppFileDao) {
        TMARuntime tMARuntime;
        synchronized (mMergeJsRuntimeLock) {
            tMARuntime = mMergeLynxRuntime;
            mMergeLynxRuntime = null;
            if (tMARuntime != null && tMARuntime.getErrorEvent() == null && (!tMARuntime.newPdfPkgInfo.isEmpty())) {
                if (tMARuntime.newPdfPkgInfo.get(miniAppFileDao.cachePkgId) == null) {
                    resetAllDefine(tMARuntime);
                }
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, PdfEvalInfo>> it = tMARuntime.newPdfPkgInfo.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, PdfEvalInfo> next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
                    Map.Entry<String, PdfEvalInfo> entry = next;
                    if (!Intrinsics.areEqual(entry.getKey(), miniAppFileDao.cachePkgId)) {
                        it.remove();
                        if (!Intrinsics.areEqual(entry.getValue().fileDao.metaInfo.appId, miniAppFileDao.metaInfo.appId) && !entry.getValue().migration) {
                            Iterator<String> it2 = entry.getValue().paths.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(TuplesKt.to(entry.getValue().fileDao, it2.next()));
                            }
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    mMergeUnusedPdfCache = arrayList;
                }
            }
        }
        return tMARuntime;
    }

    @JvmStatic
    public static final TMARuntime takeOneJsRuntime(MiniAppFileDao miniAppFileDao) {
        TMARuntime tMARuntime;
        synchronized (mOneJscLock) {
            tMARuntime = mOneJsRuntime;
            mOneJsRuntime = null;
            if (tMARuntime != null && tMARuntime.getErrorEvent() == null && (!tMARuntime.newPdfPkgInfo.isEmpty())) {
                PdfEvalInfo pdfEvalInfo = tMARuntime.newPdfPkgInfo.get(miniAppFileDao.cachePkgId);
                if (pdfEvalInfo == null || !pdfEvalInfo.fileDao.metaInfo.isLatestMeta()) {
                    resetAllDefine(tMARuntime);
                }
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, PdfEvalInfo>> it = tMARuntime.newPdfPkgInfo.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, PdfEvalInfo> next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
                    Map.Entry<String, PdfEvalInfo> entry = next;
                    if (!Intrinsics.areEqual(entry.getKey(), miniAppFileDao.cachePkgId)) {
                        it.remove();
                        if (!Intrinsics.areEqual(entry.getValue().fileDao.metaInfo.appId, miniAppFileDao.metaInfo.appId) && !entry.getValue().migration) {
                            Iterator<String> it2 = entry.getValue().paths.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(TuplesKt.to(entry.getValue().fileDao, it2.next()));
                            }
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    mUnusedPdfCache = arrayList;
                }
            }
        }
        return tMARuntime;
    }

    private final boolean baseBundleVersionMatch(JsRuntime jsRuntime, BaseBundleModel baseBundleModel) {
        return Intrinsics.areEqual(C473130IaC.LIZ(jsRuntime.baseBundle), C473130IaC.LIZ(baseBundleModel));
    }

    public final List<Pair<String, String>> pdfJsToIndexForTest(List<Pair<String, String>> jsNameList, JSONObject pdfConfigJson) {
        Intrinsics.checkNotNullParameter(jsNameList, "jsNameList");
        Intrinsics.checkNotNullParameter(pdfConfigJson, "pdfConfigJson");
        return pdfJsToIndex(jsNameList, pdfConfigJson);
    }

    public final void refreshJsWorkerByBaseBundle(String preloadId, BaseBundleModel baseBundle) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        if (mJsWorker == null) {
            return;
        }
        preloadJsWorker(preloadId);
    }

    public final void setSupportPdf(TMARuntime.JsRuntimeType jsRuntimeType, boolean z) {
        int i = WhenMappings.$EnumSwitchMapping$0[jsRuntimeType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                canSupportPdfOne = z;
                return;
            } else {
                canSupportPdfMerge = z;
                return;
            }
        }
        canSupportPdfLive = z;
    }

    @JvmStatic
    public static final JsWorker createWorker(String str, BaseBundleModel baseBundleModel) {
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        BdpPreloadTimelineUtil.workerCreatedStart(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createWorker baseBundle=");
        sb.append(baseBundleModel.getBaseBundleModel().getVersionInfo().getUpdateVersionInt());
        BdpLogger.i("JsRuntimeCache", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(context, "context");
        JsWorker jsWorker = new JsWorker(context, baseBundleModel);
        jsWorker.setPreloadId(str);
        return jsWorker;
    }

    @JvmStatic
    public static final List<Pair<String, String>> pdfJsToIndex(List<Pair<String, String>> list, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) pair.getFirst();
            Object second = pair.getSecond();
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, str);
            int length = jSONArray.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (Intrinsics.areEqual(second, JSONArrayProtectorUtils.getString(jSONArray, i))) {
                    arrayList.add(TuplesKt.to(str, String.valueOf(i)));
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final JsWorker takeJsWorker(String preloadId, BaseBundleModel baseBundleModel) {
        Long lValueOf;
        JsWorker jsWorkerCreateWorker;
        JsWorker jsWorker;
        IBaseBundleVersionInfo versionInfo;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("takeJsWorker baseBundle=");
        if (baseBundleModel != null && (versionInfo = baseBundleModel.getBaseBundleModel().getVersionInfo()) != null) {
            lValueOf = Long.valueOf(versionInfo.getUpdateVersionInt());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("JsRuntimeCache", objArr);
        JsWorker jsWorker2 = mJsWorker;
        if (jsWorker2 != null && jsWorker2.canReleaseWorker(false)) {
            jsWorker2.release();
            mJsWorker = null;
        }
        if (baseBundleModel != null && (jsWorker = mJsWorker) != null) {
            if (jsWorker.getBaseBundle().getBaseBundleModel().getVersionInfo().getUpdateVersionInt() == baseBundleModel.getBaseBundleModel().getVersionInfo().getUpdateVersionInt()) {
                return jsWorker;
            }
            mJsWorker = null;
            if (jsWorker.canReleaseWorker(true)) {
                jsWorker.release();
            }
            BdpLogger.i("JsRuntimeCache", "takeJsWorker baseBundle not match");
        }
        JsWorker jsWorker3 = mJsWorker;
        if (jsWorker3 == null) {
            synchronized (mJsWorkerLock) {
                jsWorkerCreateWorker = mJsWorker;
                if (jsWorkerCreateWorker == null) {
                    if (baseBundleModel == null) {
                        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
                        Application application = BdpBaseApp.getApplication();
                        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
                        miniAppBaseBundleManager.getClass();
                        baseBundleModel = MiniAppBaseBundleManager.LIZJ(application, false);
                    }
                    jsWorkerCreateWorker = createWorker(preloadId, baseBundleModel);
                    mJsWorker = jsWorkerCreateWorker;
                }
            }
            return jsWorkerCreateWorker;
        }
        return jsWorker3;
    }

    private final void foundIndexJsDependAllJs(List<Pair<String, String>> list, JSONObject jSONObject, LinkedHashMap<String, Pair<String, Integer>> linkedHashMap) {
        while (!list.isEmpty()) {
            list = foundIndexJsDependJs(list, jSONObject, linkedHashMap);
        }
    }

    public final List<Pair<String, String>> foundIndexJsDependJsForTest(List<Pair<String, String>> indexJsList, JSONObject graph, LinkedHashMap<String, Pair<String, Integer>> dependJsMap) {
        Intrinsics.checkNotNullParameter(indexJsList, "indexJsList");
        Intrinsics.checkNotNullParameter(graph, "graph");
        Intrinsics.checkNotNullParameter(dependJsMap, "dependJsMap");
        return foundIndexJsDependJs(indexJsList, graph, dependJsMap);
    }

    public final List<Pair<String, byte[]>> indexJsMapToByteDataForTest(JSONObject moduleJson, LinkedHashMap<String, Pair<String, Integer>> indexJsMap, MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(moduleJson, "moduleJson");
        Intrinsics.checkNotNullParameter(indexJsMap, "indexJsMap");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return indexJsMapToByteData(moduleJson, indexJsMap, fileDao);
    }

    @JvmStatic
    public static final TMARuntime createDebugRuntime(MiniAppFileDao miniAppFileDao, BaseBundleModel baseBundleModel, boolean z) {
        TMARuntime tMARuntimeCreate = TMARuntime.Companion.create(miniAppFileDao.LIZ, baseBundleModel, true, z, "", getJSRuntimeType(miniAppFileDao), PreloadEntryType.Launch.INSTANCE);
        tMARuntimeCreate.bindMiniFileDao(miniAppFileDao);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.join(new ALambdaS948S0100000_11(tMARuntimeCreate, 529)).map(AFLambdaS424S0000000_11.get$arr$(BuildConfig.VERSION_CODE)).certain(new ALambdaS998S0100000_11(tMARuntimeCreate, 53)).start();
        return tMARuntimeCreate;
    }

    @JvmStatic
    public static final TMARuntime getOrCreateLiveJsc(String str, PreloadEntryType preloadEntryType, BaseBundleModel baseBundleModel) {
        TMARuntime tMARuntime = mLiveInteractRuntime;
        if (tMARuntime != null) {
            if (baseBundleModel == null || INSTANCE.baseBundleVersionMatch(tMARuntime, baseBundleModel)) {
                return tMARuntime;
            }
        } else {
            tMARuntime = null;
        }
        synchronized (mLiveJscLock) {
            TMARuntime tMARuntime2 = mLiveInteractRuntime;
            if (tMARuntime2 != null) {
                if (baseBundleModel != null) {
                    if (INSTANCE.baseBundleVersionMatch(tMARuntime2, baseBundleModel)) {
                        return tMARuntime2;
                    }
                    tMARuntime = tMARuntime2;
                } else {
                    return tMARuntime2;
                }
            }
            TMARuntime tMARuntimeCreateIdleJsc = createIdleJsc(str, TMARuntime.JsRuntimeType.LIVEINTERACT, preloadEntryType, baseBundleModel);
            if (tMARuntime != null) {
                tMARuntimeCreateIdleJsc.getCreateInfo().setCreateType("rebuild");
                tMARuntimeCreateIdleJsc.getCreateInfo().setPreJsCoreStartTs(tMARuntime.getCreateInfo().getJsCoreStartTs());
                tMARuntimeCreateIdleJsc.getCreateInfo().setPreJsCoreEndTs(tMARuntime.getCreateInfo().getJsCoreEndTs());
            }
            mLiveInteractRuntime = tMARuntimeCreateIdleJsc;
            List<Pair<MiniAppFileDao, String>> list = mLiveUnusedPdfCache;
            mLiveUnusedPdfCache = null;
            TMARuntime tMARuntime3 = mLiveInteractRuntime;
            if (tMARuntime3 != null) {
                tMARuntime3.logInfo("JsRuntimeCache", "#getOrCreateLiveJsc (suc)");
            }
            if (list != null) {
                doUnusedPdfCache(list);
            }
            if (tMARuntime != null) {
                tMARuntime.release();
            }
            return tMARuntimeCreateIdleJsc;
        }
    }

    @JvmStatic
    public static final TMARuntime getOrCreateMergeJsc(String str, PreloadEntryType preloadEntryType, BaseBundleModel baseBundleModel) {
        TMARuntime tMARuntime = mMergeLynxRuntime;
        if (tMARuntime != null) {
            if (baseBundleModel == null || INSTANCE.baseBundleVersionMatch(tMARuntime, baseBundleModel)) {
                return tMARuntime;
            }
        } else {
            tMARuntime = null;
        }
        synchronized (mMergeJsRuntimeLock) {
            TMARuntime tMARuntime2 = mMergeLynxRuntime;
            if (tMARuntime2 != null) {
                if (baseBundleModel != null) {
                    if (INSTANCE.baseBundleVersionMatch(tMARuntime2, baseBundleModel)) {
                        return tMARuntime2;
                    }
                    tMARuntime = tMARuntime2;
                } else {
                    return tMARuntime2;
                }
            }
            TMARuntime tMARuntimeCreateIdleJsc = createIdleJsc(str, TMARuntime.JsRuntimeType.MERGELYNX, preloadEntryType, baseBundleModel);
            mMergeLynxRuntime = tMARuntimeCreateIdleJsc;
            List<Pair<MiniAppFileDao, String>> list = mMergeUnusedPdfCache;
            mMergeUnusedPdfCache = null;
            TMARuntime tMARuntime3 = mMergeLynxRuntime;
            if (tMARuntime3 != null) {
                tMARuntime3.logInfo("JsRuntimeCache", "#getOrCreateOneJsc (suc)");
            }
            if (list != null) {
                doUnusedPdfCache(list);
            }
            if (tMARuntime != null) {
                tMARuntime.release();
            }
            return tMARuntimeCreateIdleJsc;
        }
    }

    @JvmStatic
    public static final TMARuntime getOrCreateOneJsc(String str, PreloadEntryType preloadEntryType, BaseBundleModel baseBundleModel) {
        TMARuntime tMARuntime = mOneJsRuntime;
        if (tMARuntime != null) {
            if (baseBundleModel == null || INSTANCE.baseBundleVersionMatch(tMARuntime, baseBundleModel)) {
                return tMARuntime;
            }
        } else {
            tMARuntime = null;
        }
        synchronized (mOneJscLock) {
            TMARuntime tMARuntime2 = mOneJsRuntime;
            if (tMARuntime2 != null) {
                if (baseBundleModel != null) {
                    if (INSTANCE.baseBundleVersionMatch(tMARuntime2, baseBundleModel)) {
                        return tMARuntime2;
                    }
                    tMARuntime = tMARuntime2;
                } else {
                    return tMARuntime2;
                }
            }
            TMARuntime tMARuntimeCreateIdleJsc = createIdleJsc(str, TMARuntime.JsRuntimeType.NORMAL, preloadEntryType, baseBundleModel);
            if (tMARuntime != null) {
                tMARuntimeCreateIdleJsc.getCreateInfo().setCreateType("rebuild");
                tMARuntimeCreateIdleJsc.getCreateInfo().setPreJsCoreStartTs(tMARuntime.getCreateInfo().getJsCoreStartTs());
                tMARuntimeCreateIdleJsc.getCreateInfo().setPreJsCoreEndTs(tMARuntime.getCreateInfo().getJsCoreEndTs());
            }
            mOneJsRuntime = tMARuntimeCreateIdleJsc;
            List<Pair<MiniAppFileDao, String>> list = mUnusedPdfCache;
            mUnusedPdfCache = null;
            TMARuntime tMARuntime3 = mOneJsRuntime;
            if (tMARuntime3 != null) {
                tMARuntime3.logInfo("JsRuntimeCache", "#getOrCreateOneJsc (suc)");
            }
            if (list != null) {
                doUnusedPdfCache(list);
            }
            if (tMARuntime != null) {
                tMARuntime.release();
            }
            return tMARuntimeCreateIdleJsc;
        }
    }

    @JvmStatic
    public static final List<Pair<String, byte[]>> indexJsMapToByteData(JSONObject jSONObject, LinkedHashMap<String, Pair<String, Integer>> linkedHashMap, MiniAppFileDao miniAppFileDao) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Pair<String, Integer>> entry : linkedHashMap.entrySet()) {
            String first = entry.getValue().getFirst();
            int iIntValue = entry.getValue().getSecond().intValue();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(first);
            if (jSONArrayOptJSONArray != null) {
                String jsFullName = jSONArrayOptJSONArray.optString(iIntValue);
                Intrinsics.checkNotNullExpressionValue(jsFullName, "jsFullName");
                byte[] fileData = miniAppFileDao.getPkgReaderAndCached(miniAppFileDao.getPkgInfoDependByFilePath(jsFullName)).getFileData(jsFullName);
                if (fileData != null) {
                    arrayList.add(TuplesKt.to(jsFullName, fileData));
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final Chain<Unit> preloadAllPdf(final String pagePath, final MiniAppFileDao fileDao, String preloadId) {
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Chain chainFoldJoin = preloadPdf(pagePath, fileDao, preloadId, PreloadEntryType.PreloadApp.INSTANCE, false).map(new Function2<Flow, Unit, List<? extends Pair<? extends String, ? extends Integer>>>() { // from class: com.tt.miniapp.jsbridge.JsRuntimeCache.preloadAllPdf.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends Pair<? extends String, ? extends Integer>> invoke(Flow flow, Unit unit) throws Event {
                Flow map = flow;
                Unit it = unit;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                Intrinsics.checkNotNullParameter(it, "it");
                MiniAppMetaInfo miniAppMetaInfo = fileDao.metaInfo;
                String launchPath = pagePath;
                miniAppMetaInfo.getClass();
                Intrinsics.checkNotNullParameter(launchPath, "launchPath");
                List list = (List) ((Map) miniAppMetaInfo.LJJIZ.getValue()).get(launchPath);
                if (list != null && (!list.isEmpty())) {
                    ArrayList arrayList = new ArrayList();
                    long jMin = Math.min(100L, Math.max(0L, Math.round(LaunchRoutePreloadSetting.getThresholdRatio() * 100)));
                    for (Object obj : list) {
                        if (((Number) ((Pair) obj).getSecond()).intValue() >= jMin) {
                            arrayList.add(obj);
                        }
                    }
                    if (LaunchRoutePreloadSetting.getPreloadFirst()) {
                        return CollectionsKt__CollectionsJVMKt.listOf(arrayList.get(0));
                    }
                    return arrayList;
                }
                throw new Event("no launch route path");
            }
        }).foldJoin(0, new ALambdaS244S1100000_11(fileDao, preloadId, 3));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(191);
        return chainFoldJoin.catchJava(Event.class, new ICnCall() { // from class: com.tt.miniapp.jsbridge.JsRuntimeCache$preloadAllPdf$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Event param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        });
    }

    @JvmStatic
    public static final void preloadIdleJsc(String preloadId, TMARuntime.JsRuntimeType jsRuntimeType, PreloadEntryType entryType) {
        int i;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        if (!getEnableIdlePreload()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#preloadIdleJsc start jsRuntimeType=");
        sb.append(jsRuntimeType);
        sb.append(" preloadId: ");
        sb.append(preloadId);
        BdpLogger.i("JsRuntimeCache", StringBuilderCache.release(sb));
        if (jsRuntimeType == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[jsRuntimeType.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                getOrCreateOneJsc(preloadId, entryType, null);
                return;
            } else {
                getOrCreateMergeJsc(preloadId, entryType, null);
                return;
            }
        }
        getOrCreateLiveJsc(preloadId, entryType, null);
    }

    @JvmStatic
    public static final List<Pair<String, String>> foundIndexJsDependJs(List<Pair<String, String>> list, JSONObject jSONObject, LinkedHashMap<String, Pair<String, Integer>> linkedHashMap) {
        Object obj;
        String index;
        ArrayList arrayList = new ArrayList();
        for (Pair<String, String> pair : list) {
            String first = pair.getFirst();
            JSONArray jSONArrayOptJSONArray = JSONObjectProtectorUtils.getJSONObject(jSONObject, first).optJSONArray(pair.getSecond());
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String pkgAndIndex = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(pkgAndIndex, "item");
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) pkgAndIndex, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() == 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(first);
                        sb.append(':');
                        sb.append(pkgAndIndex);
                        String strRelease = StringBuilderCache.release(sb);
                        obj = first;
                        index = pkgAndIndex;
                        pkgAndIndex = strRelease;
                    } else if (listSplit$default.size() == 2) {
                        obj = listSplit$default.get(0);
                        index = (String) listSplit$default.get(1);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("error dependJs ");
                        sb2.append(pkgAndIndex);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                    }
                    if (!linkedHashMap.containsKey(pkgAndIndex)) {
                        Intrinsics.checkNotNullExpressionValue(pkgAndIndex, "pkgAndIndex");
                        Intrinsics.checkNotNullExpressionValue(index, "index");
                        linkedHashMap.put(pkgAndIndex, TuplesKt.to(obj, Integer.valueOf(Integer.parseInt(index))));
                        arrayList.add(TuplesKt.to(obj, index));
                    }
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final void refreshJscByBaseBundle(String preloadId, PreloadEntryType entryType, BaseBundleModel baseBundle) {
        TMARuntime tMARuntime;
        TMARuntime tMARuntime2;
        TMARuntime tMARuntime3;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        if (!getEnableIdlePreload()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#refreshJscByBaseBundle with baseBundle ");
        sb.append(C473130IaC.LIZ(baseBundle));
        sb.append(' ');
        sb.append(baseBundle.getBaseBundleModel().getVersionInfo().isUrgent());
        BdpLogger.i("JsRuntimeCache", StringBuilderCache.release(sb));
        synchronized (mLiveJscLock) {
            tMARuntime = mLiveInteractRuntime;
        }
        if (tMARuntime != null) {
            INSTANCE.refreshJscAndPreloadPdf(tMARuntime, preloadId, TMARuntime.JsRuntimeType.LIVEINTERACT, entryType, baseBundle);
        }
        synchronized (mOneJscLock) {
            tMARuntime2 = mOneJsRuntime;
        }
        if (tMARuntime2 != null) {
            INSTANCE.refreshJscAndPreloadPdf(tMARuntime2, preloadId, TMARuntime.JsRuntimeType.NORMAL, entryType, baseBundle);
        }
        synchronized (mMergeJsRuntimeLock) {
            tMARuntime3 = mMergeLynxRuntime;
        }
        if (tMARuntime3 != null) {
            INSTANCE.refreshJscAndPreloadPdf(tMARuntime3, preloadId, TMARuntime.JsRuntimeType.MERGELYNX, entryType, baseBundle);
        }
    }

    @JvmStatic
    public static final List<Pair<String, byte[]>> getPdfJsList(String str, MiniAppFileDao miniAppFileDao, AtomicBoolean atomicBoolean) throws CancelEvent {
        MiniAppPkgInfo[] pkgInfoDependByPageUrl = miniAppFileDao.getPkgInfoDependByPageUrl(str);
        byte[] fileData = miniAppFileDao.getPkgReaderAndCached(miniAppFileDao.getMainPkgInfoDepend()).getFileData("preload-modules.json");
        if (fileData != null) {
            JSONObject jSONObject = new JSONObject(new String(fileData, Charsets.UTF_8));
            int i = 0;
            if (jSONObject.has(GRAPH)) {
                atomicBoolean.set(true);
                ArrayList arrayList = new ArrayList();
                int length = pkgInfoDependByPageUrl.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    MiniAppPkgInfo miniAppPkgInfo = pkgInfoDependByPageUrl[i];
                    if (miniAppPkgInfo.isMain) {
                        arrayList.add(TuplesKt.to(miniAppPkgInfo.root, "app.js"));
                        break;
                    }
                    i++;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(".js");
                String strRelease = StringBuilderCache.release(sb);
                arrayList.add(TuplesKt.to(miniAppFileDao.getPkgInfoDependByFilePath(strRelease).root, strRelease));
                List<Pair<String, String>> listPdfJsToIndex = pdfJsToIndex(arrayList, jSONObject);
                LinkedHashMap<String, Pair<String, Integer>> linkedHashMap = new LinkedHashMap<>();
                Iterator<T> it = listPdfJsToIndex.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((String) pair.getFirst());
                    sb2.append(':');
                    sb2.append((String) pair.getSecond());
                    linkedHashMap.put(StringBuilderCache.release(sb2), TuplesKt.to(pair.getFirst(), Integer.valueOf(Integer.parseInt((String) pair.getSecond()))));
                }
                JsRuntimeCache jsRuntimeCache = INSTANCE;
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, GRAPH);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "moduleJson.getJSONObject(GRAPH)");
                jsRuntimeCache.foundIndexJsDependAllJs(listPdfJsToIndex, jSONObject2, linkedHashMap);
                return indexJsMapToByteData(jSONObject, linkedHashMap, miniAppFileDao);
            }
            atomicBoolean.set(false);
            ArrayList arrayList2 = new ArrayList();
            for (MiniAppPkgInfo miniAppPkgInfo2 : pkgInfoDependByPageUrl) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(miniAppPkgInfo2.root);
                if (jSONArrayOptJSONArray != null) {
                    int length2 = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        String fileName = jSONArrayOptJSONArray.optString(i2);
                        if (fileName != null && fileName.length() != 0) {
                            PkgReader pkgReaderAndCached = miniAppFileDao.getPkgReaderAndCached(miniAppPkgInfo2);
                            Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
                            byte[] fileData2 = pkgReaderAndCached.getFileData(fileName);
                            if (fileData2 != null) {
                                arrayList2.add(new Pair(fileName, fileData2));
                            }
                        }
                    }
                }
            }
            return arrayList2;
        }
        throw new CancelEvent("can not found preload modules json");
    }

    @JvmStatic
    public static final TMARuntime createIdleJsc(String str, TMARuntime.JsRuntimeType jsRuntimeType, PreloadEntryType preloadEntryType, BaseBundleModel baseBundleModel) {
        BaseBundleModel baseBundleModelLIZJ = baseBundleModel;
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (baseBundleModelLIZJ == null) {
            MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            miniAppBaseBundleManager.getClass();
            baseBundleModelLIZJ = MiniAppBaseBundleManager.LIZJ(context, false);
        }
        TMARuntime.Companion companion = TMARuntime.Companion;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        TMARuntime tMARuntimeCreate = companion.create(context, baseBundleModelLIZJ, false, false, str, jsRuntimeType, preloadEntryType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#createIdleJsc start jsRuntimeType=");
        sb.append(jsRuntimeType);
        sb.append(" baseBundle:");
        sb.append(C473130IaC.LIZ(baseBundleModelLIZJ));
        sb.append(" preloadId: ");
        sb.append(str);
        tMARuntimeCreate.logInfo("JsRuntimeCache", StringBuilderCache.release(sb));
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.join(new ALambdaS948S0100000_11(tMARuntimeCreate, 530)).join(new ALambdaS587S0200000_11(tMARuntimeCreate, baseBundleModelLIZJ, 209)).certain(new ALambdaS632S0200000_11(tMARuntimeCreate, jsRuntimeType, 7)).start();
        return tMARuntimeCreate;
    }

    @JvmStatic
    public static final TMARuntime takeJsRuntime(MiniAppFileDao fileDao, BaseBundleModel baseBundle, boolean z, boolean z2) {
        TMARuntime tMARuntimeTakeLiveJsRuntime;
        String str;
        long jsCoreStartTs;
        long jsCoreEndTs;
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        if (!z && !z2) {
            TMARuntime.JsRuntimeType jSRuntimeType = getJSRuntimeType(fileDao);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C473130IaC.LIZ(baseBundle));
            sb.append("jsRuntimeType: ");
            sb.append(jSRuntimeType);
            BdpLogger.i("JsRuntimeCache", "takeJsRuntime bundleVersion:", StringBuilderCache.release(sb));
            int i = WhenMappings.$EnumSwitchMapping$0[jSRuntimeType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        tMARuntimeTakeLiveJsRuntime = takeOneJsRuntime(fileDao);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    tMARuntimeTakeLiveJsRuntime = takeMergeJsRuntime(fileDao);
                }
            } else {
                tMARuntimeTakeLiveJsRuntime = takeLiveJsRuntime(fileDao);
            }
            if (tMARuntimeTakeLiveJsRuntime != null) {
                Event errorEvent = tMARuntimeTakeLiveJsRuntime.getErrorEvent();
                if (errorEvent != null) {
                    tMARuntimeTakeLiveJsRuntime.logError("JsRuntimeCache", "#takeJsRuntime (return: cache has error)", errorEvent);
                    jsCoreStartTs = tMARuntimeTakeLiveJsRuntime.getCreateInfo().getJsCoreStartTs();
                    jsCoreEndTs = tMARuntimeTakeLiveJsRuntime.getCreateInfo().getJsCoreEndTs();
                    tMARuntimeTakeLiveJsRuntime.release();
                    str = "jscError";
                } else if (!INSTANCE.baseBundleVersionMatch(tMARuntimeTakeLiveJsRuntime, baseBundle)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#takeJsRuntime (return: cache bundle version not match, cache: ");
                    sb2.append(C473130IaC.LIZ(tMARuntimeTakeLiveJsRuntime.baseBundle));
                    sb2.append(", target: ");
                    sb2.append(C473130IaC.LIZ(baseBundle));
                    sb2.append(')');
                    tMARuntimeTakeLiveJsRuntime.logError("JsRuntimeCache", StringBuilderCache.release(sb2));
                    jsCoreStartTs = tMARuntimeTakeLiveJsRuntime.getCreateInfo().getJsCoreStartTs();
                    jsCoreEndTs = tMARuntimeTakeLiveJsRuntime.getCreateInfo().getJsCoreEndTs();
                    tMARuntimeTakeLiveJsRuntime.release();
                    str = "versionNotMatch";
                } else {
                    tMARuntimeTakeLiveJsRuntime.bindMiniFileDao(fileDao);
                    return tMARuntimeTakeLiveJsRuntime;
                }
            } else {
                str = null;
                jsCoreStartTs = -1;
                jsCoreEndTs = -1;
            }
            TMARuntime tMARuntimeCreate = TMARuntime.Companion.create(fileDao.LIZ, baseBundle, false, false, "", jSRuntimeType, PreloadEntryType.Launch.INSTANCE);
            if (str != null) {
                tMARuntimeCreate.getCreateInfo().setCreateType(str);
                tMARuntimeCreate.getCreateInfo().setPreJsCoreStartTs(jsCoreStartTs);
                tMARuntimeCreate.getCreateInfo().setPreJsCoreEndTs(jsCoreEndTs);
            }
            tMARuntimeCreate.bindMiniFileDao(fileDao);
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnIO();
            chainCreate.join(new ALambdaS948S0100000_11(tMARuntimeCreate, 535)).map(AFLambdaS424S0000000_11.get$arr$(192)).certain(new ALambdaS998S0100000_11(tMARuntimeCreate, 55)).start();
            return tMARuntimeCreate;
        }
        return createDebugRuntime(fileDao, baseBundle, z2);
    }

    @JvmStatic
    public static final Chain<Unit> preloadPdf(String str, MiniAppFileDao miniAppFileDao, String str2, PreloadEntryType preloadEntryType, boolean z) {
        TMARuntime orCreateLiveJsc;
        if (getAllowPdfCount() <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preloadPdf (return: setting) allowPdfCount=");
            sb.append(getAllowPdfCount());
            sb.append(" pagePath=");
            sb.append(str);
            BdpLogger.e("JsRuntimeCache", StringBuilderCache.release(sb));
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        TMARuntime.JsRuntimeType jSRuntimeType = getJSRuntimeType(miniAppFileDao);
        int i = WhenMappings.$EnumSwitchMapping$0[jSRuntimeType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                orCreateLiveJsc = getOrCreateOneJsc(str2, preloadEntryType, null);
            } else {
                orCreateLiveJsc = getOrCreateMergeJsc(str2, preloadEntryType, null);
            }
        } else {
            orCreateLiveJsc = getOrCreateLiveJsc(str2, preloadEntryType, null);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#preloadPdf (start) appId=");
        sb2.append(miniAppFileDao.cachePkgId);
        sb2.append(" jsRuntimeType=");
        sb2.append(jSRuntimeType);
        orCreateLiveJsc.logInfo("JsRuntimeCache", StringBuilderCache.release(sb2));
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain<N> chainJoin = chainCreate.join(new ALambdaS587S0200000_11(miniAppFileDao, orCreateLiveJsc, 211));
        chainJoin.lock(orCreateLiveJsc.pdfLock);
        Chain chainJoin2 = chainJoin.map(new ALambdaS109S1300000_11(jSRuntimeType, orCreateLiveJsc, miniAppFileDao, str, 11)).join(new ALambdaS11S1310000_11(miniAppFileDao, str, orCreateLiveJsc, z, jSRuntimeType, 1)).certain(new ALambdaS632S0200000_11(orCreateLiveJsc, miniAppFileDao, 8)).join(new ALambdaS180S1200000_11(orCreateLiveJsc, miniAppFileDao, str, 37));
        chainJoin2.unlock(orCreateLiveJsc.pdfLock);
        return chainJoin2.certain(new ALambdaS56S2200000_11(orCreateLiveJsc, miniAppFileDao, str, str2, 1));
    }

    private final void refreshJscAndPreloadPdf(TMARuntime tMARuntime, String str, TMARuntime.JsRuntimeType jsRuntimeType, PreloadEntryType preloadEntryType, BaseBundleModel baseBundleModel) {
        if (baseBundleVersionMatch(tMARuntime, baseBundleModel)) {
            return;
        }
        LinkedHashMap<String, PdfEvalInfo> linkedHashMap = tMARuntime.newPdfPkgInfo;
        int i = WhenMappings.$EnumSwitchMapping$0[jsRuntimeType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                getOrCreateOneJsc(str, preloadEntryType, baseBundleModel);
            } else {
                getOrCreateMergeJsc(str, preloadEntryType, baseBundleModel);
            }
        } else {
            getOrCreateLiveJsc(str, preloadEntryType, baseBundleModel);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheJsc=");
        sb.append(C473130IaC.LIZ(tMARuntime.baseBundle));
        sb.append(", pdfSize=");
        sb.append(tMARuntime.newPdfPkgInfo.size());
        BdpLogger.i("JsRuntimeCache", StringBuilderCache.release(sb));
        Iterator<Map.Entry<String, PdfEvalInfo>> it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            PdfEvalInfo value = it.next().getValue();
            Iterator<String> it2 = value.paths.iterator();
            while (it2.hasNext()) {
                String path = it2.next();
                Intrinsics.checkNotNullExpressionValue(path, "path");
                preloadPdf(path, value.fileDao, str, preloadEntryType, false).start();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("@refreshJscAndPreloadJsc, #preloadPdf ");
                sb2.append(path);
                BdpLogger.i("JsRuntimeCache", StringBuilderCache.release(sb2));
            }
        }
    }
}
