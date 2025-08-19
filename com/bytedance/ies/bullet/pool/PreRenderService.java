package com.bytedance.ies.bullet.pool;

import X.C1529110pmk;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.CacheItemStatus;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.IPreRenderConfig;
import com.bytedance.ies.bullet.service.base.IPreRenderServiceWithBundle;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class PreRenderService implements IPreRenderServiceWithBundle {
    public final String LIZ;
    public final IPreRenderConfig LIZIZ;
    public final ConcurrentHashMap<String, PoolKit> LIZJ;

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderService
    public final IPreRenderConfig getConfig() {
        return this.LIZIZ;
    }

    public final PoolKit LIZIZ() {
        return this.LIZJ.get(this.LIZ);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderServiceWithBundle
    public final void clear() {
        PoolKit poolKit = this.LIZJ.get(this.LIZ);
        if (poolKit != null) {
            poolKit.clearAll("");
        }
    }

    public final void LIZ() {
        if (LIZIZ() == null) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create pool kit on bid: ");
            sb.append(this.LIZ);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
            this.LIZJ.put(this.LIZ, new PoolKit(getConfig(), this.LIZ));
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderService
    public final void clearCaches(HashSet<String> cacheKeys) {
        Intrinsics.checkNotNullParameter(cacheKeys, "cacheKeys");
        Iterator<String> it = cacheKeys.iterator();
        while (it.hasNext()) {
            String next = it.next();
            PoolKit poolKitLIZIZ = LIZIZ();
            if (poolKitLIZIZ != null) {
                poolKitLIZIZ.clearCache(next);
            }
        }
    }

    public PreRenderService(String bid, IPreRenderConfig config) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = bid;
        this.LIZIZ = config;
        this.LIZJ = new ConcurrentHashMap<>();
        LIZ();
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderService
    public final PoolResult reUse(Uri schema, View reUsedView) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(reUsedView, "reUsedView");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to reUse on schema: ");
        sb.append(schema);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
        PoolKit poolKitLIZIZ = LIZIZ();
        BulletContainerView bulletContainerView = null;
        if (reUsedView instanceof BulletContainerView) {
            bulletContainerView = (BulletContainerView) reUsedView;
        }
        if (poolKitLIZIZ != null && bulletContainerView != null) {
            return poolKitLIZIZ.reUse(schema, bulletContainerView);
        }
        return PoolResult.FAIL_INVALID;
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderService
    public final void preRender(Uri schema, Context context, IPreRenderCallback callback) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        preRender(schema, context, -1L, callback);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderService
    public final void preRender(Uri schema, Context context, long j, IPreRenderCallback callback) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to preRender on schema: ");
        sb.append(schema);
        sb.append(", duration: ");
        sb.append(j);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
        preRender(schema, context, j, callback, new C1529110pmk(context, schema, this.LIZ));
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderService
    public final CacheItem fetch(Uri schema, boolean z, boolean z2, View originView) {
        CacheItem cacheItemFetch;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(originView, "originView");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to fetch on schema: ");
        sb.append(schema);
        sb.append(", openPreRender: ");
        sb.append(z);
        sb.append(", openReUse: ");
        sb.append(z2);
        String queryParameterSafely = null;
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
        PoolKit poolKitLIZIZ = LIZIZ();
        if (poolKitLIZIZ != null) {
            cacheItemFetch = poolKitLIZIZ.fetch(schema, z, z2);
        } else {
            cacheItemFetch = null;
        }
        String queryParameterSafely2 = RouterServiceKt.getQueryParameterSafely(schema, "url");
        if (queryParameterSafely2 != null) {
            Uri uri = Uri.parse(queryParameterSafely2);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(it)");
            queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "view_cache_key");
        }
        if (cacheItemFetch != null) {
            View view = cacheItemFetch.getView();
            if (queryParameterSafely != null) {
                if (queryParameterSafely.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (PoolUtilKt.replaceView(view, originView, z, z2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetch pool cache item success: ");
                sb2.append(cacheItemFetch.getView());
                bulletLogger.printLog(StringBuilderCache.release(sb2), LogLevel.I, "XPreRender");
                return cacheItemFetch;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderServiceWithBundle
    public final void preRender(Uri schema, Bundle bundle, Context context, IPreRenderCallback callback) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to preRender on schema: ");
        sb.append(schema);
        sb.append(" with bundle, sessionId=");
        sb.append(bundle.getString("__x_session_id"));
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
        C1529110pmk c1529110pmk = new C1529110pmk(context, schema, this.LIZ);
        c1529110pmk.c = bundle;
        preRender(schema, context, -1L, callback, c1529110pmk);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderService
    public final void preRender(Uri schema, Context context, long j, IPreRenderCallback callback, Function2<? super String, ? super Function2<? super CacheItemStatus, ? super CacheItem, Unit>, Unit> function2) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to preRender on schema with operation: ");
        sb.append(schema);
        sb.append(", duration: ");
        sb.append(j);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
        LIZ();
        PoolKit poolKitLIZIZ = LIZIZ();
        String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(schema, "view_cache_key");
        if (poolKitLIZIZ != null && function2 != null && queryParameterSafely != null) {
            poolKitLIZIZ.preRender(queryParameterSafely, schema, j, callback, function2);
        }
    }
}
