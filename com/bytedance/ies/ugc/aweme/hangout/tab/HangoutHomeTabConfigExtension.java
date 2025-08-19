package com.bytedance.ies.ugc.aweme.hangout.tab;

import X.C1BK1;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class HangoutHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile HangoutHomeTabConfigExtension LIZ;

    public static HangoutHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (HangoutHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new HangoutHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C1BK1> LIZ() {
        return C1BK1.class;
    }
}
