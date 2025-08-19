package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import X.C2186171AaS;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class AwemeMixListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile AwemeMixListTabCollect LIZ;

    public static AwemeMixListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (AwemeMixListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new AwemeMixListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(1, "合集");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        C2186171AaS c2186171AaS = new C2186171AaS();
        c2186171AaS.c = true;
        return c2186171AaS;
    }
}
