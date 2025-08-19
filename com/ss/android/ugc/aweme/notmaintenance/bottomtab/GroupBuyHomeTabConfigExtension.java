package com.ss.android.ugc.aweme.notmaintenance.bottomtab;

import X.C1003320c6h;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class GroupBuyHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile GroupBuyHomeTabConfigExtension LIZ;

    public static GroupBuyHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (GroupBuyHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new GroupBuyHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C1003320c6h> LIZ() {
        return C1003320c6h.class;
    }
}
