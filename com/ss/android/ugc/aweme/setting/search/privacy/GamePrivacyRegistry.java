package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760202rF;
import X.C039C;
import X.C03BS;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GamePrivacyRegistry extends AbstractC760202rF {
    public static volatile GamePrivacyRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static GamePrivacyRegistry LJI() {
        if (LJFF == null) {
            synchronized (GamePrivacyRegistry.class) {
                if (LJFF == null) {
                    LJFF = new GamePrivacyRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "enable_friend_game_privacy_setting", 31744, false) || C039C.LIZ()) {
            return true;
        }
        return false;
    }

    public GamePrivacyRegistry() {
        int i;
        String str;
        if (C039C.LIZ()) {
            i = R.string.__res_0x7f117e15;
        } else {
            i = R.string.__res_0x7f117e1a;
        }
        String title = C03BS.LIZ(i);
        if (C039C.LIZ()) {
            str = "//setting/gamecp_privacy_manager";
        } else {
            str = "";
        }
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "game_privacy";
        this.LIZLLL = title;
        this.LJ = str;
    }
}
