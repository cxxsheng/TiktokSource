package com.tt.miniapphost.ad.splash;

import X.C18YM;
import X.InterfaceC496340JRt;
import android.content.Context;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.HashMap;

/* loaded from: classes4.dex */
public interface BdpSplashAdService extends IBdpService {

    public interface SplashAdInitCallback {
        void onFailed(int i, String str);

        void onSuccess(InterfaceC496340JRt interfaceC496340JRt);
    }

    void initSplashAd(BdpAppContext bdpAppContext, HashMap<String, Object> map, SplashAdInitCallback splashAdInitCallback);

    void splashAdJump(Context context, C18YM c18ym);
}
