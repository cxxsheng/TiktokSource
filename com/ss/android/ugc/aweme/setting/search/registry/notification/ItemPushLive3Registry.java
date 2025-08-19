package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768002sV;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushLive3Registry extends AbstractC768002sV {
    public static volatile ItemPushLive3Registry LJFF;
    public final String LIZLLL;
    public final String LJ;

    public static ItemPushLive3Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushLive3Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushLive3Registry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }

    public ItemPushLive3Registry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d3e);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZLLL = "item_push_live_3";
        this.LJ = title;
    }
}
