package com.ss.android.ugc.aweme.shortvideo.scan.utils;

import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;

/* loaded from: classes36.dex */
public final class ScanPitayaUitls$preDownloadBusiness$1 implements PTYPackageCallback {
    public final /* synthetic */ String $businessName;
    public final /* synthetic */ IPitayaCore $core;

    public ScanPitayaUitls$preDownloadBusiness$1(IPitayaCore iPitayaCore, String str) {
        this.$core = iPitayaCore;
        this.$businessName = str;
    }

    @Override // com.bytedance.pitaya.api.PTYPackageCallback
    public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
        if (!z) {
            this.$core.downloadPackage(this.$businessName, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.utils.ScanPitayaUitls$preDownloadBusiness$1$onResult$1
                @Override // com.bytedance.pitaya.api.PTYPackageCallback
                public void onResult(boolean z2, PTYError pTYError2, PTYPackageInfo pTYPackageInfo2) {
                }
            });
        }
    }
}
