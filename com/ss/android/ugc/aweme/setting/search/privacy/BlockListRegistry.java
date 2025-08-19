package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BlockListRegistry extends AbstractC760702rK {
    public static volatile BlockListRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static BlockListRegistry LJI() {
        if (LJ == null) {
            synchronized (BlockListRegistry.class) {
                if (LJ == null) {
                    LJ = new BlockListRegistry();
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

    public BlockListRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117dfe);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "block_list";
        this.LIZLLL = title;
    }
}
