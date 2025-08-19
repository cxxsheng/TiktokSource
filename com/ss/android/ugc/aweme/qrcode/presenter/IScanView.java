package com.ss.android.ugc.aweme.qrcode.presenter;

import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;

/* loaded from: classes40.dex */
public interface IScanView {

    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
        public static void setFinishScanFrom(IScanView iScanView, ScanFrom scanFrom) {
        }
    }

    void LLLJL();

    void Ni(int i);

    void O4(ScanFrom scanFrom);

    void TK();

    void YU();

    void finish();

    void mq(boolean z);

    void showLoadingDialog();

    void startScan();

    void stopCamera();

    void vq();
}
