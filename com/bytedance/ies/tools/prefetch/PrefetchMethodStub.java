package com.bytedance.ies.tools.prefetch;

import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.IPrefetchResultListener;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PrefetchMethodStub implements IPrefetchMethodStub {
    public PrefetchProcess LIZ;
    public final WeakReference<IPrefetchResultListener> LIZIZ;
    public final IPrefetchProcessor LIZJ;

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchMethodStub
    public final void onTerminate() {
        PrefetchProcess prefetchProcess = this.LIZ;
        if (prefetchProcess != null) {
            prefetchProcess.detachListener(this);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.ProcessListener
    public final void onFailed(Throwable th) {
        IPrefetchResultListener iPrefetchResultListener = this.LIZIZ.get();
        if (iPrefetchResultListener != null) {
            iPrefetchResultListener.onFailed(th);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchMethodStub
    public void invoke(JSONObject jSONObject) {
        PrefetchProcess prefetchProcess = this.LIZJ.get(new PrefetchRequest(jSONObject), this);
        this.LIZ = prefetchProcess;
        if (prefetchProcess != null) {
            prefetchProcess.attachListener(this);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchMethodStub
    public void invokeForceFallback(JSONObject jSONObject) {
        PrefetchProcess ignoreCache = this.LIZJ.getIgnoreCache(new PrefetchRequest(jSONObject), this);
        this.LIZ = ignoreCache;
        if (ignoreCache != null) {
            ignoreCache.attachListener(this);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.ProcessListener
    public final void onSucceed(INetworkExecutor.HttpResponse httpResponse) {
        PrefetchProcess.HitState hitState;
        PrefetchProcess prefetchProcess = this.LIZ;
        if (prefetchProcess == null || (hitState = prefetchProcess.getHitState()) == null) {
            hitState = PrefetchProcess.HitState.FALLBACK;
        }
        httpResponse.setCached(hitState.ordinal());
        IPrefetchResultListener iPrefetchResultListener = this.LIZIZ.get();
        if (iPrefetchResultListener != null) {
            if (iPrefetchResultListener instanceof IPrefetchResultListener.Stub) {
                ((IPrefetchResultListener.Stub) iPrefetchResultListener).LIZ(httpResponse);
            } else {
                iPrefetchResultListener.onSucceed(httpResponse.getFormattedJSONObject(false));
            }
        }
    }

    public PrefetchMethodStub(IPrefetchProcessor iPrefetchProcessor, IPrefetchResultListener iPrefetchResultListener) {
        this.LIZJ = iPrefetchProcessor;
        this.LIZIZ = new WeakReference<>(iPrefetchResultListener);
    }
}
