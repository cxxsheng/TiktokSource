package com.tt.miniapphost.ad.banner.pangle;

import android.app.Application;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes35.dex */
public interface BdpPangleAdService extends IBdpService {

    public interface PangleInitCallback {
        void onFailed(int i, String str);

        void onSuccess();
    }

    void initPangleAd(Application application, PangleInitCallback pangleInitCallback);
}
