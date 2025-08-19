package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760402rH;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemAutoReadPasteboardRegistry extends AbstractC760402rH {
    public static volatile ItemAutoReadPasteboardRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemAutoReadPasteboardRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemAutoReadPasteboardRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemAutoReadPasteboardRegistry();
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

    public ItemAutoReadPasteboardRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e09);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_auto_read_pasteboard";
        this.LIZLLL = title;
    }
}
