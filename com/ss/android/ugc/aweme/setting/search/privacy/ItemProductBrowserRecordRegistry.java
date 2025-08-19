package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC8245033w;
import X.C03BS;
import X.C114G;
import X.C805902yc;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemProductBrowserRecordRegistry extends AbstractC8245033w {
    public static volatile ItemProductBrowserRecordRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemProductBrowserRecordRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemProductBrowserRecordRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemProductBrowserRecordRegistry();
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

    public ItemProductBrowserRecordRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e66);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_product_browser_record";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC8245033w, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!C805902yc.LIZ() && C114G.LIZIZ.LJII()) {
            return true;
        }
        return false;
    }
}
