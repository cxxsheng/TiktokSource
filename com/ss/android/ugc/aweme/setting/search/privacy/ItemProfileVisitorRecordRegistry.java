package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC8245033w;
import X.C03BS;
import X.C19512111Fk;
import X.C805902yc;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemProfileVisitorRecordRegistry extends AbstractC8245033w {
    public static volatile ItemProfileVisitorRecordRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemProfileVisitorRecordRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemProfileVisitorRecordRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemProfileVisitorRecordRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public ItemProfileVisitorRecordRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e67);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_profile_visitor_record";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC8245033w, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!C805902yc.LIZ() && C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false)) {
            return true;
        }
        return false;
    }
}
