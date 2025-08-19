package com.ss.android.ugc.aweme.homepage.tab;

import X.C806920VeJ;
import com.ss.android.ugc.aweme.homepage.api.IHomeDataRequestInterceptor;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;

/* loaded from: classes12.dex */
public final class HomeDataRequestInterceptorImpl implements IHomeDataRequestInterceptor {
    public static volatile HomeDataRequestInterceptorImpl LIZ;

    public static HomeDataRequestInterceptorImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (HomeDataRequestInterceptorImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomeDataRequestInterceptorImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataRequestInterceptor
    public final boolean LIZ() {
        if (LargeFontModeService.LIZ().isElderModeEnable()) {
            C806920VeJ.LIZIZ.LJIIIIZZ("IHomeDataRequestInterceptor", "fetchData, current is elder mode, abort request.");
            return true;
        }
        return false;
    }
}
