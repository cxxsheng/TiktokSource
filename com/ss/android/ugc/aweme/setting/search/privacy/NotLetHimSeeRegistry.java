package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import X.AnonymousClass1164;
import X.C805902yc;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NotLetHimSeeRegistry extends AbstractC760702rK {
    public static volatile NotLetHimSeeRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static NotLetHimSeeRegistry LJI() {
        if (LJ == null) {
            synchronized (NotLetHimSeeRegistry.class) {
                if (LJ == null) {
                    LJ = new NotLetHimSeeRegistry();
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

    public NotLetHimSeeRegistry() {
        String title;
        if (C805902yc.LIZ()) {
            title = "不让他(她)看";
        } else {
            title = AnonymousClass1164.LIZIZ.LJIJI().LJIILJJIL();
        }
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "not_let_him_see";
        this.LIZLLL = title;
    }
}
