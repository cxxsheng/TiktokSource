package com.tt.miniapp.view.webcore;

import X.C0JCQ;
import X.C473130IaC;
import X.C483300Iqb;
import android.app.Application;
import android.content.Context;
import android.util.SparseArray;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS65S0001000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class WebPageCache {
    public static Integer allowAllAuditorDelayTaskId;
    public static AbsentValue<Boolean> mPreloadWebPageLock;
    public static Integer mPreloadWebPageLockReleaseTaskId;
    public static NestWebView mWebIdle;
    public static int mWebViewCreatedIndex;
    public static final WebPageCache INSTANCE = new WebPageCache();
    public static final Object mIdleWebLock = new Object();
    public static final WebPageCache$mWebMap$1 mWebMap = new WebPageCache$mWebMap$1();
    public static final Object mMapLock = new Object();
    public static final Object mPendingLock = new Object();
    public static final SparseArray<AbsentValue<Boolean>> webPageAuditorMap = new SparseArray<>();
    public static final Object mAuditorMapLock = new Object();
    public static final HashSet<Integer> foregroundWebIdSet = new HashSet<>();
    public static final ArrayList<PendingPreload> sPendingPreloadList = new ArrayList<>();
    public static final AtomicInteger ORDER = new AtomicInteger(1);
    public static final WebPageCache$mLifecycleObserver$1 mLifecycleObserver = new ILifecycleObserver() { // from class: com.tt.miniapp.view.webcore.WebPageCache$mLifecycleObserver$1
        @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
        public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == Lifecycle.Event.ON_DESTROY) {
                WebPageCache.triggerPendingPreload();
            }
        }
    };
    public static final Lazy allowPreloadWebPageCount$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(638));

    @JvmStatic
    public static /* synthetic */ void getAllowAllAuditorDelayTaskId$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getAllowPreloadWebPageCount$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getForegroundWebIdSet$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMAuditorMapLock$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMIdleWebLock$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMLifecycleObserver$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMMapLock$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMPendingLock$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMPreloadWebPageLock$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMPreloadWebPageLockReleaseTaskId$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMWebIdle$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMWebMap$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMWebViewCreatedIndex$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getORDER$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSPendingPreloadList$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getWebPageAuditorMap$annotations() {
    }

    @JvmStatic
    public static final boolean hasIdleWeb() {
        if (mWebIdle != null) {
            return true;
        }
        return false;
    }

    public static final int getAllowPreloadWebPageCount() {
        return ((Number) allowPreloadWebPageCount$delegate.getValue()).intValue();
    }

    @JvmStatic
    public static final void checkAllowAllAuditor() {
        if (!(!foregroundWebIdSet.isEmpty()) && allowAllAuditorDelayTaskId == null) {
            INSTANCE.logInfo("#checkAllowAllAuditor start", null);
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.delayedMillis(2000L);
            builder.runnable(AFLambdaS307S0000000_11.get$arr$(639));
            allowAllAuditorDelayTaskId = Integer.valueOf(builder.start());
        }
    }

    @JvmStatic
    public static final void clearWebPageCache() {
        BdpLogger.i("WebPageCache", "clear WebPageCache");
        synchronized (INSTANCE) {
            NestWebView nestWebView = mWebIdle;
            if (nestWebView != null) {
                nestWebView.destroy();
            }
            mWebIdle = null;
        }
        WebPageCache$mWebMap$1 webPageCache$mWebMap$1 = mWebMap;
        synchronized (webPageCache$mWebMap$1) {
            for (PreloadWeb preloadWeb : webPageCache$mWebMap$1.values()) {
                preloadWeb.launchWeb.destroy();
                NestWebView nestWebView2 = preloadWeb.subWeb;
                if (nestWebView2 != null) {
                    nestWebView2.destroy();
                }
            }
            mWebMap.clear();
        }
    }

    @JvmStatic
    public static final void triggerPendingPreload() {
        BdpLogger.i("WebPageCache", "#triggerPendingPreload (start)");
        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        miniAppBaseBundleManager.getClass();
        BaseBundleModel baseBundleModelLIZJ = MiniAppBaseBundleManager.LIZJ(application, false);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.map((C2437731) new Function2<Flow, Object, ArrayList<PendingPreload>>() { // from class: com.tt.miniapp.view.webcore.WebPageCache.triggerPendingPreload.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ ArrayList<PendingPreload> invoke(Flow flow, Object obj) throws Event {
                int i;
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                Iterator<Map.Entry<String, PreloadWeb>> it = WebPageCache.mWebMap.entrySet().iterator();
                if (it.hasNext()) {
                    i = it.next().getValue().preloadOrder;
                } else {
                    i = 0;
                }
                ArrayList<PendingPreload> arrayList = WebPageCache.sPendingPreloadList;
                if (!arrayList.isEmpty()) {
                    ArrayList<PendingPreload> arrayList2 = new ArrayList<>();
                    synchronized (arrayList) {
                        ListIterator<PendingPreload> listIterator = arrayList.listIterator();
                        Intrinsics.checkNotNullExpressionValue(listIterator, "sPendingPreloadList.listIterator()");
                        while (listIterator.hasNext()) {
                            PendingPreload next = listIterator.next();
                            Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
                            PendingPreload pendingPreload = next;
                            if (pendingPreload.fileDao.metaInfo.isLatestMeta()) {
                                if (pendingPreload.preloadOrder < i) {
                                    listIterator.remove();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("#triggerPendingPreload remove appId=");
                                    sb.append(pendingPreload.fileDao.metaInfo.appId);
                                    BdpLogger.i("WebPageCache", StringBuilderCache.release(sb));
                                } else {
                                    BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(pendingPreload.fileDao.metaInfo.appId);
                                    if (appContextByAppId == null || appContextByAppId.isDestroyed()) {
                                        listIterator.remove();
                                        arrayList2.add(pendingPreload);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("#triggerPendingPreload appId=");
                                        sb2.append(pendingPreload.fileDao.metaInfo.appId);
                                        BdpLogger.i("WebPageCache", StringBuilderCache.release(sb2));
                                    }
                                }
                            }
                        }
                    }
                    return arrayList2;
                }
                throw new Event("no pending preload web item");
            }
        }).foldJoin(0, new ALambdaS998S0100000_11(baseBundleModelLIZJ, 93)).start();
    }

    @JvmStatic
    public static final void disablePendingPreloadWebPage(final int i) {
        WebPageCache webPageCache = INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#disablePendingPreloadWebPage webId:");
        sb.append(i);
        sb.append(" taskId:");
        sb.append(mPreloadWebPageLockReleaseTaskId);
        webPageCache.logInfo(StringBuilderCache.release(sb), null);
        Integer num = mPreloadWebPageLockReleaseTaskId;
        if (num != null) {
            final int iIntValue = num.intValue();
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.delayedMillis(1000L);
            builder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.view.webcore.WebPageCache.disablePendingPreloadWebPage.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Object obj = WebPageCache.mPendingLock;
                    int i2 = iIntValue;
                    synchronized (obj) {
                        Integer num2 = WebPageCache.mPreloadWebPageLockReleaseTaskId;
                        if (num2 != null && i2 == num2.intValue()) {
                            AbsentValue<Boolean> absentValue = WebPageCache.mPreloadWebPageLock;
                            WebPageCache.mPreloadWebPageLock = null;
                            WebPageCache.mPreloadWebPageLockReleaseTaskId = null;
                            WebPageCache webPageCache2 = WebPageCache.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("#disablePendingPreloadWebPage webId:");
                            sb2.append(i);
                            sb2.append(" releaseLock taskId:");
                            sb2.append(iIntValue);
                            webPageCache2.logInfo(StringBuilderCache.release(sb2), null);
                            BdpPool.cancelTask(iIntValue);
                            if (absentValue != null) {
                                absentValue.setValueIfAbsent(Boolean.TRUE);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            builder.start();
        }
    }

    @JvmStatic
    public static final void enterBackground(int i) {
        WebPageCache webPageCache = INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#enterBackground webId:");
        sb.append(i);
        webPageCache.logInfo(StringBuilderCache.release(sb), null);
        synchronized (mAuditorMapLock) {
            foregroundWebIdSet.remove(Integer.valueOf(i));
            if (getWebPagePublishAuditor(i).getValue() != null) {
                webPageAuditorMap.put(i, new AbsentValue<>());
            }
            checkAllowAllAuditor();
        }
    }

    @JvmStatic
    public static final AbsentValue<Boolean> getWebPagePublishAuditor(int i) {
        AbsentValue<Boolean> absentValue;
        synchronized (mAuditorMapLock) {
            SparseArray<AbsentValue<Boolean>> sparseArray = webPageAuditorMap;
            absentValue = sparseArray.get(i);
            if (absentValue == null) {
                absentValue = new AbsentValue<>();
                sparseArray.put(i, absentValue);
                if (foregroundWebIdSet.isEmpty()) {
                    absentValue.setValueIfAbsent(Boolean.TRUE);
                }
            }
        }
        return absentValue;
    }

    @JvmStatic
    public static final void pageDestroy(int i) {
        WebPageCache webPageCache = INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#pageDestroy webId:");
        sb.append(i);
        webPageCache.logInfo(StringBuilderCache.release(sb), null);
        synchronized (mAuditorMapLock) {
            SparseArray<AbsentValue<Boolean>> sparseArray = webPageAuditorMap;
            AbsentValue<Boolean> absentValue = sparseArray.get(i);
            if (absentValue != null) {
                absentValue.setValueIfAbsent(Boolean.TRUE);
            }
            sparseArray.remove(i);
        }
    }

    @JvmStatic
    public static final void enablePendingPreloadWebPage(int i) {
        WebPageCache webPageCache = INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#enablePendingPreloadWebPage webId:");
        sb.append(i);
        webPageCache.logInfo(StringBuilderCache.release(sb), null);
        synchronized (mPendingLock) {
            if (mPreloadWebPageLock == null) {
                mPreloadWebPageLock = new AbsentValue<>();
            }
            Integer num = mPreloadWebPageLockReleaseTaskId;
            if (num != null) {
                BdpPool.cancelTask(num.intValue());
            }
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.delayedMillis(20000L);
            builder.runnable(new ALambdaS65S0001000_11(i, 2));
            mPreloadWebPageLockReleaseTaskId = Integer.valueOf(builder.start());
        }
    }

    @JvmStatic
    public static final void enterForeground(int i) {
        WebPageCache webPageCache = INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#enterForeground webId:");
        sb.append(i);
        webPageCache.logInfo(StringBuilderCache.release(sb), null);
        synchronized (mAuditorMapLock) {
            HashSet<Integer> hashSet = foregroundWebIdSet;
            if (hashSet.contains(Integer.valueOf(i))) {
                return;
            }
            hashSet.add(Integer.valueOf(i));
            getWebPagePublishAuditor(i).setValueIfAbsent(Boolean.TRUE);
            if (!hashSet.isEmpty()) {
                Integer num = allowAllAuditorDelayTaskId;
                if (num != null) {
                    BdpPool.cancelTask(num.intValue());
                }
                allowAllAuditorDelayTaskId = null;
            }
        }
    }

    @JvmStatic
    public static final boolean isTmaVersionMatched(NestWebView nestWebView, BaseBundleModel baseBundleModel) {
        return Intrinsics.areEqual(C473130IaC.LIZ(nestWebView.baseBundle), C473130IaC.LIZ(baseBundleModel));
    }

    public final void logInfo(String msg, BaseWebView baseWebView) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (baseWebView != null) {
            baseWebView.logInfo("WebPageCache", msg);
        } else {
            BdpLogger.i("WebPageCache", msg);
        }
    }

    @JvmStatic
    public static final boolean existPreloadTTWeb(MiniAppFileDao fileDao, BaseBundleModel baseBundle) {
        NestWebView nestWebView;
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        WebPageCache$mWebMap$1 webPageCache$mWebMap$1 = mWebMap;
        synchronized (webPageCache$mWebMap$1) {
            PreloadWeb preloadWeb = (PreloadWeb) webPageCache$mWebMap$1.get((Object) fileDao.cachePkgId);
            nestWebView = null;
            if (preloadWeb != null) {
                nestWebView = preloadWeb.launchWeb;
            }
        }
        if (nestWebView != null && nestWebView.isTTWebView() && nestWebView.isTemplateHtmlLoaded() && isTmaVersionMatched(nestWebView, baseBundle)) {
            return true;
        }
        NestWebView nestWebView2 = mWebIdle;
        if (nestWebView2 == null || !nestWebView2.isTTWebView() || !nestWebView2.isTemplateHtmlLoaded() || !isTmaVersionMatched(nestWebView2, baseBundle)) {
            return false;
        }
        return true;
    }

    public static final class PreloadWeb {
        public NestWebView launchWeb;
        public int preloadOrder;
        public NestWebView subWeb;

        public final NestWebView component1() {
            return this.launchWeb;
        }

        public final NestWebView component2() {
            return this.subWeb;
        }

        public final int component3() {
            return this.preloadOrder;
        }

        public final PreloadWeb copy(NestWebView launchWeb, NestWebView nestWebView, int i) {
            Intrinsics.checkNotNullParameter(launchWeb, "launchWeb");
            return new PreloadWeb(launchWeb, nestWebView, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreloadWeb)) {
                return false;
            }
            PreloadWeb preloadWeb = (PreloadWeb) obj;
            return Intrinsics.areEqual(this.launchWeb, preloadWeb.launchWeb) && Intrinsics.areEqual(this.subWeb, preloadWeb.subWeb) && this.preloadOrder == preloadWeb.preloadOrder;
        }

        public int hashCode() {
            int iHashCode = this.launchWeb.hashCode() * 31;
            NestWebView nestWebView = this.subWeb;
            return ((iHashCode + (nestWebView == null ? 0 : nestWebView.hashCode())) * 31) + this.preloadOrder;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PreloadWeb(launchWeb=");
            sb.append(this.launchWeb);
            sb.append(", subWeb=");
            sb.append(this.subWeb);
            sb.append(", preloadOrder=");
            sb.append(this.preloadOrder);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public PreloadWeb(NestWebView launchWeb, NestWebView nestWebView, int i) {
            Intrinsics.checkNotNullParameter(launchWeb, "launchWeb");
            this.launchWeb = launchWeb;
            this.subWeb = nestWebView;
            this.preloadOrder = i;
        }
    }

    public final void logError(String msg, Throwable tr, BaseWebView baseWebView) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tr, "tr");
        if (baseWebView != null) {
            baseWebView.logError("WebPageCache", msg, tr);
        } else {
            BdpLogger.e("WebPageCache", msg, tr);
        }
    }

    public final void refreshIdeWebWithBaseBundle(String preloadId, PreloadEntryType entryType, BaseBundleModel targetBaseBundle) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(targetBaseBundle, "targetBaseBundle");
        if (!hasIdleWeb()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#refreshIdeWebWithBaseBundle baseBundle:");
        sb.append(C473130IaC.LIZ(targetBaseBundle));
        logInfo(StringBuilderCache.release(sb), null);
        preloadIdleWeb(preloadId, entryType, targetBaseBundle);
    }

    @JvmStatic
    public static final void preloadIdleWeb(String preloadId, PreloadEntryType entryType, BaseBundleModel baseBundleModel) {
        Chain<Object> chainWaitIfAbsent;
        BaseBundleModel baseBundleModelLIZJ = baseBundleModel;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        if (!JsRuntimeCache.getEnableIdlePreload()) {
            return;
        }
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (baseBundleModelLIZJ == null) {
            MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            miniAppBaseBundleManager.getClass();
            baseBundleModelLIZJ = MiniAppBaseBundleManager.LIZJ(context, false);
        }
        NestWebView nestWebView = mWebIdle;
        if (nestWebView != null && Intrinsics.areEqual(C473130IaC.LIZ(nestWebView.baseBundle), C473130IaC.LIZ(baseBundleModelLIZJ))) {
            return;
        }
        WebPageCache webPageCache = INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#preloadIdleWeb baseBundle:");
        sb.append(C473130IaC.LIZ(baseBundleModelLIZJ));
        webPageCache.logInfo(StringBuilderCache.release(sb), null);
        Chain<Object> chainCreate = Chain.Companion.create();
        AbsentValue absentValue = mPreloadWebPageLock;
        if (absentValue != null && (chainWaitIfAbsent = chainCreate.waitIfAbsent(absentValue)) != null) {
            chainCreate = chainWaitIfAbsent;
        }
        chainCreate.runOnMain();
        chainCreate.map(new ALambdaS109S1300000_11(context, baseBundleModelLIZJ, preloadId, entryType, 18)).start();
    }

    public final void refreshAppWebWithBaseBundle(String preloadId, PreloadEntryType entryType, BaseBundleModel baseBundle) {
        MiniAppMetaInfo miniAppMetaInfo;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        ArrayList arrayList = new ArrayList();
        WebPageCache$mWebMap$1 webPageCache$mWebMap$1 = mWebMap;
        synchronized (webPageCache$mWebMap$1) {
            Iterator<Map.Entry<String, PreloadWeb>> it = webPageCache$mWebMap$1.entrySet().iterator();
            while (true) {
                String str = null;
                if (!it.hasNext()) {
                    break;
                }
                PreloadWeb value = it.next().getValue();
                NestWebView nestWebView = value.launchWeb;
                if (!isTmaVersionMatched(nestWebView, baseBundle)) {
                    MiniAppFileDao bindFileDao = nestWebView.getBindFileDao();
                    if (bindFileDao != null && (miniAppMetaInfo = bindFileDao.metaInfo) != null) {
                        str = miniAppMetaInfo.appId;
                    }
                    if (AppContextManager.getAppContextByAppId(str) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("refreshAppWebWithBaseBundle, ");
                        sb.append(str);
                        sb.append(" running");
                        BdpLogger.e("WebPageCache", StringBuilderCache.release(sb));
                    } else {
                        it.remove();
                        arrayList.add(value);
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            PreloadWeb preloadWeb = (PreloadWeb) it2.next();
            MiniAppFileDao bindFileDao2 = preloadWeb.launchWeb.getBindFileDao();
            if (bindFileDao2 != null) {
                for (String str2 : preloadWeb.launchWeb.getPageFramePathList()) {
                    WebPageCache webPageCache = INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#refreshAppWebWithBaseBundle preloadAppWeb path=");
                    sb2.append(str2);
                    sb2.append(" baseBundle:");
                    sb2.append(C473130IaC.LIZ(baseBundle));
                    webPageCache.logInfo(StringBuilderCache.release(sb2), null);
                    preloadAppWeb(str2, bindFileDao2, preloadId, entryType, false, baseBundle).start();
                }
            }
            preloadWeb.launchWeb.destroy();
            NestWebView nestWebView2 = preloadWeb.subWeb;
            if (nestWebView2 != null) {
                nestWebView2.destroy();
            }
        }
    }

    public static final class PendingPreload {
        public final MiniAppFileDao fileDao;
        public final boolean isSubWeb;
        public final String path;
        public final int preloadOrder;

        private Object[] getObjects() {
            return new Object[]{this.path, this.fileDao, Integer.valueOf(this.preloadOrder), Boolean.valueOf(this.isSubWeb)};
        }

        public final String component1() {
            return this.path;
        }

        public final MiniAppFileDao component2() {
            return this.fileDao;
        }

        public final int component3() {
            return this.preloadOrder;
        }

        public final boolean component4() {
            return this.isSubWeb;
        }

        public final PendingPreload copy(String path, MiniAppFileDao fileDao, int i, boolean z) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fileDao, "fileDao");
            return new PendingPreload(path, fileDao, i, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PendingPreload) {
                return CheckNpe.checkEqual(((PendingPreload) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("WebPageCache$PendingPreload:%s,%s,%s,%s", getObjects());
        }

        public PendingPreload(String path, MiniAppFileDao fileDao, int i, boolean z) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fileDao, "fileDao");
            this.path = path;
            this.fileDao = fileDao;
            this.preloadOrder = i;
            this.isSubWeb = z;
        }
    }

    @JvmStatic
    public static final NestWebView createWebView(Context context, BaseBundleModel baseBundleModel, C0JCQ c0jcq, String str, boolean z, PreloadEntryType preloadEntryType) {
        return NestWebView.Companion.create(context, baseBundleModel, c0jcq, str, z, preloadEntryType);
    }

    @JvmStatic
    public static final NestWebView takeWebPage(BdpAppContext appContext, PageRouteParams params, MiniAppFileDao fileDao, BaseBundleModel baseBundle, boolean z, boolean z2) throws Exception {
        C0JCQ c0jcq;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        NestWebView nestWebViewTakeWebPageFromCache = takeWebPageFromCache(appContext, params, fileDao, baseBundle, z, z2);
        if (nestWebViewTakeWebPageFromCache == null) {
            WebPageCache webPageCache = INSTANCE;
            TTWebViewService tTWebViewService = (TTWebViewService) appContext.getService(TTWebViewService.class);
            if (tTWebViewService.hasHotReloadSucceed()) {
                C483300Iqb.b.executeHotReload();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isInTrace: ");
            sb.append(z2);
            BdpLogger.i("WebPageCache", StringBuilderCache.release(sb));
            if (z2) {
                c0jcq = new C0JCQ(appContext);
            } else {
                c0jcq = null;
            }
            nestWebViewTakeWebPageFromCache = createWebView(fileDao.LIZ, baseBundle, c0jcq, "", false, PreloadEntryType.Launch.INSTANCE);
            webPageCache.logInfo("#takeWebPage (create: can not find preload webview)", nestWebViewTakeWebPageFromCache);
            nestWebViewTakeWebPageFromCache.bindAppContext(appContext, fileDao, params);
            if (tTWebViewService.hasHotReloadSucceed()) {
                if (!nestWebViewTakeWebPageFromCache.isTTWebView()) {
                    BdpLogger.i("WebPageCache", "#takeWebPage (create System WebView after hot Reload)");
                    tTWebViewService.reportHotReloadEscapeIfNeeded(params.url, "sys_after_hot_reload");
                } else {
                    TTWebViewService.Companion.getClass();
                    TTWebViewService.ttWebViewReady = true;
                    return nestWebViewTakeWebPageFromCache;
                }
            }
        }
        return nestWebViewTakeWebPageFromCache;
    }

    @JvmStatic
    public static final Chain<Unit> preloadAppWeb(String pageUrl, final MiniAppFileDao fileDao, final String preloadId, final PreloadEntryType entryType, final boolean z, final BaseBundleModel baseBundleModel) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        if (getAllowPreloadWebPageCount() <= 0) {
            WebPageCache webPageCache = INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preloadAppWeb (failed: setting) allowPreloadWebPageCount=");
            sb.append(getAllowPreloadWebPageCount());
            webPageCache.logInfo(StringBuilderCache.release(sb), null);
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        final int andIncrement = ORDER.getAndIncrement();
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(fileDao.metaInfo.appId);
        if (appContextByAppId != null && !appContextByAppId.isDestroyed()) {
            ArrayList<PendingPreload> arrayList = sPendingPreloadList;
            synchronized (arrayList) {
                arrayList.add(new PendingPreload(pageUrl, fileDao, andIncrement, z));
                if (arrayList.size() > getAllowPreloadWebPageCount()) {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
            appContextByAppId.addLifeObserver(mLifecycleObserver);
            WebPageCache webPageCache2 = INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#preloadAppWeb (start) pageUrl=");
            sb2.append(pageUrl);
            sb2.append(" appId=");
            sb2.append(fileDao.metaInfo.appId);
            sb2.append(" pending");
            webPageCache2.logInfo(StringBuilderCache.release(sb2), null);
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        final String pagePath = AppConfigParser.getPagePath(pageUrl);
        WebPageCache webPageCache3 = INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("#preloadAppWeb (start) pageUrl=");
        sb3.append(pageUrl);
        sb3.append(" appId=");
        sb3.append(fileDao.metaInfo.appId);
        webPageCache3.logInfo(StringBuilderCache.release(sb3), null);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        Object obj = mMapLock;
        chainCreate.lock(obj);
        Chain chainJoin = chainCreate.join(new ALambdaS230S1100000_11(fileDao, pagePath, 122)).join(new Function2<Flow, AppConfig, Chain<NestWebView>>() { // from class: com.tt.miniapp.view.webcore.WebPageCache.preloadAppWeb.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Chain<NestWebView> invoke(Flow flow, AppConfig appConfig) throws Event {
                final PreloadWeb preloadWeb;
                NestWebView nestWebView;
                Chain<Object> chainWaitIfAbsent;
                Flow join = flow;
                AppConfig it = appConfig;
                Intrinsics.checkNotNullParameter(join, "$this$join");
                Intrinsics.checkNotNullParameter(it, "it");
                WebPageCache$mWebMap$1 webPageCache$mWebMap$1 = WebPageCache.mWebMap;
                MiniAppFileDao miniAppFileDao = fileDao;
                synchronized (webPageCache$mWebMap$1) {
                    preloadWeb = (PreloadWeb) webPageCache$mWebMap$1.remove((Object) miniAppFileDao.cachePkgId);
                }
                if (z) {
                    if (preloadWeb != null) {
                        nestWebView = preloadWeb.subWeb;
                    } else {
                        throw new Event("subPage preload after first");
                    }
                } else if (preloadWeb != null) {
                    nestWebView = preloadWeb.launchWeb;
                } else {
                    nestWebView = null;
                }
                final BaseBundleModel baseBundleModelLIZJ = baseBundleModel;
                if (baseBundleModelLIZJ == null) {
                    MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
                    Context context = fileDao.LIZ;
                    miniAppBaseBundleManager.getClass();
                    baseBundleModelLIZJ = MiniAppBaseBundleManager.LIZJ(context, false);
                }
                if (nestWebView != null) {
                    if (Intrinsics.areEqual(C473130IaC.LIZ(nestWebView.baseBundle), C473130IaC.LIZ(baseBundleModelLIZJ))) {
                        String str = fileDao.cachePkgId;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("#preloadAppWeb (cacheWeb is okay) cacheKey=");
                        sb4.append(str);
                        nestWebView.logInfo("WebPageCache", StringBuilderCache.release(sb4));
                        int i = andIncrement;
                        synchronized (webPageCache$mWebMap$1) {
                            Intrinsics.checkNotNull(preloadWeb);
                            preloadWeb.preloadOrder = i;
                            webPageCache$mWebMap$1.put(str, preloadWeb);
                        }
                        return nestWebView.appendPageFrame(pagePath).map(new ALambdaS948S0100000_11(nestWebView, 661));
                    }
                    nestWebView.destroy();
                }
                Chain<Object> chainCreate2 = Chain.Companion.create();
                AbsentValue absentValue = WebPageCache.mPreloadWebPageLock;
                if (absentValue != null && (chainWaitIfAbsent = chainCreate2.waitIfAbsent(absentValue)) != null) {
                    chainCreate2 = chainWaitIfAbsent;
                }
                chainCreate2.postOnMain();
                final MiniAppFileDao miniAppFileDao2 = fileDao;
                final String str2 = preloadId;
                final PreloadEntryType preloadEntryType = entryType;
                final String str3 = pagePath;
                final boolean z2 = z;
                final int i2 = andIncrement;
                return chainCreate2.map(new Function2<Flow, Object, NestWebView>() { // from class: com.tt.miniapp.view.webcore.WebPageCache.preloadAppWeb.3.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ NestWebView invoke(Flow flow2, Object obj2) throws Exception {
                        Flow map = flow2;
                        Intrinsics.checkNotNullParameter(map, "$this$map");
                        NestWebView nestWebViewCreateWebView = WebPageCache.createWebView(miniAppFileDao2.LIZ, baseBundleModelLIZJ, null, str2, true, preloadEntryType);
                        nestWebViewCreateWebView.preloadWithMiniAppFileDao(str3, miniAppFileDao2);
                        String str4 = miniAppFileDao2.cachePkgId;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("#preloadAppWeb (create cacheWeb success) cacheKey=");
                        sb5.append(str4);
                        sb5.append(" baseBundle:");
                        sb5.append(C473130IaC.LIZ(baseBundleModelLIZJ));
                        nestWebViewCreateWebView.logInfo("WebPageCache", StringBuilderCache.release(sb5));
                        WebPageCache$mWebMap$1 webPageCache$mWebMap$12 = WebPageCache.mWebMap;
                        boolean z3 = z2;
                        PreloadWeb preloadWeb2 = preloadWeb;
                        int i3 = i2;
                        synchronized (webPageCache$mWebMap$12) {
                            if (z3) {
                                Intrinsics.checkNotNull(preloadWeb2);
                                preloadWeb2.subWeb = nestWebViewCreateWebView;
                            } else if (preloadWeb2 == null) {
                                preloadWeb2 = new PreloadWeb(nestWebViewCreateWebView, null, i3);
                            } else {
                                preloadWeb2.launchWeb = nestWebViewCreateWebView;
                                preloadWeb2.preloadOrder = i3;
                            }
                            webPageCache$mWebMap$12.put(str4, preloadWeb2);
                        }
                        return nestWebViewCreateWebView;
                    }
                });
            }
        });
        chainJoin.unlock(obj);
        return chainJoin.certain(new Function3<Flow, NestWebView, Throwable, Unit>() { // from class: com.tt.miniapp.view.webcore.WebPageCache.preloadAppWeb.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, NestWebView nestWebView, Throwable th) {
                Flow certain = flow;
                NestWebView nestWebView2 = nestWebView;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (th2 != null) {
                    WebPageCache webPageCache4 = WebPageCache.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("#preloadAppWeb subPage:");
                    sb4.append(z);
                    sb4.append(" (failed)");
                    webPageCache4.logError(StringBuilderCache.release(sb4), th2, nestWebView2);
                } else {
                    WebPageCache webPageCache5 = WebPageCache.INSTANCE;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("#preloadAppWeb subPage:");
                    sb5.append(z);
                    sb5.append(" (success) mWebMapSize=");
                    sb5.append(WebPageCache.mWebMap.size());
                    webPageCache5.logInfo(StringBuilderCache.release(sb5), nestWebView2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final NestWebView takeWebPageFromCache(BdpAppContext appContext, PageRouteParams params, MiniAppFileDao fileDao, BaseBundleModel baseBundle, boolean z, boolean z2) throws Exception {
        NestWebView nestWebView;
        MiniAppMetaInfo miniAppMetaInfo;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        NestWebView nestWebView2 = null;
        if (z2) {
            return null;
        }
        String str = fileDao.cachePkgId;
        WebPageCache$mWebMap$1 webPageCache$mWebMap$1 = mWebMap;
        synchronized (webPageCache$mWebMap$1) {
            PreloadWeb preloadWeb = (PreloadWeb) webPageCache$mWebMap$1.remove((Object) str);
            if (preloadWeb != null) {
                nestWebView = preloadWeb.launchWeb;
                NestWebView nestWebView3 = preloadWeb.subWeb;
                if (nestWebView3 != null) {
                    preloadWeb.launchWeb = nestWebView3;
                    preloadWeb.subWeb = null;
                    webPageCache$mWebMap$1.put(str, preloadWeb);
                }
            } else {
                nestWebView = null;
            }
        }
        WebPageCache webPageCache = INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#takeWebPageFromCache (start) pageUrl=");
        sb.append(params.url);
        sb.append(" forceTTWeb=");
        sb.append(z);
        sb.append(" cacheKey=");
        sb.append(str);
        sb.append(" baseBundle:");
        sb.append(C473130IaC.LIZ(baseBundle));
        webPageCache.logInfo(StringBuilderCache.release(sb), nestWebView);
        if (nestWebView != null) {
            MiniAppFileDao bindFileDao = nestWebView.getBindFileDao();
            if (bindFileDao != null && (miniAppMetaInfo = bindFileDao.metaInfo) != null && !miniAppMetaInfo.isLatestMeta()) {
                webPageCache.logInfo("#takeWebPageFromCache (cacheWeb) failed: not latest meta", nestWebView);
            } else if (isTmaVersionMatched(nestWebView, baseBundle)) {
                if (!nestWebView.hasError() && (nestWebView.isTTWebView() || !z)) {
                    webPageCache.logInfo("#takeWebPageFromCache (cacheWeb) (success)", nestWebView);
                    nestWebView.bindAppContext(appContext, fileDao, params);
                    return nestWebView;
                }
                webPageCache.logInfo("#takeWebPageFromCache (cacheWeb) (failed: is not ttwebview or hasError)", nestWebView);
            } else {
                webPageCache.logInfo("#takeWebPageFromCache (cacheWeb) failed: baseBundle version mismatch", nestWebView);
            }
            nestWebView.destroy();
        }
        synchronized (webPageCache) {
            NestWebView nestWebView4 = mWebIdle;
            if (nestWebView4 != null) {
                if (isTmaVersionMatched(nestWebView4, baseBundle)) {
                    if (!nestWebView4.hasError() && (nestWebView4.isTTWebView() || !z)) {
                        webPageCache.logInfo("#takeWebPageFromCache (idleWeb) (success)", nestWebView4);
                        mWebIdle = null;
                        nestWebView2 = nestWebView4;
                    } else {
                        webPageCache.logInfo("#takeWebPageFromCache (idleWeb) (failed: is not ttwebview or hasError)", nestWebView4);
                        nestWebView4.destroy();
                        mWebIdle = null;
                    }
                } else {
                    webPageCache.logInfo("#takeWebPageFromCache (idleWeb) (failed: baseBundle version mismatch)", nestWebView4);
                    MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
                    Context context = fileDao.LIZ;
                    miniAppBaseBundleManager.getClass();
                    if (Intrinsics.areEqual(C473130IaC.LIZ(baseBundle), C473130IaC.LIZ(MiniAppBaseBundleManager.LIZJ(context, false)))) {
                        nestWebView4.destroy();
                        mWebIdle = null;
                    }
                }
            }
        }
        if (nestWebView2 != null) {
            nestWebView2.bindAppContext(appContext, fileDao, params);
        }
        return nestWebView2;
    }
}
