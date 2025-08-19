package com.bytedance.bdp.serviceapi.hostimpl.video;

import android.graphics.Bitmap;

/* loaded from: classes30.dex */
public interface BdpPicScanner {

    public interface BdpPicScannerListener {
        void onResult(String str);
    }

    void release();

    int startScan(Bitmap bitmap, BdpPicScannerListener bdpPicScannerListener);
}
