package com.ss.android.downloadlib.addownload.pause;

import com.ss.android.downloadad.api.model.NativeDownloadModel;

/* loaded from: classes35.dex */
public interface IPauseCancelInterceptor {
    boolean interceptor(NativeDownloadModel nativeDownloadModel, int i, IPauseCallback iPauseCallback);
}
