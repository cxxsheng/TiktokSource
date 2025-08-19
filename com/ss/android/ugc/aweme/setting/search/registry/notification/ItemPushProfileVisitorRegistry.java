package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777402u1;
import X.AnonymousClass1164;
import X.C03BS;
import X.C112O;
import X.C19512111Fk;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ItemPushProfileVisitorRegistry extends AbstractC777402u1 {
    public static volatile ItemPushProfileVisitorRegistry LJ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemPushProfileVisitorRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemPushProfileVisitorRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemPushProfileVisitorRegistry();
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

    public ItemPushProfileVisitorRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f11727b);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "item_push_profile_visitor";
        this.LIZJ = "profile_visitor_push";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        if (c19512111Fk.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), true) && AnonymousClass1164.LIZIZ.LJJIFFI().LIZLLL() && !C112O.LIZJ.getDisableProfileVisitor() && c19512111Fk.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), true)) {
            return true;
        }
        return false;
    }
}
