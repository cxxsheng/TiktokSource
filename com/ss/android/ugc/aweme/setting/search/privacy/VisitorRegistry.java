package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760202rF;
import X.C03BS;
import X.C805902yc;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VisitorRegistry extends AbstractC760202rF {
    public static volatile VisitorRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static VisitorRegistry LJI() {
        if (LJ == null) {
            synchronized (VisitorRegistry.class) {
                if (LJ == null) {
                    LJ = new VisitorRegistry();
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

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C805902yc.LIZ();
    }

    public VisitorRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f116c62);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "visitor";
        this.LIZLLL = title;
    }
}
