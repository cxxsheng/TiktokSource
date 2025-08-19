package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777402u1;
import X.C03BS;
import X.C768902se;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;

/* loaded from: classes12.dex */
public final class ItemPushImAndCallRegistry extends AbstractC777402u1 {
    public static volatile ItemPushImAndCallRegistry LJ;
    public final String LIZIZ = "item_push_im_and_call_in_notification";
    public final String LIZJ = "im_and_call_push";
    public final String LIZLLL = "aweme://push_setting_manager";

    public static ItemPushImAndCallRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemPushImAndCallRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemPushImAndCallRegistry();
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

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return C03BS.LIZ(R.string.__res_0x7f117b77);
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!IMProxy.get().isImReduction() && !C768902se.LIZ()) {
            return true;
        }
        return false;
    }
}
