package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import X.C03BS;
import X.C19362310iI;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecentlyRemovedFriendListRegistry extends AbstractC760702rK {
    public static volatile RecentlyRemovedFriendListRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static RecentlyRemovedFriendListRegistry LJI() {
        if (LJ == null) {
            synchronized (RecentlyRemovedFriendListRegistry.class) {
                if (LJ == null) {
                    LJ = new RecentlyRemovedFriendListRegistry();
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
        return !C19362310iI.LIZIZ.LJIIIIZZ();
    }

    public RecentlyRemovedFriendListRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e33);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "recently_removed_friend_list";
        this.LIZLLL = title;
    }
}
