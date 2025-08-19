package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import X.C03BS;
import X.C221800mb;
import X.C3192015n;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.experiment.UserLabelSocialExposureRevertExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FollowDisableIronFansRegistry extends AbstractC760702rK {
    public static volatile FollowDisableIronFansRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static FollowDisableIronFansRegistry LJI() {
        if (LJ == null) {
            synchronized (FollowDisableIronFansRegistry.class) {
                if (LJ == null) {
                    LJ = new FollowDisableIronFansRegistry();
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

    public FollowDisableIronFansRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e39);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "follow_disable_iron_fans";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (((Boolean) UserLabelSocialExposureRevertExperiment.LIZ.getValue()).booleanValue() || !C221800mb.LIZ || C3192015n.LIZ) {
            return false;
        }
        return true;
    }
}
