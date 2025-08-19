package com.ss.android.ugc.aweme.pad_impl.feed;

import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class PadHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile PadHomeTabConfigExtension LIZ;

    public static PadHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (PadHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new PadHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<PadHomeTab> LIZ() {
        return PadHomeTab.class;
    }
}
