package com.ss.android.socialbase.downloader.depend;

import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.monitor.InnerEventListener;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class InnerEventListenerAdaptor extends AbsInnerEventListener {
    public BaseDownloadListenerAdaptor<InnerEventListener, AbsInnerEventListener> mBaseAdapter;

    public static class SingletonInstance {
        public static final InnerEventListenerAdaptor INSTANCE = new InnerEventListenerAdaptor();
    }

    public static InnerEventListenerAdaptor getInstance() {
        return SingletonInstance.INSTANCE;
    }

    public InnerEventListenerAdaptor() {
        this.mBaseAdapter = new BaseDownloadListenerAdaptor<>();
    }

    public InnerEventListener addEventListener(InnerEventListener innerEventListener) {
        if (!(innerEventListener instanceof AbsInnerEventListener) || !this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<InnerEventListener, AbsInnerEventListener>) innerEventListener)) {
            this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<InnerEventListener, AbsInnerEventListener>) innerEventListener);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.downloader.monitor.InnerEventListener
    public void onEvent(int i, String str, JSONObject jSONObject) {
        InnerEventListener innerEventListener = (InnerEventListener) this.mBaseAdapter.getBizListener(Downloader.getInstance(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext()).getDownloadInfo(i));
        if (innerEventListener != null) {
            innerEventListener.onEvent(i, str, jSONObject);
            return;
        }
        InnerEventListener defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            defaultListener.onEvent(i, str, jSONObject);
        }
    }

    @Override // com.ss.android.socialbase.downloader.monitor.InnerEventListener
    public void onUnityEvent(int i, String str, JSONObject jSONObject) {
        InnerEventListener innerEventListener = (InnerEventListener) this.mBaseAdapter.getBizListener(Downloader.getInstance(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext()).getDownloadInfo(i));
        if (innerEventListener != null) {
            innerEventListener.onUnityEvent(i, str, jSONObject);
            return;
        }
        InnerEventListener defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            defaultListener.onUnityEvent(i, str, jSONObject);
        }
    }
}
