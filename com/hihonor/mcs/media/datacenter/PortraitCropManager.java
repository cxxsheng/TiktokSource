package com.hihonor.mcs.media.datacenter;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.mcs.media.datacenter.PortraitCropManager;
import com.hihonor.mcs.media.datacenter.thumbmanager.LocalPortraitCropCallback;
import com.hihonor.mcs.media.datacenter.thumbmanager.PortraitCropResult;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes43.dex */
public class PortraitCropManager {
    public static PortraitCropManager sInstance = new PortraitCropManager();
    public final Object mAccessLock = new Object();
    public Map<Integer, LocalPortraitCropCallback> mThumbRequests = new HashMap();
    public ThreadPoolExecutor mThreadPool = new TransmitThreadPoolExecutor(1, 4, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public static PortraitCropManager getInstance() {
        return sInstance;
    }

    public static /* synthetic */ void lambda$onRequestResult$1(LocalPortraitCropCallback localPortraitCropCallback, PortraitCropResult portraitCropResult) {
        localPortraitCropCallback.onPortraitCropFailed(portraitCropResult.getGroupTag(), portraitCropResult.getErrorCode());
    }

    public void saveThumbRequest(int i, LocalPortraitCropCallback localPortraitCropCallback) {
        synchronized (this.mAccessLock) {
            this.mThumbRequests.put(Integer.valueOf(i), localPortraitCropCallback);
        }
    }

    public static /* synthetic */ void lambda$onRequestResult$2(PortraitCropResult portraitCropResult, LocalPortraitCropCallback localPortraitCropCallback) {
        int byteCount;
        Bitmap bitmap = portraitCropResult.getBitmap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequestResult: start to call success: len ");
        if (bitmap == null) {
            byteCount = 0;
        } else {
            byteCount = bitmap.getByteCount();
        }
        sb.append(byteCount);
        StringBuilderCache.release(sb);
        localPortraitCropCallback.onPortraitCropSuccess(portraitCropResult.getGroupTag(), bitmap);
    }

    public void onRequestResult(int i, final PortraitCropResult portraitCropResult) {
        final LocalPortraitCropCallback localPortraitCropCallbackRemove;
        synchronized (this.mAccessLock) {
            localPortraitCropCallbackRemove = this.mThumbRequests.remove(Integer.valueOf(i));
        }
        if (localPortraitCropCallbackRemove == null || portraitCropResult == null) {
            return;
        }
        if (portraitCropResult.getErrorCode() != 0) {
            this.mThreadPool.submit(new Runnable() { // from class: X.1Bqu
                @Override // java.lang.Runnable
                public final void run() {
                    PortraitCropManager.lambda$onRequestResult$1(localPortraitCropCallbackRemove, portraitCropResult);
                }
            });
        } else {
            this.mThreadPool.submit(new Runnable() { // from class: X.1Bqv
                @Override // java.lang.Runnable
                public final void run() {
                    PortraitCropManager.lambda$onRequestResult$2(portraitCropResult, localPortraitCropCallbackRemove);
                }
            });
        }
    }

    public void dispatchRequestFailed(final String str, final LocalPortraitCropCallback localPortraitCropCallback, final int i) {
        this.mThreadPool.submit(new Runnable() { // from class: X.1Bqw
            @Override // java.lang.Runnable
            public final void run() {
                localPortraitCropCallback.onPortraitCropFailed(str, i);
            }
        });
    }
}
