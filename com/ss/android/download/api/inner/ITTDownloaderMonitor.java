package com.ss.android.download.api.inner;

/* loaded from: classes35.dex */
public interface ITTDownloaderMonitor {
    void monitorDataError(String str);

    void monitorDataError(boolean z, String str);

    void monitorDataError(boolean z, boolean z2, String str);

    void monitorException(Throwable th, String str);

    void monitorException(boolean z, Throwable th, String str);

    void monitorException(boolean z, boolean z2, Throwable th, String str);

    void monitorPathError(String str);

    void monitorPathError(boolean z, String str);

    void monitorPathError(boolean z, boolean z2, String str);
}
