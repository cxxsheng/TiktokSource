package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import X.AnonymousClass1164;
import X.C0W3B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NotFriendShowStoryRegisterRegistry extends AbstractC760702rK {
    public static volatile NotFriendShowStoryRegisterRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static NotFriendShowStoryRegisterRegistry LJI() {
        if (LJ == null) {
            synchronized (NotFriendShowStoryRegisterRegistry.class) {
                if (LJ == null) {
                    LJ = new NotFriendShowStoryRegisterRegistry();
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
        return C0W3B.LIZ();
    }

    public NotFriendShowStoryRegisterRegistry() {
        String title = AnonymousClass1164.LIZIZ.LJIJI().LJ();
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "not_friend_see_some_story";
        this.LIZLLL = title;
    }
}
