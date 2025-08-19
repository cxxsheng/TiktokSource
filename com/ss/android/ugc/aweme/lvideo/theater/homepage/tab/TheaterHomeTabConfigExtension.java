package com.ss.android.ugc.aweme.lvideo.theater.homepage.tab;

import X.C842003Ap;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class TheaterHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile TheaterHomeTabConfigExtension LIZ;

    public static TheaterHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (TheaterHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new TheaterHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C842003Ap> LIZ() {
        return C842003Ap.class;
    }
}
