package com.ss.android.ugc.aweme.notmaintenance.bottomtab;

import X.C1BST;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class BottomNearbyHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile BottomNearbyHomeTabConfigExtension LIZ;

    public static BottomNearbyHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (BottomNearbyHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new BottomNearbyHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C1BST> LIZ() {
        return C1BST.class;
    }
}
