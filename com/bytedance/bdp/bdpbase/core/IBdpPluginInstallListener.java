package com.bytedance.bdp.bdpbase.core;

/* loaded from: classes4.dex */
public interface IBdpPluginInstallListener {

    /* renamed from: com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onFailedWithMessage(IBdpPluginInstallListener iBdpPluginInstallListener, String str, boolean z, int i, Throwable th) {
        }
    }

    void onDownloadProgressUpdate(long j, long j2);

    void onFailed(String str, boolean z, int i);

    void onFailedWithMessage(String str, boolean z, int i, Throwable th);

    void onSuccess(String str, boolean z);
}
