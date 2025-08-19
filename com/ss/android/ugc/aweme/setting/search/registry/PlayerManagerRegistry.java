package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BO;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PlayerManagerRegistry extends C03BO {
    public static volatile PlayerManagerRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static PlayerManagerRegistry LJI() {
        if (LJFF == null) {
            synchronized (PlayerManagerRegistry.class) {
                if (LJFF == null) {
                    LJFF = new PlayerManagerRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public PlayerManagerRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117dc5);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "player_manager";
        this.LIZLLL = title;
        this.LJ = "//setting/player_manager";
    }
}
