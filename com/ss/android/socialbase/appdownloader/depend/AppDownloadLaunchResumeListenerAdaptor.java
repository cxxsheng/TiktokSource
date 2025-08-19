package com.ss.android.socialbase.appdownloader.depend;

import com.ss.android.socialbase.downloader.depend.BaseDownloadListenerAdaptor;
import com.ss.android.socialbase.downloader.depend.IBizCallback;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public class AppDownloadLaunchResumeListenerAdaptor extends AbsAppDownloadLaunchResumeListener {
    public BaseDownloadListenerAdaptor<IAppDownloadLaunchResumeListener, AbsAppDownloadLaunchResumeListener> mBaseAdapter;

    public static class SingletonInstance {
        public static final AppDownloadLaunchResumeListenerAdaptor INSTANCE = new AppDownloadLaunchResumeListenerAdaptor();
    }

    public static AppDownloadLaunchResumeListenerAdaptor getInstance() {
        return SingletonInstance.INSTANCE;
    }

    public AppDownloadLaunchResumeListenerAdaptor() {
        this.mBaseAdapter = new BaseDownloadListenerAdaptor<>();
    }

    public IAppDownloadLaunchResumeListener addListener(IAppDownloadLaunchResumeListener iAppDownloadLaunchResumeListener) {
        if (!(iAppDownloadLaunchResumeListener instanceof AbsAppDownloadLaunchResumeListener) || !this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IAppDownloadLaunchResumeListener, AbsAppDownloadLaunchResumeListener>) iAppDownloadLaunchResumeListener)) {
            this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IAppDownloadLaunchResumeListener, AbsAppDownloadLaunchResumeListener>) iAppDownloadLaunchResumeListener);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadLaunchResumeListener
    public void onLaunchResume(List<DownloadInfo> list) {
        ArrayList arrayList;
        if (list != null && !list.isEmpty()) {
            HashMap map = new HashMap();
            IAppDownloadLaunchResumeListener defaultListener = this.mBaseAdapter.getDefaultListener();
            if (defaultListener != null) {
                arrayList = new ArrayList();
            } else {
                arrayList = null;
            }
            for (DownloadInfo downloadInfo : list) {
                IBizCallback bizListener = this.mBaseAdapter.getBizListener(downloadInfo);
                if (bizListener != null) {
                    List arrayList2 = (List) map.get(bizListener);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(downloadInfo);
                    map.put(bizListener, arrayList2);
                } else if (arrayList != null) {
                    arrayList.add(downloadInfo);
                }
            }
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    ((IAppDownloadLaunchResumeListener) entry.getKey()).onLaunchResume((List) entry.getValue());
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                defaultListener.onLaunchResume(arrayList);
            }
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadLaunchResumeListener
    public void onResumeDownload(DownloadInfo downloadInfo, boolean z) {
        IAppDownloadLaunchResumeListener iAppDownloadLaunchResumeListener = (IAppDownloadLaunchResumeListener) this.mBaseAdapter.getBizListener(downloadInfo);
        if (iAppDownloadLaunchResumeListener != null) {
            iAppDownloadLaunchResumeListener.onResumeDownload(downloadInfo, z);
            return;
        }
        IAppDownloadLaunchResumeListener defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            defaultListener.onResumeDownload(downloadInfo, z);
        }
    }
}
