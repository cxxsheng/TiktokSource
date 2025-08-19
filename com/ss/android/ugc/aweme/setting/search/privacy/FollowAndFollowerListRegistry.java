package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import X.C01Z8;
import X.C037B;
import X.C03BS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FollowAndFollowerListRegistry extends AbstractC760702rK {
    public static volatile FollowAndFollowerListRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static FollowAndFollowerListRegistry LJI() {
        if (LJ == null) {
            synchronized (FollowAndFollowerListRegistry.class) {
                if (LJ == null) {
                    LJ = new FollowAndFollowerListRegistry();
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

    public FollowAndFollowerListRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e14);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "follow_and_follower_list";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        boolean zBooleanValue = false;
        if (C037B.c) {
            return false;
        }
        try {
            Boolean followingFollowerPermissionSwitch = C01Z8.LIZIZ.LIZ.getFollowingFollowerPermissionSwitch();
            Intrinsics.checkNotNullExpressionValue(followingFollowerPermissionSwitch, "getFollowingFollowerPermissionSwitch(...)");
            zBooleanValue = followingFollowerPermissionSwitch.booleanValue();
            return zBooleanValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.sea.pri.fol42", "cansea", "java/lang/Exception", ProfileManager.VERSION);
            return zBooleanValue;
        }
    }
}
