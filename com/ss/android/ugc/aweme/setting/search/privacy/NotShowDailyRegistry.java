package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import X.AnonymousClass1164;
import X.C19362310iI;
import X.C805902yc;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NotShowDailyRegistry extends AbstractC760702rK {
    public static volatile NotShowDailyRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static NotShowDailyRegistry LJI() {
        if (LJ == null) {
            synchronized (NotShowDailyRegistry.class) {
                if (LJ == null) {
                    LJ = new NotShowDailyRegistry();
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

    public NotShowDailyRegistry() {
        String title = AnonymousClass1164.LIZIZ.LJIJI().LJIILLIIL();
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "not_show_daily";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (C19362310iI.LIZIZ.LJIIIIZZ() && !C805902yc.LIZ()) {
            return true;
        }
        return false;
    }
}
