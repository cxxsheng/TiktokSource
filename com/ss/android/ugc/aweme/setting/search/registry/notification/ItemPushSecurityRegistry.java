package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC761002rN;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushSecurityRegistry extends AbstractC761002rN {
    public static volatile ItemPushSecurityRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static ItemPushSecurityRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushSecurityRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushSecurityRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }

    public ItemPushSecurityRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d24);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_push_security";
        this.LIZLLL = "user_security_push";
        this.LJ = title;
    }
}
