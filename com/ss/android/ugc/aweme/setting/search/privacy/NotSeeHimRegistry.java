package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import X.AnonymousClass1164;
import X.C805902yc;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NotSeeHimRegistry extends AbstractC760702rK {
    public static volatile NotSeeHimRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static NotSeeHimRegistry LJI() {
        if (LJ == null) {
            synchronized (NotSeeHimRegistry.class) {
                if (LJ == null) {
                    LJ = new NotSeeHimRegistry();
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

    public NotSeeHimRegistry() {
        String title;
        if (C805902yc.LIZ()) {
            title = "不看他(她)";
        } else {
            title = AnonymousClass1164.LIZIZ.LJIJI().LJIIL();
        }
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "not_see_him";
        this.LIZLLL = title;
    }
}
