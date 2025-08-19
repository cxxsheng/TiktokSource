package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingManager;
import com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingSwitchTitle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MateAddFriendRegistry extends AbstractC760702rK {
    public static volatile MateAddFriendRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static MateAddFriendRegistry LJI() {
        if (LJ == null) {
            synchronized (MateAddFriendRegistry.class) {
                if (LJ == null) {
                    LJ = new MateAddFriendRegistry();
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
        MateAddPermissionSettingManager mateAddPermissionSettingManager = MateAddPermissionSettingManager.LIZ;
        return MateAddPermissionSettingManager.LIZLLL();
    }

    public MateAddFriendRegistry() {
        String title = (String) MateAddPermissionSettingSwitchTitle.LIZ.getValue();
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "mate_add_permission";
        this.LIZLLL = title;
    }
}
