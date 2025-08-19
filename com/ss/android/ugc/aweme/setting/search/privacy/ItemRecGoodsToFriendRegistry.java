package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC759302r6;
import X.C03BS;
import X.C805902yc;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemRecGoodsToFriendRegistry extends AbstractC759302r6 {
    public static volatile ItemRecGoodsToFriendRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static ItemRecGoodsToFriendRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemRecGoodsToFriendRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemRecGoodsToFriendRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC759302r6, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LJ() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public ItemRecGoodsToFriendRegistry() {
        String str;
        String title = C03BS.LIZ(R.string.__res_0x7f117e32);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_rec_goods_to_friend";
        this.LIZLLL = title;
        if (C805902yc.LIZ()) {
            str = "e_commerce";
        } else {
            str = "live";
        }
        this.LJ = str;
    }
}
