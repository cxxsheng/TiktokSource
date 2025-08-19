package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768002sV;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushLive2Registry extends AbstractC768002sV {
    public static volatile ItemPushLive2Registry LJFF;
    public final String LIZLLL;
    public final String LJ;

    public static ItemPushLive2Registry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushLive2Registry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushLive2Registry();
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

    public ItemPushLive2Registry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d3d);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZLLL = "item_push_live_2";
        this.LJ = title;
    }
}
