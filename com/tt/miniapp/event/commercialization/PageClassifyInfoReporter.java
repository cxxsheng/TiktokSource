package com.tt.miniapp.event.commercialization;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVService;
import com.bytedance.bdp.appbase.base.utils.SimpleLruCache;
import com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener;
import com.bytedance.bdp.appbase.strategy.StrategyManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.BaseNativeComponent;
import com.tt.miniapp.component.nativeview.InputComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.util.PictureService;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PageClassifyInfoReporter {
    public static final PageClassifyInfoReporter INSTANCE = new PageClassifyInfoReporter();
    public static final Lazy strategy$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(537));
    public static final Lazy checkList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(536));
    public static final CacheManager cacheManager = new CacheManager();

    private final List<String> getCheckList() {
        return (List) checkList$delegate.getValue();
    }

    public final StrategyManager.Strategy getStrategy() {
        return (StrategyManager.Strategy) strategy$delegate.getValue();
    }

    public final void updateCacheSp() {
        BdpPool.runOnAsyncIfMain(AFLambdaS307S0000000_11.get$arr$(538));
    }

    public static final class CacheManager {
        public SimpleLruCache<String, Long> cacheMap;
        public final long maxCacheDuration;
        public final int maxCacheSize;

        public CacheManager() {
            JSONObject extra;
            JSONObject extra2;
            PageClassifyInfoReporter pageClassifyInfoReporter = PageClassifyInfoReporter.INSTANCE;
            StrategyManager.Strategy strategy = pageClassifyInfoReporter.getStrategy();
            long jOptLong = 86400000;
            if (strategy != null && (extra2 = strategy.getExtra()) != null) {
                jOptLong = extra2.optLong("max_cache_duration", 86400000L);
            }
            this.maxCacheDuration = jOptLong;
            StrategyManager.Strategy strategy2 = pageClassifyInfoReporter.getStrategy();
            int iOptInt = 30;
            if (strategy2 != null && (extra = strategy2.getExtra()) != null) {
                iOptInt = extra.optInt("max_cache_size", 30);
            }
            this.maxCacheSize = iOptInt;
            StrategyManager.Strategy strategy3 = pageClassifyInfoReporter.getStrategy();
            if (strategy3 != null && strategy3.getEnable()) {
                BdpPool.runOnAsyncIfMain(new ALambdaS842S0100000_11(this, 561));
            }
        }

        public final void loadCacheFromSp() {
            JSONObject jSONObject;
            SimpleLruCache<String, Long> simpleLruCache;
            String str = "";
            this.cacheMap = new SimpleLruCache<>(this.maxCacheSize, false);
            try {
                String string = ((BdpAppKVService) BdpManager.getInst().getService(BdpAppKVService.class)).getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "MP_PAGE_CLASSIFY_INFO_CACHE").getString("cache_string", "");
                if (string != null) {
                    str = string;
                }
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ev.com95.pag7", "locafsp", "java/lang/ClassCastException", ProfileManager.VERSION);
                BdpLogger.e("PageClassifyInfoReporter", e);
            }
            BdpLogger.d("PageClassifyInfoReporter", "读取 sp 值: \n".concat(str));
            if (StringsKt__StringsKt.isBlank(str)) {
                return;
            }
            try {
                jSONObject = new JSONObject(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.ev.com95.pag7", "locafsp", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("PageClassifyInfoReporter", th);
                jSONObject = new JSONObject();
            }
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "cacheDataJson.keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                long jOptLong = jSONObject.optLong(key, -1L);
                if (SystemClock.elapsedRealtime() - jOptLong <= this.maxCacheDuration && (simpleLruCache = this.cacheMap) != null) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    simpleLruCache.put(key, Long.valueOf(jOptLong));
                }
            }
        }

        public final void updateCacheSp() {
            final JSONObject jSONObject = new JSONObject();
            SimpleLruCache<String, Long> simpleLruCache = this.cacheMap;
            if (simpleLruCache == null) {
                return;
            }
            simpleLruCache.forEach(new Function1<Map.Entry<? extends String, ? extends Long>, Unit>() { // from class: com.tt.miniapp.event.commercialization.PageClassifyInfoReporter$CacheManager$updateCacheSp$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Map.Entry<? extends String, ? extends Long> entry) throws JSONException {
                    Map.Entry<? extends String, ? extends Long> it = entry;
                    Intrinsics.checkNotNullParameter(it, "it");
                    jSONObject.put(it.getKey(), it.getValue().longValue());
                    return Unit.INSTANCE;
                }
            });
            SharedPreferences sharedPreferences = ((BdpAppKVService) BdpManager.getInst().getService(BdpAppKVService.class)).getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "MP_PAGE_CLASSIFY_INFO_CACHE");
            if (jSONObject.length() <= 0) {
                if (sharedPreferences.contains("cache_string")) {
                    BdpLogger.d("PageClassifyInfoReporter", "执行 sp 清除");
                    sharedPreferences.edit().clear().apply();
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("更新 sp 值: \n");
            sb.append(jSONObject);
            BdpLogger.d("PageClassifyInfoReporter", StringBuilderCache.release(sb));
            sharedPreferences.edit().putString("cache_string", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
        }

        public final boolean isHitCache(String cacheId) {
            Long l;
            Intrinsics.checkNotNullParameter(cacheId, "cacheId");
            SimpleLruCache<String, Long> simpleLruCache = this.cacheMap;
            if (simpleLruCache != null && (l = simpleLruCache.get(cacheId)) != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= this.maxCacheDuration) {
                    return true;
                }
                SimpleLruCache<String, Long> simpleLruCache2 = this.cacheMap;
                if (simpleLruCache2 != null) {
                    simpleLruCache2.LIZ(cacheId);
                }
            }
            return false;
        }

        public final void updateCache(String cacheId, long j) {
            Intrinsics.checkNotNullParameter(cacheId, "cacheId");
            SimpleLruCache<String, Long> simpleLruCache = this.cacheMap;
            if (simpleLruCache != null) {
                simpleLruCache.put(cacheId, Long.valueOf(j));
            }
        }
    }

    public final void reportEvent(MiniAppContext miniAppContext, JSONObject jSONObject) {
        BdpPool.runOnAsyncIfMain(new ALambdaS536S0200000_11(miniAppContext, jSONObject, 120));
    }

    private final boolean needReport(String str, String str2) {
        StrategyManager.Strategy strategy = getStrategy();
        if (strategy != null && strategy.getEnable() && getCheckList().contains(str) && !cacheManager.isHitCache(str2)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getSnapshotUploadResult(MiniAppContext miniAppContext, AppbrandSinglePage appbrandSinglePage) throws InterruptedException {
        boolean z;
        JSONObject extra;
        StrategyManager.Strategy strategy = getStrategy();
        if (strategy != null && (extra = strategy.getExtra()) != null && extra.optBoolean("snapshot_enable", false)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return "";
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        try {
            ((PictureService) miniAppContext.getService(PictureService.class)).getPageSnapshot(appbrandSinglePage, 360.0f, new ValueCallback() { // from class: com.tt.miniapp.event.commercialization.PageClassifyInfoReporter.getSnapshotUploadResult.1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Bitmap bitmap) {
                    SecurityCheckService securityCheckService = (SecurityCheckService) BdpManager.getInst().getService(SecurityCheckService.class);
                    final Ref.ObjectRef<String> objectRef2 = objectRef;
                    final CountDownLatch countDownLatch2 = countDownLatch;
                    securityCheckService.uploadImage(bitmap, new BdpHostImageXUploadListener() { // from class: com.tt.miniapp.event.commercialization.PageClassifyInfoReporter.getSnapshotUploadResult.1.1
                        @Override // com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener
                        public void onResult(boolean z2, String str, String str2, Map<String, ? extends Object> map) {
                            Ref.ObjectRef<String> objectRef3 = objectRef2;
                            Object obj = str;
                            if (str == null) {
                                obj = (T) "";
                            }
                            objectRef3.element = (T) obj;
                            countDownLatch2.countDown();
                        }
                    });
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.ev.com95.pag11", "gsnupres", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("截图失败，error = \n");
            sb.append(th);
            BdpLogger.e("PageClassifyInfoReporter", StringBuilderCache.release(sb));
            objectRef.element = "";
            countDownLatch.countDown();
        }
        countDownLatch.await(20L, TimeUnit.SECONDS);
        return (String) objectRef.element;
    }

    public final void reportWhenLeavePage(final MiniAppContext appContext, final AppbrandSinglePage page) {
        final String routeId;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(page, "page");
        String appId = appContext.getAppInfo().getAppId();
        if (appId == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(appId);
        sb.append(page.getPageUrl());
        final String strRelease = StringBuilderCache.release(sb);
        if (!needReport(appId, strRelease)) {
            return;
        }
        final JSONObject jSONObject = new JSONObject();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        appendInputTextData(appContext, jSONObject, "input");
        appendInputTextData(appContext, jSONObject, "textarea");
        final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        BaseRenderView renderView = page.getRenderView();
        if (renderView == null || (routeId = renderView.getRouteId()) == null) {
            routeId = "";
        }
        final long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        IBdpService service = BdpManager.getInst().getService(FeatureCenterService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(Fea…enterService::class.java)");
        ((FeatureCenterService) service).getScriptFeature(appContext, page, "var jsonResult = { \"full_text\" : document.getElementsByTagName(\"*\")[0].getElementsByTagName(\"body\")[0].innerText }\njsonResult\n", new ValueCallback() { // from class: com.tt.miniapp.event.commercialization.PageClassifyInfoReporter.reportWhenLeavePage.1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(String str) {
                final String strOptString = "";
                final long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
                try {
                    strOptString = new JSONObject(str).optString("full_text", "");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.ev.com95.PageClassifyInfoReporter$reportWhenLeavePage$1", "orec1va", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("PageClassifyInfoReporter", e);
                }
                BdpTask.TaskType taskType = BdpTask.TaskType.IO;
                final MiniAppContext miniAppContext = appContext;
                final AppbrandSinglePage appbrandSinglePage = page;
                final JSONObject jSONObject2 = jSONObject;
                final String str2 = routeId;
                final long j = jElapsedRealtime2;
                final String str3 = strRelease;
                BdpPool.execute(taskType, new Function0<Unit>() { // from class: com.tt.miniapp.event.commercialization.PageClassifyInfoReporter.reportWhenLeavePage.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException, InterruptedException {
                        PageClassifyInfoReporter pageClassifyInfoReporter = PageClassifyInfoReporter.INSTANCE;
                        String snapshotUploadResult = pageClassifyInfoReporter.getSnapshotUploadResult(miniAppContext, appbrandSinglePage);
                        jSONObject2.put("page_url", appbrandSinglePage.getPageUrl());
                        jSONObject2.put("route_id", str2);
                        jSONObject2.put("page_text", strOptString);
                        jSONObject2.put("extract_duration", jElapsedRealtime4);
                        jSONObject2.put("input_extract_duration", j);
                        jSONObject2.put("screen_pic", snapshotUploadResult);
                        pageClassifyInfoReporter.reportEvent(miniAppContext, jSONObject2);
                        PageClassifyInfoReporter.cacheManager.updateCache(str3, SystemClock.elapsedRealtime());
                        return Unit.INSTANCE;
                    }
                });
            }
        }, true);
    }

    private final void appendInputTextData(MiniAppContext miniAppContext, JSONObject jSONObject, String str) throws JSONException {
        InputComponent inputComponent;
        List<BaseAppComponent> componentsByName = ((NativeComponentService) miniAppContext.getService(NativeComponentService.class)).getComponentsByName(str);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("input_text");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        for (BaseNativeComponent baseNativeComponent : componentsByName) {
            KeyEvent.Callback view = baseNativeComponent.getView();
            if ((view instanceof InputComponent) && (inputComponent = (InputComponent) view) != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", baseNativeComponent.getComponentId());
                jSONObject2.put("text", inputComponent.getValue());
                jSONObject2.put("type", str);
                jSONArrayOptJSONArray.put(jSONObject2);
            }
        }
        jSONObject.put("input_text", jSONArrayOptJSONArray);
    }
}
