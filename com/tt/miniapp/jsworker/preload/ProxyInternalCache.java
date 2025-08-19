package com.tt.miniapp.jsworker.preload;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.InternalCache;

/* loaded from: classes41.dex */
public final class ProxyInternalCache implements InternalCache {
    public final InternalCache original;

    @Override // okhttp3.internal.cache.InternalCache
    public void trackConditionalCacheHit() {
        this.original.trackConditionalCacheHit();
    }

    @Override // okhttp3.internal.cache.InternalCache
    public void trackResponse(CacheStrategy cacheStrategy) {
        this.original.trackResponse(cacheStrategy);
    }

    public ProxyInternalCache(InternalCache original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.original = original;
    }

    @Override // okhttp3.internal.cache.InternalCache
    public void remove(Request request) {
        PreloadImageConfig preloadImageConfig;
        Intrinsics.checkNotNullParameter(request, "request");
        Object objTag = request.tag();
        if ((objTag instanceof PreloadImageConfig) && (preloadImageConfig = (PreloadImageConfig) objTag) != null) {
            InternalCache internalCache = this.original;
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.url(preloadImageConfig.cacheUrl);
            internalCache.remove(builderNewBuilder.build());
            return;
        }
        this.original.remove(request);
    }

    @Override // okhttp3.internal.cache.InternalCache
    public Response get(Request request) {
        PreloadImageConfig preloadImageConfig;
        Response.Builder builderNewBuilder;
        Intrinsics.checkNotNullParameter(request, "request");
        Object objTag = request.tag();
        if ((objTag instanceof PreloadImageConfig) && (preloadImageConfig = (PreloadImageConfig) objTag) != null) {
            InternalCache internalCache = this.original;
            Request.Builder builderNewBuilder2 = request.newBuilder();
            builderNewBuilder2.url(preloadImageConfig.cacheUrl);
            Response response = internalCache.get(builderNewBuilder2.build());
            if (response != null && (builderNewBuilder = response.newBuilder()) != null) {
                builderNewBuilder.request(request);
                Response responseBuild = builderNewBuilder.build();
                if (responseBuild != null) {
                    return responseBuild;
                }
            }
            return this.original.get(request);
        }
        return this.original.get(request);
    }

    @Override // okhttp3.internal.cache.InternalCache
    public CacheRequest put(Response response) {
        PreloadImageConfig preloadImageConfig;
        Intrinsics.checkNotNullParameter(response, "response");
        Request request = response.request();
        if (request == null) {
            return this.original.put(response);
        }
        Object objTag = request.tag();
        if ((objTag instanceof PreloadImageConfig) && (preloadImageConfig = (PreloadImageConfig) objTag) != null) {
            InternalCache internalCache = this.original;
            Response.Builder builderNewBuilder = response.newBuilder();
            Request.Builder builderNewBuilder2 = request.newBuilder();
            builderNewBuilder2.url(preloadImageConfig.cacheUrl);
            builderNewBuilder.request(builderNewBuilder2.build());
            return internalCache.put(builderNewBuilder.build());
        }
        return this.original.put(response);
    }

    @Override // okhttp3.internal.cache.InternalCache
    public void update(Response cached, Response network) {
        PreloadImageConfig preloadImageConfig;
        Intrinsics.checkNotNullParameter(cached, "cached");
        Intrinsics.checkNotNullParameter(network, "network");
        Request request = cached.request();
        Object objTag = null;
        if (request != null) {
            objTag = request.tag();
        }
        if ((objTag instanceof PreloadImageConfig) && (preloadImageConfig = (PreloadImageConfig) objTag) != null) {
            if (network.request() == null) {
                this.original.update(cached, network);
                return;
            }
            InternalCache internalCache = this.original;
            Response.Builder builderNewBuilder = cached.newBuilder();
            Request.Builder builderNewBuilder2 = cached.request().newBuilder();
            builderNewBuilder2.url(preloadImageConfig.cacheUrl);
            builderNewBuilder.request(builderNewBuilder2.build());
            Response responseBuild = builderNewBuilder.build();
            Response.Builder builderNewBuilder3 = network.newBuilder();
            Request.Builder builderNewBuilder4 = network.request().newBuilder();
            builderNewBuilder4.url(preloadImageConfig.cacheUrl);
            builderNewBuilder3.request(builderNewBuilder4.build());
            internalCache.update(responseBuild, builderNewBuilder3.build());
            return;
        }
        this.original.update(cached, network);
    }
}
