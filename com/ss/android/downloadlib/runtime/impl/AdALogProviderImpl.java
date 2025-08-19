package com.ss.android.downloadlib.runtime.impl;

import X.InterfaceC21360518bo;
import android.text.TextUtils;
import com.bytedance.android.ad.sdk.api.IALogDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.ss.android.download.api.config.DownloadLoggerListener;
import com.ss.android.download.api.runtime.IAdLogProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;

/* loaded from: classes40.dex */
public final class AdALogProviderImpl implements IAdLogProvider {
    public static final Companion Companion = new Companion();
    public final boolean enableALog;
    public final boolean enableRuntime;

    public static final class Companion {
    }

    public AdALogProviderImpl(boolean z, boolean z2) {
        this.enableRuntime = z;
        this.enableALog = z2;
    }

    @Override // com.ss.android.download.api.runtime.IAdLogProvider
    public void d(String str, String str2) {
        IALogDepend iALogDepend;
        if (this.enableRuntime && this.enableALog && !TextUtils.isEmpty(str2) && (iALogDepend = (IALogDepend) BDASdkServiceManager.Companion.getService(InterfaceC21360518bo.class, null)) != null) {
            iALogDepend.d(str, str2);
        }
    }

    @Override // com.ss.android.download.api.runtime.IAdLogProvider
    public void i(String str, String str2) {
        IALogDepend iALogDepend;
        if (this.enableRuntime && this.enableALog && !TextUtils.isEmpty(str2) && (iALogDepend = (IALogDepend) BDASdkServiceManager.Companion.getService(InterfaceC21360518bo.class, null)) != null) {
            iALogDepend.i(str, str2);
        }
    }

    @Override // com.ss.android.download.api.runtime.IAdLogProvider
    public void onSendLog(String str, int i) {
        if (GlobalInfo.getDownloadLoggerListener() != null) {
            if (i <= 3) {
                DownloadLoggerListener downloadLoggerListener = GlobalInfo.getDownloadLoggerListener();
                if (downloadLoggerListener != null) {
                    downloadLoggerListener.logD(str);
                    return;
                }
                return;
            }
            DownloadLoggerListener downloadLoggerListener2 = GlobalInfo.getDownloadLoggerListener();
            if (downloadLoggerListener2 == null) {
                return;
            }
            downloadLoggerListener2.logE(str);
        }
    }

    @Override // com.ss.android.download.api.runtime.IAdLogProvider
    public void v(String str, String str2) {
        IALogDepend iALogDepend;
        if (this.enableRuntime && this.enableALog && !TextUtils.isEmpty(str2) && (iALogDepend = (IALogDepend) BDASdkServiceManager.Companion.getService(InterfaceC21360518bo.class, null)) != null) {
            iALogDepend.v(str, str2);
        }
    }

    @Override // com.ss.android.download.api.runtime.IAdLogProvider
    public void e(String str, String str2, Throwable th) {
        IALogDepend iALogDepend;
        if (this.enableRuntime && this.enableALog && !TextUtils.isEmpty(str2) && th != null && (iALogDepend = (IALogDepend) BDASdkServiceManager.Companion.getService(InterfaceC21360518bo.class, null)) != null) {
            iALogDepend.e(str, str2, th);
        }
    }

    @Override // com.ss.android.download.api.runtime.IAdLogProvider
    public void w(String str, String str2, Throwable th) {
        IALogDepend iALogDepend;
        if (this.enableRuntime && this.enableALog && !TextUtils.isEmpty(str2) && th != null && (iALogDepend = (IALogDepend) BDASdkServiceManager.Companion.getService(InterfaceC21360518bo.class, null)) != null) {
            iALogDepend.w(str, str2, th);
        }
    }
}
