package com.tt.miniapp.jsworker.preload;

import android.app.Application;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ListOptional;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsworker.WorkerPrefetchSetting;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS163S0110000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Cache;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.cache.InternalCache;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class WebImageCachePool {
    public static final Application application;
    public static final Lazy cacheFile$delegate;
    public static final WebImageCachePool$lifeObserver$1 lifeObserver;
    public static final Lazy mClient$delegate;
    public static final Lazy mProxyCache$delegate;
    public static InternalCache sInternalCache;
    public static final Lazy useTTNetOkHttp$delegate;
    public static final WebImageCachePool INSTANCE = new WebImageCachePool();
    public static final ConcurrentHashMap<String, ImageRecordCache> imageReqRecordMap = new ConcurrentHashMap<>();
    public static final GroupConfig groupTask = BdpTask.Companion.produceGroup(3);

    @JvmStatic
    public static /* synthetic */ void getApplication$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCacheFile$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getGroupTask$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLifeObserver$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMClient$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMProxyCache$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSInternalCache$annotations() {
    }

    public static final File getCacheFile() {
        return (File) cacheFile$delegate.getValue();
    }

    public static final OkHttpClient getMClient() {
        return (OkHttpClient) mClient$delegate.getValue();
    }

    public static final Cache getMProxyCache() {
        return (Cache) mProxyCache$delegate.getValue();
    }

    public final OkHttpClient getClient() {
        OkHttpClient mClient = getMClient();
        Intrinsics.checkNotNullExpressionValue(mClient, "mClient");
        return mClient;
    }

    public final boolean getUseTTNetOkHttp() {
        return ((Boolean) useTTNetOkHttp$delegate.getValue()).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [com.tt.miniapp.jsworker.preload.WebImageCachePool$lifeObserver$1] */
    static {
        Application application2 = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application2, "getApplication()");
        application = application2;
        cacheFile$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(NitaOptAB.OPEN_ALL));
        mClient$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1443));
        useTTNetOkHttp$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(548));
        mProxyCache$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(128));
        lifeObserver = new ILifecycleObserver() { // from class: com.tt.miniapp.jsworker.preload.WebImageCachePool$lifeObserver$1
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                BdpAppContext bdpAppContext;
                String appId;
                ImageRecordCache imageRecordCacheRemove;
                ArrayList<ImageReqRecord> arrayList;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if ((source instanceof BdpAppContext) && (bdpAppContext = (BdpAppContext) source) != null && (appId = bdpAppContext.getAppInfo().getAppId()) != null && event == Lifecycle.Event.ON_DESTROY && (imageRecordCacheRemove = WebImageCachePool.imageReqRecordMap.remove(appId)) != null && (arrayList = imageRecordCacheRemove.loadRecordList) != null) {
                    arrayList.clear();
                }
            }
        };
    }

    private final boolean isWorkerEnableImageCache(BdpAppContext bdpAppContext) {
        if (!((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).isWorkerInjectReady()) {
            return false;
        }
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        if (!WorkerPrefetchSetting.isImageEnable(appId)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final ImageRecordCache getOrCreateAppImageRecordCache(BdpAppContext bdpAppContext) {
        final String appId;
        ImageRecordCache imageRecordCachePutIfAbsent;
        if (bdpAppContext == null || bdpAppContext.isDestroyed() || (appId = bdpAppContext.getAppInfo().getAppId()) == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            imageRecordCachePutIfAbsent = imageReqRecordMap.computeIfAbsent(appId, new Function() { // from class: com.tt.miniapp.jsworker.preload.WebImageCachePool$getOrCreateAppImageRecordCache$recordCache$1
                @Override // java.util.function.Function
                public final ImageRecordCache apply(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new ImageRecordCache(appId);
                }
            });
        } else {
            ConcurrentHashMap<String, ImageRecordCache> concurrentHashMap = imageReqRecordMap;
            ImageRecordCache imageRecordCache = concurrentHashMap.get(appId);
            if (imageRecordCache != null || (imageRecordCachePutIfAbsent = concurrentHashMap.putIfAbsent(appId, (imageRecordCache = new ImageRecordCache(appId)))) == null) {
                imageRecordCachePutIfAbsent = imageRecordCache;
            }
        }
        Intrinsics.checkNotNullExpressionValue(imageRecordCachePutIfAbsent, "appId = appContext.appIn…g\n            }\n        }");
        if (imageRecordCachePutIfAbsent.hasRegisterLifecycle.compareAndSet(false, true)) {
            bdpAppContext.addLifeObserver(lifeObserver);
        }
        return imageRecordCachePutIfAbsent;
    }

    @JvmStatic
    public static final String getUrlClearQuery(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri uri = Uri.parse(url);
            String path = uri.getPath();
            if (path == null) {
                return url;
            }
            String str = (String) CollectionsKt___CollectionsKt.lastOrNull(StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null));
            boolean z = false;
            if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".", false, 2, (Object) null)) {
                z = true;
            }
            if (z) {
                String string = uri.buildUpon().clearQuery().toString();
                Intrinsics.checkNotNullExpressionValue(string, "uri.buildUpon().clearQuery().toString()");
                return string;
            }
            return url;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.jsw.pre1.web29", "gurcleq", "java/lang/Throwable", ProfileManager.VERSION);
            return url;
        }
    }

    @JvmStatic
    public static final void workerDownloadImages(BdpAppContext bdpAppContext, ArrayList<String> urls) {
        IAppInfo appInfo;
        Intrinsics.checkNotNullParameter(urls, "urls");
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
            appInfo.getAppId();
        }
        downloadImages(bdpAppContext, urls).start();
    }

    @JvmStatic
    public static final Chain<List<Boolean>> downloadImages(BdpAppContext bdpAppContext, final ArrayList<String> arrayList) {
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onIO();
        builder.group(groupTask);
        chainCreate.postOnTask(builder);
        ListOptional<N> listOptionalAsList = chainCreate.asList(new Function2<Flow, Object, List<? extends String>>() { // from class: com.tt.miniapp.jsworker.preload.WebImageCachePool.downloadImages.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends String> invoke(Flow flow, Object obj) {
                Flow asList = flow;
                Intrinsics.checkNotNullParameter(asList, "$this$asList");
                return arrayList;
            }
        });
        listOptionalAsList.autoPost();
        return listOptionalAsList.eachJoin(new ALambdaS983S0100000_47(bdpAppContext, 15));
    }

    private final Set<Integer> isLcpImageCacheUrlCode(BdpAppContext bdpAppContext, String path) {
        MiniAppMetaInfo miniAppMetaInfo;
        MetaInfo metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
        if (!WorkerPrefetchSetting.getLcpImageEnable() || !(metaInfo instanceof MiniAppMetaInfo) || (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(path, "path");
        Object value = miniAppMetaInfo.LJJIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-lcpImagePathMap>(...)");
        return (Set) ((Map) value).get(path);
    }

    @JvmStatic
    public static final Cache newProxyCache(File file, long j) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        InternalCache internalCache;
        Cache cache = new Cache(file, j);
        if (!WorkerPrefetchSetting.getImgCacheIgnoreQuery()) {
            return cache;
        }
        try {
            Field declaredField = Cache.class.getDeclaredField("internalCache");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(cache);
            if ((obj instanceof InternalCache) && (internalCache = (InternalCache) obj) != null) {
                ProxyInternalCache proxyInternalCache = new ProxyInternalCache(internalCache);
                sInternalCache = proxyInternalCache;
                declaredField.set(cache, proxyInternalCache);
                return cache;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.jsw.pre1.web29", "nepro3ca", "java/lang/Exception", ProfileManager.VERSION);
        }
        return cache;
    }

    @JvmStatic
    public static final void requestLcpImage(SchemaInfo schemaInfo, boolean z) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        if (!WorkerPrefetchSetting.getLcpImageEnable()) {
            return;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.join(new ALambdaS948S0100000_11(schemaInfo, 578)).map(AFLambdaS424S0000000_11.get$arr$(207)).nullJoin(new ALambdaS948S0100000_11(schemaInfo, 579)).join(new ALambdaS163S0110000_11(z, schemaInfo, 8)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:? A[LOOP:1: B:51:0x0096->B:102:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x007b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[LOOP:0: B:22:0x0049->B:97:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00c8 A[SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject getLcpImagePrefetchStatus(com.bytedance.bdp.appbase.context.BdpAppContext r10, java.lang.String r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.jsworker.preload.WebImageCachePool.getLcpImagePrefetchStatus(com.bytedance.bdp.appbase.context.BdpAppContext, java.lang.String):org.json.JSONObject");
    }

    @JvmStatic
    public static final JSONObject getPrefetchStatistics(BdpAppContext bdpAppContext, long j) {
        IAppInfo appInfo;
        String appId;
        ImageRecordCache imageRecordCache;
        if (bdpAppContext == null || (appInfo = bdpAppContext.getAppInfo()) == null || (appId = appInfo.getAppId()) == null || (imageRecordCache = imageReqRecordMap.get(appId)) == null) {
            return null;
        }
        imageRecordCache.isLcpReached.set(true);
        ImagePrefetchData imagePrefetchData = new ImagePrefetchData();
        ArrayList arrayList = new ArrayList();
        synchronized (imageRecordCache.prefetchRecordList) {
            arrayList.addAll(imageRecordCache.prefetchRecordList);
        }
        ArrayList arrayList2 = new ArrayList();
        synchronized (imageRecordCache.loadRecordList) {
            arrayList2.addAll(imageRecordCache.loadRecordList);
        }
        imagePrefetchData.prefetchImageCount = arrayList.size();
        HashMap map = new HashMap();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ImageReqRecord imageReqRecord = (ImageReqRecord) it.next();
            if (map.get(imageReqRecord.baseUrl) == null) {
                map.put(imageReqRecord.baseUrl, imageReqRecord);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ImageReqRecord imageReqRecord2 = (ImageReqRecord) it2.next();
            if (imageReqRecord2.hitCache) {
                imagePrefetchData.imageCacheCount++;
            }
            WebImageCachePool webImageCachePool = INSTANCE;
            if (webImageCachePool.getUseTTNetOkHttp() && imageReqRecord2.hitCacheTTOkHttp) {
                imagePrefetchData.imageCacheCountTTOkhttp++;
            }
            ImageReqRecord imageReqRecord3 = (ImageReqRecord) map.get(imageReqRecord2.baseUrl);
            boolean z = false;
            if (imageReqRecord3 != null && imageReqRecord3.hitCache) {
                z = true;
            }
            if (z) {
                imagePrefetchData.prefetchHitCount++;
                if (webImageCachePool.getUseTTNetOkHttp() && imageReqRecord3.hitCacheTTOkHttp) {
                    imagePrefetchData.prefetchHitCountTTOkhttp++;
                }
            } else if (imageReqRecord3 == null) {
                imagePrefetchData.notUsePrefetchList.add(imageReqRecord2.baseUrl);
            } else if (Intrinsics.areEqual(imageReqRecord2.reqSuccess, Boolean.FALSE)) {
                imagePrefetchData.imageRespFailedList.add(imageReqRecord2.baseUrl);
            } else if (imageReqRecord3.startTime < imageReqRecord2.startTime) {
                imagePrefetchData.loadImageBeforePrefetchList.add(imageReqRecord2.baseUrl);
            } else if (imageReqRecord3.finishTime < imageReqRecord2.finishTime) {
                imagePrefetchData.imageRespNotFinishList.add(imageReqRecord2.baseUrl);
            }
        }
        return imagePrefetchData.toJSON();
    }

    @JvmStatic
    public static final void requestLcpImageWithMeta(MiniAppMetaInfo metaInfo, boolean z, String str) {
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        if (!WorkerPrefetchSetting.getLcpImageEnable()) {
            return;
        }
        getRequestLcpImageWithMetaCn(metaInfo, z, str).start();
    }

    @JvmStatic
    public static final Chain<Unit> getRequestLcpImageWithMetaCn(final MiniAppMetaInfo miniAppMetaInfo, final boolean z, final String str) {
        return Chain.Companion.create().map(new Function2<Flow, Object, ArrayList<String>>() { // from class: com.tt.miniapp.jsworker.preload.WebImageCachePool.getRequestLcpImageWithMetaCn.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:12:0x003a A[PHI: r1
              0x003a: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v10 java.lang.String), (r1v11 java.lang.String) binds: [B:7:0x0020, B:9:0x0030, B:11:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.util.ArrayList<java.lang.String> invoke(com.bytedance.bdp.appbase.chain.Flow r12, java.lang.Object r13) throws com.bytedance.bdp.appbase.chain.Event {
                /*
                    r11 = this;
                    com.bytedance.bdp.appbase.chain.Flow r12 = (com.bytedance.bdp.appbase.chain.Flow) r12
                    java.lang.String r0 = "$this$map"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo r0 = r2
                    org.json.JSONObject r1 = r0.getOriginData()
                    java.lang.String r0 = "lcp_image"
                    org.json.JSONObject r3 = r1.optJSONObject(r0)
                    if (r3 == 0) goto Lea
                    java.lang.String r0 = "resources"
                    org.json.JSONObject r2 = r3.optJSONObject(r0)
                    if (r2 == 0) goto Le1
                    java.lang.String r1 = r3
                    if (r1 != 0) goto L3a
                    com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo r0 = r2
                    kotlin.Lazy r0 = r0.LJJIJIIJIL
                    java.lang.Object r1 = r0.getValue()
                    java.lang.String r1 = (java.lang.String) r1
                    int r0 = r1.length()
                    if (r0 > 0) goto L3a
                    java.lang.String r0 = "entry_path"
                    java.lang.String r1 = r3.optString(r0)
                    if (r1 == 0) goto Ld8
                L3a:
                    int r0 = r1.length()
                    if (r0 == 0) goto Ld8
                    org.json.JSONArray r6 = r2.optJSONArray(r1)
                    if (r6 == 0) goto Lcf
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r5.<init>()
                    boolean r0 = r4
                    if (r0 == 0) goto La7
                    double r9 = com.tt.miniapp.jsworker.WorkerPrefetchSetting.getLcpImagePreloadThresholdRatio()
                L53:
                    int r8 = r6.length()
                    r4 = 0
                L58:
                    if (r4 >= r8) goto Lac
                    org.json.JSONObject r3 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r6, r4)
                    java.lang.String r2 = "ratio"
                    r0 = 0
                    double r2 = r3.optDouble(r2, r0)
                    r7 = 1120403456(0x42c80000, float:100.0)
                    double r0 = (double) r7
                    double r2 = r2 * r0
                    long r2 = java.lang.Math.round(r2)
                    r0 = 100
                    long r2 = java.lang.Math.min(r0, r2)
                    r0 = 0
                    long r2 = java.lang.Math.max(r0, r2)
                    float r0 = (float) r2
                    float r0 = r0 / r7
                    double r0 = (double) r0
                    int r7 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
                    if (r7 < 0) goto La4
                    org.json.JSONObject r0 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r6, r4)
                    java.lang.String r7 = "url"
                    java.lang.String r1 = r0.optString(r7)
                    if (r1 == 0) goto La4
                    int r0 = r1.length()
                    if (r0 == 0) goto La4
                    int r0 = (int) r2
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r5.add(r0)
                La4:
                    int r4 = r4 + 1
                    goto L58
                La7:
                    double r9 = com.tt.miniapp.jsworker.WorkerPrefetchSetting.getLcpImageStartUpThresholdRatio()
                    goto L53
                Lac:
                    com.tt.miniapp.jsworker.preload.WebImageCachePool$getRequestLcpImageWithMetaCn$1$1<T> r0 = new java.util.Comparator() { // from class: com.tt.miniapp.jsworker.preload.WebImageCachePool.getRequestLcpImageWithMetaCn.1.1
                        static {
                            /*
                                com.tt.miniapp.jsworker.preload.WebImageCachePool$getRequestLcpImageWithMetaCn$1$1 r0 = new com.tt.miniapp.jsworker.preload.WebImageCachePool$getRequestLcpImageWithMetaCn$1$1
                                r0.<init>()
                                
                                // error: 0x0005: SPUT (r0 I:com.tt.miniapp.jsworker.preload.WebImageCachePool$getRequestLcpImageWithMetaCn$1$1<T>) com.tt.miniapp.jsworker.preload.WebImageCachePool.getRequestLcpImageWithMetaCn.1.1.INSTANCE com.tt.miniapp.jsworker.preload.WebImageCachePool$getRequestLcpImageWithMetaCn$1$1
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.jsworker.preload.WebImageCachePool.C2435821.C04361.<clinit>():void");
                        }

                        {
                            /*
                                r0 = this;
                                r0.<init>()
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.jsworker.preload.WebImageCachePool.C2435821.C04361.<init>():void");
                        }

                        @Override // java.util.Comparator
                        public /* bridge */ /* synthetic */ int compare(java.lang.Object r2, java.lang.Object r3) {
                            /*
                                r1 = this;
                                kotlin.Pair r2 = (kotlin.Pair) r2
                                kotlin.Pair r3 = (kotlin.Pair) r3
                                int r0 = r1.compare(r2, r3)
                                return r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.jsworker.preload.WebImageCachePool.C2435821.C04361.compare(java.lang.Object, java.lang.Object):int");
                        }

                        @Override // java.util.Comparator
                        public final int compare(kotlin.Pair<java.lang.Integer, java.lang.String> r3, kotlin.Pair<java.lang.Integer, java.lang.String> r4) {
                            /*
                                r2 = this;
                                java.lang.Object r0 = r4.getFirst()
                                java.lang.Number r0 = (java.lang.Number) r0
                                int r1 = r0.intValue()
                                java.lang.Object r0 = r3.getFirst()
                                java.lang.Number r0 = (java.lang.Number) r0
                                int r0 = r0.intValue()
                                int r1 = r1 - r0
                                return r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.jsworker.preload.WebImageCachePool.C2435821.C04361.compare(kotlin.Pair, kotlin.Pair):int");
                        }
                    }
                    kotlin.collections.CollectionsKt.sortWith(r5, r0)
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    java.util.Iterator r1 = r5.iterator()
                Lba:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto Lce
                    java.lang.Object r0 = r1.next()
                    kotlin.Pair r0 = (kotlin.Pair) r0
                    java.lang.Object r0 = r0.getSecond()
                    r2.add(r0)
                    goto Lba
                Lce:
                    return r2
                Lcf:
                    com.bytedance.bdp.appbase.chain.Event r1 = new com.bytedance.bdp.appbase.chain.Event
                    java.lang.String r0 = "no url list"
                    r1.<init>(r0)
                    throw r1
                Ld8:
                    com.bytedance.bdp.appbase.chain.Event r1 = new com.bytedance.bdp.appbase.chain.Event
                    java.lang.String r0 = "no entry path"
                    r1.<init>(r0)
                    throw r1
                Le1:
                    com.bytedance.bdp.appbase.chain.Event r1 = new com.bytedance.bdp.appbase.chain.Event
                    java.lang.String r0 = "resources is empty"
                    r1.<init>(r0)
                    throw r1
                Lea:
                    com.bytedance.bdp.appbase.chain.Event r1 = new com.bytedance.bdp.appbase.chain.Event
                    java.lang.String r0 = "no lcp image resource"
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.jsworker.preload.WebImageCachePool.C2435821.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).join(AFLambdaS424S0000000_11.get$arr$(206)).certain(new Function3<Flow, List<? extends Boolean>, Throwable, Unit>() { // from class: com.tt.miniapp.jsworker.preload.WebImageCachePool.getRequestLcpImageWithMetaCn.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, List<? extends Boolean> list, Throwable th) {
                String strRelease;
                Flow certain = flow;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getRequestLcpImageWithMetaCn appId:");
                sb.append(miniAppMetaInfo.appId);
                sb.append(" isPreload:");
                sb.append(z);
                sb.append(' ');
                if (th2 == null) {
                    strRelease = "success";
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("err:");
                    sb2.append(th2.getMessage());
                    strRelease = StringBuilderCache.release(sb2);
                }
                sb.append(strRelease);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.i("WebImageCachePool", objArr);
                return Unit.INSTANCE;
            }
        });
    }

    public final BdpHostRequest newRequestWithOk(String url, boolean z, CacheControl cacheControl) {
        Intrinsics.checkNotNullParameter(url, "url");
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
        if (cacheControl != null) {
            String string = cacheControl.toString();
            Intrinsics.checkNotNullExpressionValue(string, "cacheControl.toString()");
            builder.addHeader("Cache-Control", string);
        }
        builder.addHeader("x-metasec-bypass-ttnet-features", ProfileManager.VERSION);
        builder.addHeader("x-tt-bypass-dp", ProfileManager.VERSION);
        builder.addHeader("x-metasec-bypass-okhttp-cookie", ProfileManager.VERSION);
        BdpHostRequest bdpHostRequest = new BdpHostRequest(url, "GET", null, z, false, false, false, builder.build(), null, 60000L, 60000L, 60000L);
        bdpHostRequest.setOkHttpRequestClientBuilderHook(new BdpHostRequest.IOkHttpRequestClientBuilderHook() { // from class: com.tt.miniapp.jsworker.preload.WebImageCachePool.newRequestWithOk.2
            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpHostRequest.IOkHttpRequestClientBuilderHook
            public void addBuilderConfig(Object builder2) {
                Intrinsics.checkNotNullParameter(builder2, "builder");
                if (builder2 instanceof OkHttpClient.Builder) {
                    ((OkHttpClient.Builder) builder2).cache(WebImageCachePool.getMProxyCache());
                }
            }
        });
        return bdpHostRequest;
    }

    @JvmStatic
    public static final WebResourceResponse getWebImageCacheResp(BdpAppContext bdpAppContext, WebResourceRequest webRequest, String path, boolean z) {
        Set<Integer> setIsLcpImageCacheUrlCode;
        HashSet<Integer> hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Map<String, String> requestHeaders;
        boolean z7;
        Intrinsics.checkNotNullParameter(webRequest, "webRequest");
        Intrinsics.checkNotNullParameter(path, "path");
        if (bdpAppContext == null) {
            return null;
        }
        WebImageCachePool webImageCachePool = INSTANCE;
        boolean zIsWorkerEnableImageCache = webImageCachePool.isWorkerEnableImageCache(bdpAppContext);
        if (!zIsWorkerEnableImageCache) {
            ImageRecordCache imageRecordCache = imageReqRecordMap.get(bdpAppContext.getAppInfo().getAppId());
            if (imageRecordCache != null) {
                hashSet = imageRecordCache.reqFinImgCacheUrlCode;
            } else {
                hashSet = null;
            }
            setIsLcpImageCacheUrlCode = webImageCachePool.isLcpImageCacheUrlCode(bdpAppContext, path);
            if (hashSet == null && setIsLcpImageCacheUrlCode == null) {
                return null;
            }
        } else {
            setIsLcpImageCacheUrlCode = null;
            hashSet = null;
        }
        Uri url = webRequest.getUrl();
        if (url == null) {
            return null;
        }
        if (z) {
            if (!StringsKt__StringsJVMKt.equals("GET", webRequest.getMethod(), true) || ((Build.VERSION.SDK_INT >= 24 && webRequest.isRedirect()) || ((!StringsKt__StringsJVMKt.equals("http", url.getScheme(), true) && !StringsKt__StringsJVMKt.equals("https", url.getScheme(), true)) || (requestHeaders = webRequest.getRequestHeaders()) == null))) {
                return null;
            }
            String str = requestHeaders.get("Accept");
            if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "image/", false, 2, (Object) null)) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (!z7) {
                return null;
            }
        }
        long jNanoTime = System.nanoTime();
        String string = url.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        PreloadImageConfig preloadImageConfig = new PreloadImageConfig(string);
        if (!zIsWorkerEnableImageCache) {
            if (hashSet != null && hashSet.contains(Integer.valueOf(preloadImageConfig.cacheUrl.hashCode()))) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                if (setIsLcpImageCacheUrlCode != null && setIsLcpImageCacheUrlCode.contains(Integer.valueOf(string.hashCode()))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (!z6) {
                    if (DebugUtil.DEBUG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getWebImageCacheResp not lcp url cost:");
                        sb.append((System.nanoTime() - jNanoTime) / 1000);
                        BdpLogger.d("WebImageCachePool", StringBuilderCache.release(sb));
                    }
                    return null;
                }
            }
        }
        try {
            ImageReqRecord imageReqRecord = new ImageReqRecord(preloadImageConfig.cacheUrl, System.currentTimeMillis());
            ImageRecordCache orCreateAppImageRecordCache = getOrCreateAppImageRecordCache(bdpAppContext);
            if (orCreateAppImageRecordCache != null && !orCreateAppImageRecordCache.isLcpReached.get()) {
                synchronized (orCreateAppImageRecordCache.loadRecordList) {
                    orCreateAppImageRecordCache.loadRecordList.add(imageReqRecord);
                }
            }
            CacheControl.Builder builder = new CacheControl.Builder();
            builder.onlyIfCached();
            if (WorkerPrefetchSetting.getFocusImgCacheMaxStaleSeconds() > 0) {
                builder.maxStale(WorkerPrefetchSetting.getFocusImgCacheMaxStaleSeconds(), TimeUnit.SECONDS);
            }
            CacheControl cacheControlBuild = builder.build();
            if (webImageCachePool.getUseTTNetOkHttp()) {
                BdpHostResponse bdpHostResponseExecute = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).newCall(webImageCachePool.newRequestWithOk(string, false, cacheControlBuild)).execute();
                imageReqRecord.reqSuccess = Boolean.valueOf(bdpHostResponseExecute.isSuccessful());
                imageReqRecord.finishTime = System.currentTimeMillis();
                if (!bdpHostResponseExecute.isSuccessful()) {
                    if (DebugUtil.DEBUG) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getWebImageCacheResp-tt-okhttp url:");
                        sb2.append(preloadImageConfig.url);
                        sb2.append(" failed,msg:");
                        sb2.append(bdpHostResponseExecute.getMessage());
                        sb2.append(" cost:");
                        sb2.append((System.nanoTime() - jNanoTime) / 1000);
                        BdpLogger.d("WebImageCachePool", StringBuilderCache.release(sb2));
                    }
                    return null;
                }
                BdpResponseBody body = bdpHostResponseExecute.getBody();
                if (body == null) {
                    return null;
                }
                imageReqRecord.hitCache = true;
                imageReqRecord.hitCacheTTOkHttp = true;
                Map<String, String> map = bdpHostResponseExecute.getHeaders().toMap(false, true);
                HashMap map2 = new HashMap();
                map2.put("Access-Control-Allow-Origin", "*");
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    StringBuilder sb3 = new StringBuilder();
                    String value = entry.getValue();
                    for (int i = 0; i < value.length(); i++) {
                        char cCharAt = value.charAt(i);
                        if (sb3.length() <= 0) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb3.append(cCharAt);
                    }
                    String key = entry.getKey();
                    String string2 = sb3.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "value.toString()");
                    map2.put(key, string2);
                }
                if (DebugUtil.DEBUG) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("getWebImageCacheResp-tt-okhttp url:");
                    sb4.append(preloadImageConfig.url);
                    sb4.append(" success fromCache:");
                    sb4.append(bdpHostResponseExecute.getFromCache());
                    sb4.append(" cost:");
                    sb4.append((System.nanoTime() - jNanoTime) / 1000);
                    BdpLogger.d("WebImageCachePool", StringBuilderCache.release(sb4));
                }
                String strContentType = body.contentType();
                strContentType.toString();
                return new WebResourceResponse(strContentType, "UTF-8", bdpHostResponseExecute.getCode(), "ok", map2, body);
            }
            Request.Builder builder2 = new Request.Builder();
            builder2.get();
            builder2.tag(preloadImageConfig);
            builder2.url(preloadImageConfig.url);
            builder2.cacheControl(cacheControlBuild);
            Response responseExecute = getMClient().newCall(builder2.build()).execute();
            imageReqRecord.reqSuccess = Boolean.valueOf(responseExecute.isSuccessful());
            imageReqRecord.finishTime = System.currentTimeMillis();
            if (!responseExecute.isSuccessful()) {
                if (DebugUtil.DEBUG) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("getWebImageCacheResp url:");
                    sb5.append(preloadImageConfig.url);
                    sb5.append(" failed,msg:");
                    sb5.append(responseExecute.message());
                    sb5.append(" cost:");
                    sb5.append((System.nanoTime() - jNanoTime) / 1000);
                    BdpLogger.d("WebImageCachePool", StringBuilderCache.release(sb5));
                }
                return null;
            }
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseBodyBody == null) {
                return null;
            }
            imageReqRecord.hitCache = true;
            Headers.Builder builderNewBuilder = responseExecute.headers().newBuilder();
            builderNewBuilder.add("Access-Control-Allow-Origin", "*");
            Map<String, List<String>> headers = builderNewBuilder.build().toMultimap();
            HashMap map3 = new HashMap();
            Intrinsics.checkNotNullExpressionValue(headers, "headers");
            for (Map.Entry<String, List<String>> entry2 : headers.entrySet()) {
                StringBuilder sb6 = new StringBuilder();
                List<String> value2 = entry2.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "entry.value");
                for (String str2 : value2) {
                    if (sb6.length() <= 0) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        sb6.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb6.append(str2);
                }
                String key2 = entry2.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "entry.key");
                String string3 = sb6.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "value.toString()");
                map3.put(key2, string3);
            }
            if (DebugUtil.DEBUG) {
                Object[] objArr = new Object[1];
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("getWebImageCacheResp url:");
                sb7.append(preloadImageConfig.url);
                sb7.append(" success fromCache:");
                if (responseExecute.cacheResponse() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb7.append(z2);
                sb7.append(" cost:");
                sb7.append((System.nanoTime() - jNanoTime) / 1000);
                objArr[0] = StringBuilderCache.release(sb7);
                BdpLogger.d("WebImageCachePool", objArr);
            }
            return new WebResourceResponse(String.valueOf(responseBodyBody.contentType()), "UTF-8", responseExecute.code(), "ok", map3, responseBodyBody.byteStream());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.jsw.pre1.web29", "gweimcares11", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("getWebImageCacheResp url:");
            sb8.append(url);
            sb8.append(" error:");
            BdpLogger.e("WebImageCachePool", StringBuilderCache.release(sb8), th);
            return null;
        }
    }
}
