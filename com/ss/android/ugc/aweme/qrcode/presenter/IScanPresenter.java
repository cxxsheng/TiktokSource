package com.ss.android.ugc.aweme.qrcode.presenter;

import android.content.Intent;

/* loaded from: classes48.dex */
public interface IScanPresenter {

    public static final class DefaultImpls {
        public static void dismissLoading(IScanPresenter iScanPresenter) {
        }

        public static void showLoading(IScanPresenter iScanPresenter) {
        }
    }

    void LIZ(ScanSuccessObj scanSuccessObj);

    long LIZIZ();

    void LIZJ(int i, int i2, String str, String str2, boolean z);

    void LJ(int i, boolean z);

    void dismissLoading();

    void onActivityResult(int i, int i2, Intent intent);

    void onCreate();

    void onDestroy();

    void onPause();

    void onResume();

    void showLoading();

    void start();
}
