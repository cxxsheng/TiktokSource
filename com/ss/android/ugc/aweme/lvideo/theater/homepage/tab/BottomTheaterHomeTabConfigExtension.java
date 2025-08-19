package com.ss.android.ugc.aweme.lvideo.theater.homepage.tab;

import X.C841803An;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class BottomTheaterHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile BottomTheaterHomeTabConfigExtension LIZ;

    public static BottomTheaterHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (BottomTheaterHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new BottomTheaterHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C841803An> LIZ() {
        return C841803An.class;
    }
}
