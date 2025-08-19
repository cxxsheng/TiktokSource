package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC761002rN;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushSubscribeRegistry extends AbstractC761002rN {
    public static volatile ItemPushSubscribeRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static ItemPushSubscribeRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushSubscribeRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushSubscribeRegistry();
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

    public ItemPushSubscribeRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d20);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_push_subscribe";
        this.LIZLLL = "other_subscribe_push";
        this.LJ = title;
    }
}
