package com.facebook.imagepipeline.backends.okhttp3;

import X.AbstractC1888610z8a;
import X.C1791730wcK;
import X.C1891290zCu;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.backends.okhttp3.OkHttpNetworkFetcher;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.FetchState;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import com.facebook.imagepipeline.producers.ProducerContext;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes32.dex */
public class OkHttpNetworkFetcher extends AbstractC1888610z8a<OkHttpNetworkFetchState> {
    public final CacheControl mCacheControl;
    public final Call.Factory mCallFactory;
    public Executor mCancellationExecutor;

    public OkHttpNetworkFetcher(OkHttpClient okHttpClient) {
        this(okHttpClient, okHttpClient.dispatcher().executorService());
    }

    public static class OkHttpNetworkFetchState extends FetchState {
        public long fetchCompleteTime;
        public long responseTime;
        public long submitTime;

        public OkHttpNetworkFetchState(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
            super(consumer, producerContext);
        }
    }

    public OkHttpNetworkFetcher(Call.Factory factory, Executor executor) {
        this(factory, executor, true);
    }

    @Override // com.facebook.imagepipeline.producers.NetworkFetcher
    public /* bridge */ /* synthetic */ FetchState createFetchState(Consumer consumer, ProducerContext producerContext) {
        return createFetchState((Consumer<EncodedImage>) consumer, producerContext);
    }

    @Override // com.facebook.imagepipeline.producers.NetworkFetcher
    public OkHttpNetworkFetchState createFetchState(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        return new OkHttpNetworkFetchState(consumer, producerContext);
    }

    @Override // X.AbstractC1888610z8a, com.facebook.imagepipeline.producers.NetworkFetcher
    public void onFetchCompletion(OkHttpNetworkFetchState okHttpNetworkFetchState, int i) {
        okHttpNetworkFetchState.fetchCompleteTime = SystemClock.elapsedRealtime();
    }

    @Override // X.AbstractC1888610z8a, com.facebook.imagepipeline.producers.NetworkFetcher
    public Map<String, String> getExtraMap(OkHttpNetworkFetchState okHttpNetworkFetchState, int i) {
        HashMap map = new HashMap(4);
        map.put("queue_time", Long.toString(okHttpNetworkFetchState.responseTime - okHttpNetworkFetchState.submitTime));
        map.put("fetch_time", Long.toString(okHttpNetworkFetchState.fetchCompleteTime - okHttpNetworkFetchState.responseTime));
        map.put("total_time", Long.toString(okHttpNetworkFetchState.fetchCompleteTime - okHttpNetworkFetchState.submitTime));
        map.put("image_size", Integer.toString(i));
        return map;
    }

    @Override // com.facebook.imagepipeline.producers.NetworkFetcher
    public void fetch(OkHttpNetworkFetchState okHttpNetworkFetchState, NetworkFetcher.Callback callback) {
        okHttpNetworkFetchState.submitTime = System.currentTimeMillis();
        Uri uri = okHttpNetworkFetchState.getUri();
        try {
            Request.Builder builder = new Request.Builder();
            builder.url(uri.toString());
            builder.get();
            CacheControl cacheControl = this.mCacheControl;
            if (cacheControl != null) {
                builder.cacheControl(cacheControl);
            }
            C1791730wcK bytesRange = okHttpNetworkFetchState.getContext().getImageRequest().getBytesRange();
            if (bytesRange != null) {
                builder.addHeader("Range", bytesRange.toHttpRangeHeaderValue());
            }
            fetchWithRequest(okHttpNetworkFetchState, callback, builder.build());
        } catch (Exception e) {
            callback.onFailure(e);
        }
    }

    public void handleException(Call call, Exception exc, NetworkFetcher.Callback callback) {
        if (call.isCanceled()) {
            callback.onCancellation();
        } else {
            callback.onFailure(exc);
        }
    }

    public OkHttpNetworkFetcher(Call.Factory factory, Executor executor, boolean z) {
        CacheControl cacheControlBuild;
        this.mCallFactory = factory;
        this.mCancellationExecutor = executor;
        if (z) {
            CacheControl.Builder builder = new CacheControl.Builder();
            builder.noStore();
            cacheControlBuild = builder.build();
        } else {
            cacheControlBuild = null;
        }
        this.mCacheControl = cacheControlBuild;
    }

    public void fetchWithRequest(final OkHttpNetworkFetchState okHttpNetworkFetchState, final NetworkFetcher.Callback callback, Request request) {
        Call callNewCall = this.mCallFactory.newCall(request);
        okHttpNetworkFetchState.getContext().addCallbacks(new C1891290zCu(this, callNewCall));
        callNewCall.enqueue(new Callback() { // from class: X.0zCt
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                this.LIZJ.handleException(call, iOException, callback);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                okHttpNetworkFetchState.responseTime = System.currentTimeMillis();
                ResponseBody responseBodyBody = response.body();
                try {
                    try {
                    } catch (Exception e) {
                        this.LIZJ.handleException(call, e, callback);
                    }
                    if (!response.isSuccessful()) {
                        OkHttpNetworkFetcher okHttpNetworkFetcher = this.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unexpected HTTP code ");
                        sb.append(response);
                        okHttpNetworkFetcher.handleException(call, new IOException(StringBuilderCache.release(sb)), callback);
                        return;
                    }
                    C1791730wcK c1791730wcKFromContentRangeHeader = C1791730wcK.fromContentRangeHeader(response.header("Content-Range"));
                    if (c1791730wcKFromContentRangeHeader != null && (c1791730wcKFromContentRangeHeader.from != 0 || c1791730wcKFromContentRangeHeader.to != Integer.MAX_VALUE)) {
                        okHttpNetworkFetchState.setResponseBytesRange(c1791730wcKFromContentRangeHeader);
                        okHttpNetworkFetchState.setOnNewResultStatusFlags(8);
                    }
                    long jContentLength = responseBodyBody.contentLength();
                    if (jContentLength < 0) {
                        jContentLength = 0;
                    }
                    callback.onResponse(responseBodyBody.byteStream(), (int) jContentLength);
                } finally {
                    responseBodyBody.close();
                }
            }
        });
    }
}
