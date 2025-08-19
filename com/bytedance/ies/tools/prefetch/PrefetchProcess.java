package com.bytedance.ies.tools.prefetch;

import X.C02N8;
import X.C617602Mh;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PrefetchProcess implements INetworkExecutor.Callback {
    public static final C02N8 Companion = new C02N8();
    public transient long businessGetDataStartTimeStamp;
    public final long expires;
    public transient HitState hitState;
    public final transient Set<ProcessListener> listenerSet;
    public transient IMonitor monitor;
    public final String pageUrl;
    public final PrefetchRequest request;
    public INetworkExecutor.HttpResponse response;
    public final long startTimeStamp;
    public transient Throwable throwable;

    public enum HitState {
        FALLBACK,
        PENDING,
        CACHED
    }

    public final long getExpires() {
        return this.expires;
    }

    public final HitState getHitState() {
        return this.hitState;
    }

    public final String getPageUrl() {
        return this.pageUrl;
    }

    public final PrefetchRequest getRequest() {
        return this.request;
    }

    public final INetworkExecutor.HttpResponse getResponse() {
        return this.response;
    }

    public final long getStartTimeStamp() {
        return this.startTimeStamp;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final JSONObject toJSONObject() throws JSONException {
        JSONObject jSONObject$prefetch_release;
        JSONObject jSONObjectPut = new JSONObject().put("page_url", this.pageUrl).put("request", this.request.toJSONObject()).put("timestamp", this.startTimeStamp).put("expires", this.expires);
        INetworkExecutor.HttpResponse httpResponse = this.response;
        if (httpResponse != null) {
            jSONObject$prefetch_release = httpResponse.toJSONObject$prefetch_release();
        } else {
            jSONObject$prefetch_release = null;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("response", jSONObject$prefetch_release);
        Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut2, "JSONObject()\n        .pu…response?.toJSONObject())");
        return jSONObjectPut2;
    }

    private final void monitorDataFetched() {
        String simpleName;
        boolean z;
        if (this.monitor == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.businessGetDataStartTimeStamp;
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            PrefetchRequest prefetchRequest = this.request;
            if (this.response != null) {
                z = true;
            } else {
                z = false;
            }
            iMonitor.onDataFetched(prefetchRequest, jCurrentTimeMillis, z, this.hitState);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{ request: ");
        sb.append(this.request.getUrl());
        sb.append("], ");
        sb.append("duration: ");
        sb.append(jCurrentTimeMillis);
        sb.append(", ");
        sb.append("hitState: ");
        sb.append(this.hitState);
        sb.append(", ");
        sb.append("content: ");
        sb.append(this.request.toJSONObject());
        sb.append(", ");
        sb.append("error: ");
        Throwable th = this.throwable;
        if (th != null) {
            simpleName = th.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        sb.append(" }");
        C617602Mh.LIZ(StringBuilderCache.release(sb));
    }

    public final void setBusinessGetDataStartTimeStamp(long j) {
        this.businessGetDataStartTimeStamp = j;
    }

    public final void setHitState(HitState hitState) {
        this.hitState = hitState;
    }

    public final void setMonitor(IMonitor iMonitor) {
        this.monitor = iMonitor;
    }

    public final void setResponse(INetworkExecutor.HttpResponse httpResponse) {
        this.response = httpResponse;
    }

    public final void setThrowable(Throwable th) {
        this.throwable = th;
    }

    public final void detachListener(ProcessListener processListener) {
        this.listenerSet.remove(processListener);
    }

    public final void attachListener(ProcessListener processListener) {
        this.listenerSet.add(processListener);
        INetworkExecutor.HttpResponse httpResponse = this.response;
        if (httpResponse != null) {
            monitorDataFetched();
            processListener.onSucceed(httpResponse);
        }
        Throwable th = this.throwable;
        if (th != null) {
            monitorDataFetched();
            processListener.onFailed(th);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor.Callback
    public void onRequestFailed(Throwable th) {
        this.throwable = th;
        monitorDataFetched();
        Set<ProcessListener> listenerSet = this.listenerSet;
        Intrinsics.checkExpressionValueIsNotNull(listenerSet, "listenerSet");
        Iterator<T> it = listenerSet.iterator();
        while (it.hasNext()) {
            ((ProcessListener) it.next()).onFailed(th);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor.Callback
    public void onRequestSucceed(INetworkExecutor.HttpResponse httpResponse) {
        this.response = httpResponse;
        monitorDataFetched();
        Set<ProcessListener> listenerSet = this.listenerSet;
        Intrinsics.checkExpressionValueIsNotNull(listenerSet, "listenerSet");
        Iterator<T> it = listenerSet.iterator();
        while (it.hasNext()) {
            ((ProcessListener) it.next()).onSucceed(httpResponse);
        }
    }

    public PrefetchProcess(String str, PrefetchRequest prefetchRequest, long j) {
        this(str, prefetchRequest, System.currentTimeMillis(), j);
    }

    public PrefetchProcess(String str, PrefetchRequest prefetchRequest, long j, long j2) {
        this.pageUrl = str;
        this.request = prefetchRequest;
        this.startTimeStamp = j;
        this.expires = j2;
        this.listenerSet = Collections.synchronizedSet(new HashSet());
        this.hitState = HitState.FALLBACK;
        this.businessGetDataStartTimeStamp = System.currentTimeMillis();
    }
}
