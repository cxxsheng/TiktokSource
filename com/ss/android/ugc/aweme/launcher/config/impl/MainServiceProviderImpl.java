package com.ss.android.ugc.aweme.launcher.config.impl;

import X.InterfaceC1544830qC6;
import com.ss.android.sdk.webview.di.IMainServiceProvider;
import com.ss.android.ugc.aweme.services.MainServiceForJsb;

/* loaded from: classes13.dex */
public final class MainServiceProviderImpl implements IMainServiceProvider {
    public static volatile MainServiceProviderImpl LIZ;

    public static MainServiceProviderImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MainServiceProviderImpl.class) {
                if (LIZ == null) {
                    LIZ = new MainServiceProviderImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.sdk.webview.di.IMainServiceProvider
    public final InterfaceC1544830qC6 LIZ() {
        return new MainServiceForJsb();
    }
}
