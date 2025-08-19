package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777502u2;
import X.C012U;
import X.C01AS;
import X.C19512111Fk;

/* loaded from: classes12.dex */
public final class ItemOtherAccountRegistry extends AbstractC777502u2 {
    public static volatile ItemOtherAccountRegistry LJ;
    public final String LIZIZ = "item_other_account";
    public final String LIZJ = "im_other_user_push";
    public final String LIZLLL = "已登录的其他账号通知";

    public static ItemOtherAccountRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemOtherAccountRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemOtherAccountRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if ((C01AS.LIZ || C012U.LIZ) && !C19512111Fk.LIZIZ.multiAccountReverseCloseEntrance2()) {
            return true;
        }
        return false;
    }
}
