package com.ss.android.socialbase.downloader.depend;

import java.util.List;

/* loaded from: classes35.dex */
public abstract class AbsDownloadForbiddenCallback implements IDownloadForbiddenCallback {
    public boolean hasCallback;

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadForbiddenCallback
    public boolean hasCallback() {
        return this.hasCallback;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadForbiddenCallback
    public void onCallback(List<String> list) {
        if (list != null && !list.isEmpty()) {
            this.hasCallback = true;
        }
    }
}
