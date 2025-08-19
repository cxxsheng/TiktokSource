package com.ss.android.ugc.aweme.social.relation.userinfo.guide.data;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabEmptyTaskGuideExp;
import com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabTaskCardConfig;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

@ABKey("profile_user_task_horizontal_card_enable")
/* loaded from: classes22.dex */
public final class ProfileUserInfoTaskHorizontalCardExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(LivePhotoEditExperiments.DEFAULT));

    public static boolean LIZ() {
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() != 2) {
            if (((Number) lazy.getValue()).intValue() == 1 && ProfilePostTabEmptyTaskGuideExp.LIZ() != null) {
                ProfilePostTabTaskCardConfig profilePostTabTaskCardConfigLIZ = ProfilePostTabEmptyTaskGuideExp.LIZ();
                Intrinsics.checkNotNull(profilePostTabTaskCardConfigLIZ);
                if (profilePostTabTaskCardConfigLIZ.getTaskCardStyle() <= 0) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}
