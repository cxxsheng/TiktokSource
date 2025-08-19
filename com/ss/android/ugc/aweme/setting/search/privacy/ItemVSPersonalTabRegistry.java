package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC759502r8;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemVSPersonalTabRegistry extends AbstractC759502r8 {
    public static volatile ItemVSPersonalTabRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemVSPersonalTabRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemVSPersonalTabRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemVSPersonalTabRegistry();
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

    public ItemVSPersonalTabRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e49);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_entertainment_personal_tab";
        this.LIZLLL = title;
    }
}
