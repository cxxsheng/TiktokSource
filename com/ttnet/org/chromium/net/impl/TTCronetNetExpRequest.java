package com.ttnet.org.chromium.net.impl;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.net.TTNetDiagnosisRequest;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes49.dex */
public final class TTCronetNetExpRequest extends TTNetDiagnosisRequest {
    public static final String TAG = "TTCronetNetExpRequest";
    public final TTNetDiagnosisRequest.Callback mCallback;
    public Executor mExecutor;
    public int mMultiNetAction;
    public int mNetDetectActions;
    public long mNetDiagnosisRequestAdapter;
    public final Object mNetDiagnosisRequestAdapterLock = new Object();
    public CronetUrlRequestContext mRequestContext;
    public int mRequestType;
    public boolean mStarted;
    public List<String> mTargets;
    public int mTimeoutMs;

    public interface Natives {
        long createRequestAdapter(TTCronetNetExpRequest tTCronetNetExpRequest, long j, int i, String[] strArr, int i2, int i3, int i4);

        void destroy(long j, TTCronetNetExpRequest tTCronetNetExpRequest);

        void doExtraCommand(long j, TTCronetNetExpRequest tTCronetNetExpRequest, String str, String str2);

        void start(long j, TTCronetNetExpRequest tTCronetNetExpRequest);
    }

    public boolean isDoneLocked() {
        if (this.mStarted && this.mNetDiagnosisRequestAdapter == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ttnet.org.chromium.net.TTNetDiagnosisRequest
    public void cancel() {
        synchronized (this.mNetDiagnosisRequestAdapterLock) {
            if (!isDoneLocked() && this.mStarted) {
                destroyRequestAdapterLocked();
            }
        }
    }

    public void destroyRequestAdapterLocked() {
        if (this.mNetDiagnosisRequestAdapter == 0) {
            return;
        }
        TTCronetNetExpRequestJni.get().destroy(this.mNetDiagnosisRequestAdapter, this);
        this.mNetDiagnosisRequestAdapter = 0L;
    }

    @Override // com.ttnet.org.chromium.net.TTNetDiagnosisRequest
    public void start() {
        synchronized (this.mNetDiagnosisRequestAdapterLock) {
            if (this.mStarted) {
                return;
            }
            Natives natives = TTCronetNetExpRequestJni.get();
            long urlRequestContextAdapter = this.mRequestContext.getUrlRequestContextAdapter();
            int i = this.mRequestType;
            List<String> list = this.mTargets;
            long jCreateRequestAdapter = natives.createRequestAdapter(this, urlRequestContextAdapter, i, (String[]) list.toArray(new String[list.size()]), this.mNetDetectActions, this.mMultiNetAction, this.mTimeoutMs);
            this.mNetDiagnosisRequestAdapter = jCreateRequestAdapter;
            if (jCreateRequestAdapter != 0) {
                this.mStarted = true;
                TTCronetNetExpRequestJni.get().start(this.mNetDiagnosisRequestAdapter, this);
                return;
            }
            throw new NullPointerException("Create native net exp request adapter failed.");
        }
    }

    private void postTaskToExecutor(Runnable runnable) {
        try {
            Executor executor = this.mExecutor;
            if (executor != null) {
                executor.execute(runnable);
            } else {
                ThreadMethodProxy.start(new TransmitThread(runnable, "NetExpCallback"));
            }
        } catch (RejectedExecutionException e) {
            Log.e(TAG, "Exception posting task to executor", e);
        }
    }

    private void onNetExpRequestComplete(final String str, final boolean z) {
        postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.TTCronetNetExpRequest.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!z) {
                    synchronized (TTCronetNetExpRequest.this.mNetDiagnosisRequestAdapterLock) {
                        if (!TTCronetNetExpRequest.this.isDoneLocked()) {
                            TTCronetNetExpRequest.this.destroyRequestAdapterLocked();
                        }
                    }
                }
                try {
                    TTCronetNetExpRequest tTCronetNetExpRequest = TTCronetNetExpRequest.this;
                    tTCronetNetExpRequest.mCallback.onNetDiagnosisRequestComplete(tTCronetNetExpRequest, str);
                } catch (Exception e) {
                    Log.e(TTCronetNetExpRequest.TAG, "Exception in callback: ", e);
                }
            }
        });
    }

    @Override // com.ttnet.org.chromium.net.TTNetDiagnosisRequest
    public void doExtraCommand(String str, String str2) {
        synchronized (this.mNetDiagnosisRequestAdapterLock) {
            if (!isDoneLocked() && this.mStarted) {
                TTCronetNetExpRequestJni.get().doExtraCommand(this.mNetDiagnosisRequestAdapter, this, str, str2);
            }
        }
    }

    public TTCronetNetExpRequest(CronetUrlRequestContext cronetUrlRequestContext, TTNetDiagnosisRequest.Callback callback, Executor executor, int i, List<String> list, int i2, int i3, int i4) {
        this.mRequestContext = cronetUrlRequestContext;
        this.mCallback = callback;
        this.mExecutor = executor;
        this.mRequestType = i;
        this.mTargets = list;
        this.mNetDetectActions = i2;
        this.mMultiNetAction = i3;
        this.mTimeoutMs = i4;
    }
}
