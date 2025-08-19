package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC759202r5;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemDiggListRegistry extends AbstractC759202r5 {
    public static volatile ItemDiggListRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemDiggListRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemDiggListRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemDiggListRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC759202r5, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public ItemDiggListRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e0c);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_digg_list";
        this.LIZLLL = title;
    }
}
