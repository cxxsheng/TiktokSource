package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import X.C037B;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FansPageRegistry extends AbstractC760702rK {
    public static volatile FansPageRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static FansPageRegistry LJI() {
        if (LJ == null) {
            synchronized (FansPageRegistry.class) {
                if (LJ == null) {
                    LJ = new FansPageRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C037B.c;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public FansPageRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e10);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "fans_page";
        this.LIZLLL = title;
    }
}
