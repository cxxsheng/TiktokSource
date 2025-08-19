package com.ss.android.socialbase.downloader.depend;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.depend.IBizCallback;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes35.dex */
public class BaseDownloadListenerAdaptor<D, A extends IBizCallback> {
    public Map<String, A> mBizListener = new ConcurrentHashMap();
    public D mDefaultListener;

    public D getDefaultListener() {
        return this.mDefaultListener;
    }

    public void addListener(D d) {
        this.mDefaultListener = d;
    }

    public boolean addListener(A a) {
        String monitorScene = a.getMonitorScene();
        if (!TextUtils.isEmpty(monitorScene)) {
            this.mBizListener.put(monitorScene, a);
            return true;
        }
        return false;
    }

    public A getBizListener(DownloadInfo downloadInfo) {
        if (downloadInfo != null && !this.mBizListener.isEmpty()) {
            return (A) getBizListener(downloadInfo.getMonitorScene());
        }
        return null;
    }

    public A getBizListener(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.mBizListener.get(str);
        }
        return null;
    }
}
