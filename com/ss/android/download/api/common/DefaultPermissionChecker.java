package com.ss.android.download.api.common;

import android.app.Activity;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.download.api.config.DownloadPermissionChecker;
import com.ss.android.download.api.config.IPermissionCallback;

/* loaded from: classes35.dex */
public class DefaultPermissionChecker implements DownloadPermissionChecker {
    public IPermissionCallback mPermissionCallback;

    @Override // com.ss.android.download.api.config.DownloadPermissionChecker
    public boolean hasPermission(Context context, String str) {
        if (context == null || ContextCompat.checkSelfPermission(context, str) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.download.api.config.DownloadPermissionChecker
    public void requestPermission(Activity activity, String[] strArr, IPermissionCallback iPermissionCallback) {
        this.mPermissionCallback = iPermissionCallback;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsActivity(activity, strArr, 1);
    }

    @Override // com.ss.android.download.api.config.DownloadPermissionChecker
    public void onRequestPermissionsResult(Activity activity, int i, String[] strArr, int[] iArr) {
        IPermissionCallback iPermissionCallback;
        if (iArr.length > 0 && (iPermissionCallback = this.mPermissionCallback) != null) {
            int i2 = iArr[0];
            if (i2 == -1) {
                iPermissionCallback.onDenied(strArr[0]);
            } else {
                if (i2 != 0) {
                    return;
                }
                iPermissionCallback.onGranted();
            }
        }
    }
}
