package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import X.C19283810Pp;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class MicroAppListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile MicroAppListTabCollect LIZ;

    public static MicroAppListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (MicroAppListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new MicroAppListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(8, "小程序");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        C19283810Pp c19283810Pp = new C19283810Pp();
        c19283810Pp.c = true;
        return c19283810Pp;
    }
}
