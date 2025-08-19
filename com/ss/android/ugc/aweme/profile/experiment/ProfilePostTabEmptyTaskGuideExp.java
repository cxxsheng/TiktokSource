package com.ss.android.ugc.aweme.profile.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("profile_postwork_task_card_config")
/* loaded from: classes22.dex */
public final class ProfilePostTabEmptyTaskGuideExp {

    @Group(isDefault = true, value = "对照组")
    public static final ProfilePostTabTaskCardConfig LIZ = new ProfilePostTabTaskCardConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(463));

    public static ProfilePostTabTaskCardConfig LIZ() {
        return (ProfilePostTabTaskCardConfig) LIZIZ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ() {
        /*
            com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabTaskCardConfig r0 = LIZ()
            r1 = 1
            if (r0 == 0) goto L15
            com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabTaskCardConfig r0 = LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getTaskCardStyle()
            if (r0 <= 0) goto L15
        L14:
            return r1
        L15:
            boolean r0 = com.ss.android.ugc.aweme.social.relation.userinfo.guide.data.ProfileUserInfoTaskHorizontalCardExp.LIZ()
            if (r0 != 0) goto L14
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabEmptyTaskGuideExp.LIZIZ():boolean");
    }
}
