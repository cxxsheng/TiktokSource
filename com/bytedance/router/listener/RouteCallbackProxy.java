package com.bytedance.router.listener;

import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.OpenStatusCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes44.dex */
public class RouteCallbackProxy implements OpenResultCallback, OpenStatusCallback {
    public List<OpenResultCallback> mCallbackList = new ArrayList();
    public List<OpenStatusCallback> mStatusCallbackList = new ArrayList();
    public WeakReference<OpenStatusCallback> mTempStatusCallback = null;

    private OpenStatusCallback getTempStatusCallback() {
        WeakReference<OpenStatusCallback> weakReference = this.mTempStatusCallback;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.bytedance.router.OpenResultCallback
    public void onSuccess() {
        Iterator<OpenResultCallback> it = this.mCallbackList.iterator();
        while (it.hasNext()) {
            it.next().onSuccess();
        }
    }

    public void addCallback(OpenResultCallback openResultCallback) {
        if (openResultCallback == null) {
            return;
        }
        this.mCallbackList.add(openResultCallback);
    }

    public void addStatusCallback(OpenStatusCallback openStatusCallback) {
        if (openStatusCallback == null) {
            return;
        }
        this.mStatusCallbackList.add(openStatusCallback);
    }

    public void removeCallback(OpenResultCallback openResultCallback) {
        if (openResultCallback == null) {
            return;
        }
        this.mCallbackList.remove(openResultCallback);
    }

    public void removeStatusCallback(OpenStatusCallback openStatusCallback) {
        if (openStatusCallback == null) {
            return;
        }
        this.mStatusCallbackList.remove(openStatusCallback);
    }

    public void setTempStatusCallback(OpenStatusCallback openStatusCallback) {
        if (openStatusCallback != null) {
            this.mTempStatusCallback = new WeakReference<>(openStatusCallback);
        }
    }

    @Override // com.bytedance.router.OpenResultCallback
    public void onActionResult(Object obj) {
        Iterator<OpenResultCallback> it = this.mCallbackList.iterator();
        while (it.hasNext()) {
            it.next().onActionResult(obj);
        }
    }

    @Override // com.bytedance.router.OpenResultCallback
    public void onIntercept(String str) {
        Iterator<OpenResultCallback> it = this.mCallbackList.iterator();
        while (it.hasNext()) {
            it.next().onIntercept(str);
        }
    }

    @Override // com.bytedance.router.OpenResultCallback
    public void onMatched(String str) {
        Iterator<OpenResultCallback> it = this.mCallbackList.iterator();
        while (it.hasNext()) {
            it.next().onMatched(str);
        }
    }

    @Override // com.bytedance.router.OpenResultCallback
    public void onMissed(String str) {
        Iterator<OpenResultCallback> it = this.mCallbackList.iterator();
        while (it.hasNext()) {
            it.next().onMissed(str);
        }
    }

    @Override // com.bytedance.router.OpenStatusCallback
    public void onStart(String str) {
        Iterator<OpenStatusCallback> it = this.mStatusCallbackList.iterator();
        while (it.hasNext()) {
            it.next().onStart(str);
        }
        if (getTempStatusCallback() != null) {
            getTempStatusCallback().onStart(str);
        }
    }

    @Override // com.bytedance.router.OpenResultCallback
    public void onFail(String str, String str2) {
        Iterator<OpenResultCallback> it = this.mCallbackList.iterator();
        while (it.hasNext()) {
            it.next().onFail(str, str2);
        }
    }
}
