package com.ss.android.ugc.aweme.homepage.profile;

import X.C1BMY;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class ProfileHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile ProfileHomeTabConfigExtension LIZ;

    public static ProfileHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (ProfileHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new ProfileHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C1BMY> LIZ() {
        return C1BMY.class;
    }
}
