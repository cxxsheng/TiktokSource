package com.bytedance.ies.ugc.aweme.commercialize.splash.util;

import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.aweme.ability.IOnFirstFrameRenderListener;

/* loaded from: classes12.dex */
public class IOnFirstFrameRenderListenerImpl implements IOnFirstFrameRenderListener {
    public static volatile IOnFirstFrameRenderListenerImpl LIZ;

    public static IOnFirstFrameRenderListenerImpl LIZ() {
        if (LIZ == null) {
            synchronized (IOnFirstFrameRenderListenerImpl.class) {
                if (LIZ == null) {
                    LIZ = new IOnFirstFrameRenderListenerImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ability.IOnFirstFrameRenderListener
    public final void LJI() {
        SplashAdServices.getSplashAdService().LJI();
    }
}
