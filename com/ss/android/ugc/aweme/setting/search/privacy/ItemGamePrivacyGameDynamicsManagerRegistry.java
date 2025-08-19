package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC770502su;
import X.C039C;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemGamePrivacyGameDynamicsManagerRegistry extends AbstractC770502su {
    public static volatile ItemGamePrivacyGameDynamicsManagerRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemGamePrivacyGameDynamicsManagerRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemGamePrivacyGameDynamicsManagerRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemGamePrivacyGameDynamicsManagerRegistry();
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

    @Override // X.AbstractC770502su, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C039C.LIZ();
    }

    public ItemGamePrivacyGameDynamicsManagerRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e1a);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_gamecp_privacy_game_dynamics";
        this.LIZLLL = title;
    }
}
