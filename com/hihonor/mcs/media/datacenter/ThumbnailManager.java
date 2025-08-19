package com.hihonor.mcs.media.datacenter;

import com.hihonor.mcs.media.datacenter.ThumbnailManager;
import com.hihonor.mcs.media.datacenter.thumbmanager.ThumbRequest;
import com.hihonor.mcs.media.datacenter.thumbmanager.ThumbResultCallback;
import com.hihonor.mcs.media.datacenter.thumbmanager.ThumbResultData;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes43.dex */
public class ThumbnailManager {
    public static ThumbnailManager sInstance = new ThumbnailManager();
    public final Object mAccessLock = new Object();
    public Map<Integer, ThumbResultCallback> mThumbRequests = new HashMap();
    public ThreadPoolExecutor mThreadPool = new TransmitThreadPoolExecutor(1, 4, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public static ThumbnailManager getInstance() {
        return sInstance;
    }

    public static /* synthetic */ void lambda$onRequestResult$1(ThumbResultCallback thumbResultCallback, ThumbResultData thumbResultData) {
        thumbResultCallback.onThumbRequestFailed(thumbResultData.getDeviceId(), thumbResultData.getThumbRawKey(), thumbResultData.getThumbType(), thumbResultData.getErrorCode());
    }

    public static /* synthetic */ void lambda$onRequestResult$2(ThumbResultCallback thumbResultCallback, ThumbResultData thumbResultData) {
        thumbResultCallback.onThumbRequestSuccess(thumbResultData.getDeviceId(), thumbResultData.getThumbRawKey(), thumbResultData.getThumbType(), thumbResultData.getBitmap());
    }

    public void saveThumbRequest(int i, ThumbResultCallback thumbResultCallback) {
        synchronized (this.mAccessLock) {
            this.mThumbRequests.put(Integer.valueOf(i), thumbResultCallback);
        }
    }

    public void onRequestResult(int i, final ThumbResultData thumbResultData) {
        final ThumbResultCallback thumbResultCallbackRemove;
        synchronized (this.mAccessLock) {
            thumbResultCallbackRemove = this.mThumbRequests.remove(Integer.valueOf(i));
        }
        if (thumbResultCallbackRemove == null || thumbResultData == null) {
            return;
        }
        if (thumbResultData.getErrorCode() != 0) {
            this.mThreadPool.submit(new Runnable() { // from class: X.1Bqs
                @Override // java.lang.Runnable
                public final void run() {
                    ThumbnailManager.lambda$onRequestResult$1(thumbResultCallbackRemove, thumbResultData);
                }
            });
        } else {
            this.mThreadPool.submit(new Runnable() { // from class: X.1Bqt
                @Override // java.lang.Runnable
                public final void run() {
                    ThumbnailManager.lambda$onRequestResult$2(thumbResultCallbackRemove, thumbResultData);
                }
            });
        }
    }

    public static /* synthetic */ void lambda$dispatchRequestFailed$0(ThumbResultCallback thumbResultCallback, ThumbRequest thumbRequest, int i) {
        thumbResultCallback.onThumbRequestFailed(thumbRequest.getDestDeviceId(), thumbRequest.getThumbRawKey(), thumbRequest.getThumbType(), i);
    }

    public void dispatchRequestFailed(final ThumbRequest thumbRequest, final ThumbResultCallback thumbResultCallback, final int i) {
        this.mThreadPool.submit(new Runnable() { // from class: X.1Bqr
            @Override // java.lang.Runnable
            public final void run() {
                ThumbnailManager.lambda$dispatchRequestFailed$0(thumbResultCallback, thumbRequest, i);
            }
        });
    }
}
