package com.bytedance.bdlocation.scan.gps;

/* loaded from: classes41.dex */
public interface GpsCollectCallback {
    void onFail(int i);

    void onSuccess(BDScanLocationInfo bDScanLocationInfo);
}
