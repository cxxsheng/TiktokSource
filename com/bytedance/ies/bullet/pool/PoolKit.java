package com.bytedance.ies.bullet.pool;

import X.C1224980hsD;
import X.C1532920pst;
import X.C1532930psu;
import X.C1532950psw;
import X.C1532960psx;
import X.C1532970psy;
import X.C1532980psz;
import X.C1533000pt1;
import X.C1533010pt2;
import X.C530460KkT;
import X.C897010Z0u;
import android.app.ActivityManager;
import android.app.Application;
import android.net.Uri;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.CacheItemStatus;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.Event;
import com.bytedance.ies.bullet.service.base.IEventObserver;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.IPreRenderConfig;
import com.bytedance.ies.bullet.service.base.IUniqueSchemaConverter;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PoolKit {
    public static final C1533010pt2 Companion = new Object() { // from class: X.0pt2
    };
    public final String bid;
    public final IPreRenderConfig config;
    public final Lazy enableBulletPrerenderCallMonitor$delegate;
    public final Lazy enableBulletPrerenderGovern$delegate;
    public IEventObserver mEventObserver;
    public C1532930psu mKeyPreRenderPool;
    public C1533000pt1 mReUsePool;
    public IUniqueSchemaConverter mUniqueSchemaConvert;
    public final Lazy mainHandler$delegate;
    public final Lazy preRenderMaxCacheTime$delegate;
    public final Lazy preRenderMinFreeMemory$delegate;

    private final boolean getEnableBulletPrerenderCallMonitor() {
        return ((Boolean) this.enableBulletPrerenderCallMonitor$delegate.getValue()).booleanValue();
    }

    private final boolean getEnableBulletPrerenderGovern() {
        return ((Boolean) this.enableBulletPrerenderGovern$delegate.getValue()).booleanValue();
    }

    private final long getPreRenderMaxCacheTime() {
        return ((Number) this.preRenderMaxCacheTime$delegate.getValue()).longValue();
    }

    private final long getPreRenderMinFreeMemory() {
        return ((Number) this.preRenderMinFreeMemory$delegate.getValue()).longValue();
    }

    private final int prerenderRemainingSize() {
        return this.config.getPreRenderPoolSize() - this.mKeyPreRenderPool.LIZIZ();
    }

    public final Handler getMainHandler() {
        return (Handler) this.mainHandler$delegate.getValue();
    }

    private final Long getFreeMemory() {
        Long lValueOf = null;
        try {
            Application application = BulletEnv.Companion.getInstance().getApplication();
            if (application == null) {
                return null;
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            Object systemService = application.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            lValueOf = Long.valueOf(memoryInfo.availMem / 1048576);
            return lValueOf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.poo.PoolKit", "getFreeMemory", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            if (message != null) {
                HybridLogger.INSTANCE.e("getFreeMemory", message, null, null);
            }
            return lValueOf;
        }
    }

    private final Uri getUniqueSchema(Uri uri) {
        Uri uriConvert = this.mUniqueSchemaConvert.convert(uri);
        if (uriConvert != null) {
            return uriConvert;
        }
        return uri;
    }

    public final void clearCache(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        C1532930psu c1532930psu = this.mKeyPreRenderPool;
        c1532930psu.getClass();
        c1532930psu.LIZIZ.LIZJ(cacheKey);
    }

    private final CacheItem fetchReUsed(Uri uniqueSchema) {
        C1533000pt1 c1533000pt1 = this.mReUsePool;
        c1533000pt1.getClass();
        Intrinsics.checkNotNullParameter(uniqueSchema, "uniqueSchema");
        boolean z = true;
        CacheItem cacheItemLIZ = c1533000pt1.LIZ.LIZ(uniqueSchema, true);
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchReUsed uniqueSchema, status: ");
        if (cacheItemLIZ == null) {
            z = false;
        }
        sb.append(z);
        sb.append(", pool left: ");
        sb.append(this.mReUsePool.LIZ.LIZ.size());
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
        return cacheItemLIZ;
    }

    public final void clearAll(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        int iLIZIZ = this.mKeyPreRenderPool.LIZIZ();
        int size = this.mReUsePool.LIZ.LIZ.size();
        if (size > 0 || iLIZIZ > 0) {
            IEventObserver iEventObserver = this.mEventObserver;
            JSONObject poolInfo = getPoolInfo(iLIZIZ, size);
            if (reason.length() > 0) {
                poolInfo.put(MiPushCommandMessage.KEY_REASON, reason);
            }
            iEventObserver.onClearAll(poolInfo);
        }
        this.mKeyPreRenderPool.LIZIZ.LIZIZ.evictAll();
        this.mReUsePool.LIZ.LIZ.evictAll();
    }

    private final CacheItem fetchPreRendered(String uniqueSchema) {
        C1532930psu c1532930psu = this.mKeyPreRenderPool;
        c1532930psu.getClass();
        Intrinsics.checkNotNullParameter(uniqueSchema, "uniqueSchema");
        boolean z = true;
        CacheItem cacheItemLIZIZ = c1532930psu.LIZIZ.LIZIZ(uniqueSchema, true);
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchPreRendered cache key: ");
        sb.append(uniqueSchema);
        sb.append(", status: ");
        if (cacheItemLIZIZ == null) {
            z = false;
        }
        sb.append(z);
        sb.append(", pool left: ");
        sb.append(this.mKeyPreRenderPool.LIZIZ());
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
        return cacheItemLIZIZ;
    }

    public final PoolResult reUse(CacheItem cacheItem) {
        PoolResult poolResult;
        Intrinsics.checkNotNullParameter(cacheItem, "cacheItem");
        C1533000pt1 c1533000pt1 = this.mReUsePool;
        c1533000pt1.getClass();
        C1532980psz c1532980psz = c1533000pt1.LIZ;
        Uri uniqueSchema = cacheItem.getUniqueSchema();
        c1532980psz.getClass();
        Intrinsics.checkNotNullParameter(uniqueSchema, "uniqueSchema");
        if (c1532980psz.LIZ.get(uniqueSchema) != null) {
            poolResult = PoolResult.FAIL_EXISTS;
        } else {
            BulletContainerView bulletView = PoolUtilKt.toBulletView(cacheItem.getView());
            if (bulletView != null && !bulletView.isLoadSuccess()) {
                poolResult = PoolResult.FAIL_LOAD_ERROR;
            } else {
                C1532980psz c1532980psz2 = c1533000pt1.LIZ;
                Uri uniqueSchema2 = cacheItem.getUniqueSchema();
                c1532980psz2.getClass();
                Intrinsics.checkNotNullParameter(uniqueSchema2, "uniqueSchema");
                c1532980psz2.LIZ.put(uniqueSchema2, cacheItem);
                poolResult = PoolResult.SUCCESS;
            }
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reUse result: ");
        sb.append(poolResult);
        sb.append(" on originSchema: ");
        sb.append(cacheItem.getOriginSchema());
        sb.append(", uniqueSchema: ");
        sb.append(cacheItem.getUniqueSchema());
        sb.append(')');
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
        if (poolResult == PoolResult.SUCCESS) {
            this.mEventObserver.onItemPut(PoolUtilKt.transform(cacheItem));
        }
        return poolResult;
    }

    public final PoolResult reUse(Uri originSchema, BulletContainerView containerView) {
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        return reUse(new CacheItem(originSchema, getUniqueSchema(originSchema), containerView, CacheType.REUSE));
    }

    private final JSONObject getPoolInfo(int i, int i2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("prerender_pool_size", String.valueOf(i));
        jSONObject.put("prerender_pool_max_size", String.valueOf(this.config.getPreRenderPoolSize()));
        jSONObject.put("reuse_pool_size", String.valueOf(i2));
        jSONObject.put("reuse_pool_max_size", String.valueOf(this.config.getReUsePoolSize()));
        return jSONObject;
    }

    public PoolKit(IPreRenderConfig config, String bid) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.config = config;
        this.bid = bid;
        this.mEventObserver = config.getEventObserver();
        this.mKeyPreRenderPool = new C1532930psu(config.getPreRenderPoolSize(), this.mEventObserver);
        this.mReUsePool = new C1533000pt1(config.getReUsePoolSize());
        this.mUniqueSchemaConvert = config.getUniqueSchemaConverter();
        this.mainHandler$delegate = LazyKt__LazyJVMKt.lazy((PoolKit$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.ies.bullet.pool.PoolKit$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PoolKit$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.enableBulletPrerenderGovern$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(19));
        this.preRenderMinFreeMemory$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(21));
        this.preRenderMaxCacheTime$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(20));
        this.enableBulletPrerenderCallMonitor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(155));
    }

    public final void resize(int i, CacheType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i2 = C897010Z0u.LIZ[type.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    C1532980psz c1532980psz = this.mReUsePool.LIZ;
                    c1532980psz.LIZ.evictAll();
                    c1532980psz.LIZ = new C1532920pst(i);
                    C1532960psx c1532960psx = this.mKeyPreRenderPool.LIZIZ;
                    c1532960psx.LIZIZ.evictAll();
                    c1532960psx.LIZIZ = new C1532970psy(i, c1532960psx);
                    return;
                }
                return;
            }
            C1532960psx c1532960psx2 = this.mKeyPreRenderPool.LIZIZ;
            c1532960psx2.LIZIZ.evictAll();
            c1532960psx2.LIZIZ = new C1532970psy(i, c1532960psx2);
            return;
        }
        C1532980psz c1532980psz2 = this.mReUsePool.LIZ;
        c1532980psz2.LIZ.evictAll();
        c1532980psz2.LIZ = new C1532920pst(i);
    }

    private final boolean prerenderAvailableCheck(Uri uri, Long l, String str) throws JSONException {
        if (!getEnableBulletPrerenderGovern()) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        if (l == null || l.longValue() >= getPreRenderMinFreeMemory()) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("freeMemory: ");
        sb2.append(l);
        sb2.append(", limit: ");
        sb2.append(getPreRenderMinFreeMemory());
        sb.append(StringBuilderCache.release(sb2));
        C530460KkT.LIZ(uri, "load_denied", this.config.getPreRenderPoolSize(), this.mKeyPreRenderPool.LIZIZ(), sb.toString(), str);
        return false;
    }

    public final void remove(Uri originSchema, String cacheKey, String reason) throws JSONException {
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1532930psu c1532930psu = this.mKeyPreRenderPool;
        c1532930psu.getClass();
        if (c1532930psu.LIZIZ.LIZJ(cacheKey)) {
            IEventObserver iEventObserver = this.mEventObserver;
            Event event = new Event(originSchema, originSchema, CacheType.NONE);
            event.setCacheKey(cacheKey);
            JSONObject poolInfo = getPoolInfo(this.mKeyPreRenderPool.LIZIZ(), this.mReUsePool.LIZ.LIZ.size());
            poolInfo.put(MiPushCommandMessage.KEY_REASON, reason);
            iEventObserver.onItemRemove(event, poolInfo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.bullet.service.base.CacheItem fetch(android.net.Uri r12, boolean r13, boolean r14) {
        /*
            r11 = this;
            r4 = 0
            r5 = r12
            if (r5 != 0) goto L5
            return r4
        L5:
            android.net.Uri r3 = r11.getUniqueSchema(r5)
            java.lang.String r0 = "url"
            java.lang.String r0 = com.bytedance.ies.bullet.service.router.RouterServiceKt.getQueryParameterSafely(r5, r0)
            java.lang.String r2 = "view_cache_key"
            if (r0 == 0) goto L22
            android.net.Uri r1 = android.net.Uri.parse(r0)
            java.lang.String r0 = "parse(it)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r9 = com.bytedance.ies.bullet.service.router.RouterServiceKt.getQueryParameterSafely(r1, r2)
            if (r9 != 0) goto L26
        L22:
            java.lang.String r9 = com.bytedance.ies.bullet.service.router.RouterServiceKt.getQueryParameterSafely(r5, r2)
        L26:
            if (r9 == 0) goto L64
            int r0 = r9.length()
            if (r0 <= 0) goto L64
            com.bytedance.ies.bullet.service.base.CacheItem r2 = r11.fetchPreRendered(r9)
            if (r2 == 0) goto L51
            com.bytedance.ies.bullet.service.base.IEventObserver r1 = r11.mEventObserver
            com.bytedance.ies.bullet.service.base.Event r0 = com.bytedance.ies.bullet.pool.util.PoolUtilKt.transform(r2)
            r1.onItemFetch(r0)
            java.lang.String r6 = "success"
            com.bytedance.ies.bullet.service.base.IPreRenderConfig r0 = r11.config
            int r7 = r0.getPreRenderPoolSize()
            X.0psu r0 = r11.mKeyPreRenderPool
            int r8 = r0.LIZIZ()
            java.lang.String r10 = r11.bid
            X.C530460KkT.LIZIZ(r5, r6, r7, r8, r9, r10)
            return r2
        L51:
            java.lang.String r6 = "fail"
            com.bytedance.ies.bullet.service.base.IPreRenderConfig r0 = r11.config
            int r7 = r0.getPreRenderPoolSize()
            X.0psu r0 = r11.mKeyPreRenderPool
            int r8 = r0.LIZIZ()
            java.lang.String r10 = r11.bid
            X.C530460KkT.LIZIZ(r5, r6, r7, r8, r9, r10)
        L64:
            com.bytedance.ies.bullet.service.base.CacheItem r2 = r11.fetchReUsed(r3)
            if (r2 == 0) goto L74
            com.bytedance.ies.bullet.service.base.IEventObserver r1 = r11.mEventObserver
            com.bytedance.ies.bullet.service.base.Event r0 = com.bytedance.ies.bullet.pool.util.PoolUtilKt.transform(r2)
            r1.onItemFetch(r0)
            return r2
        L74:
            com.bytedance.ies.bullet.service.base.IEventObserver r2 = r11.mEventObserver
            com.bytedance.ies.bullet.service.base.Event r1 = new com.bytedance.ies.bullet.service.base.Event
            com.bytedance.ies.bullet.service.base.CacheType r0 = com.bytedance.ies.bullet.service.base.CacheType.NONE
            r1.<init>(r5, r3, r0)
            r2.onItemFetch(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.pool.PoolKit.fetch(android.net.Uri, boolean, boolean):com.bytedance.ies.bullet.service.base.CacheItem");
    }

    public final void preRender(String str, Uri uri, long j, IPreRenderCallback callback, Function2<? super String, ? super Function2<? super CacheItemStatus, ? super CacheItem, Unit>, Unit> preRenderOp) {
        boolean zPrerenderAvailableCheck;
        Long freeMemory;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(preRenderOp, "preRenderOp");
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = j;
        if (getEnableBulletPrerenderGovern()) {
            longRef.element = RangesKt___RangesKt.coerceAtMost(j, getPreRenderMaxCacheTime());
        }
        if (uri != null && getEnableBulletPrerenderCallMonitor()) {
            freeMemory = getFreeMemory();
            zPrerenderAvailableCheck = prerenderAvailableCheck(uri, freeMemory, this.bid);
            int preRenderPoolSize = this.config.getPreRenderPoolSize();
            int iLIZIZ = this.mKeyPreRenderPool.LIZIZ();
            String bid = this.bid;
            Intrinsics.checkNotNullParameter(bid, "bid");
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_xpool_use_pre_render", null, null, null, null, Boolean.FALSE, null, null);
            reportInfo.setPageIdentifier(new C1224980hsD(uri));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", TrackLoadSettingsAtom.TYPE);
            jSONObject.put("prerender_allow", zPrerenderAvailableCheck);
            jSONObject.put("bid", bid);
            jSONObject.put("max_count", preRenderPoolSize);
            jSONObject.put("remaining_count", preRenderPoolSize - iLIZIZ);
            jSONObject.put("cache_time", j);
            if (freeMemory != null) {
                freeMemory.longValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(freeMemory);
                sb.append("MB");
                jSONObject.put("freeMemory", StringBuilderCache.release(sb));
            }
            reportInfo.setCategory(jSONObject);
            IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(bid, IMonitorReportService.class);
            if (iMonitorReportService != null) {
                iMonitorReportService.report(reportInfo);
            }
        } else {
            zPrerenderAvailableCheck = true;
            freeMemory = null;
        }
        if (str != null && uri != null) {
            if (zPrerenderAvailableCheck) {
                this.mKeyPreRenderPool.LIZ(str, new C1532950psw(callback, uri, this, longRef, str), preRenderOp);
                return;
            }
        } else if (zPrerenderAvailableCheck) {
            IPreRenderCallback.DefaultImpls.onFailed$default(callback, PoolResult.FAIL_INVALID, null, 2, null);
            return;
        }
        PoolResult poolResult = PoolResult.FAIL_INVALID;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("prerender denied duration: ");
        sb2.append(j);
        sb2.append(", freeMemory: ");
        sb2.append(freeMemory);
        callback.onFailed(poolResult, StringBuilderCache.release(sb2));
    }
}
