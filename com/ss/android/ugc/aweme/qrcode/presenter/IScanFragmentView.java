package com.ss.android.ugc.aweme.qrcode.presenter;

import android.content.Intent;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;

/* loaded from: classes20.dex */
public interface IScanFragmentView extends IScanView {
    void Kn(Intent intent);

    void Wz(Intent intent);

    void chooseImage(int i);

    ScanSurfaceView rJ();

    void refreshView();

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    /* synthetic */ void startScan();
}
