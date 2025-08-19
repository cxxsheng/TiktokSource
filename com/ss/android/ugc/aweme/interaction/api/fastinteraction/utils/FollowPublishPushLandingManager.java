package com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class FollowPublishPushLandingManager {
    public static String LIZ = "";
    public static LandingState LIZIZ = LandingState.DEFAULT;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(629));

    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r5, java.lang.String r6) {
        /*
            r4 = 0
            java.lang.String r2 = "FollowPublishPushLandingManager"
            if (r6 == 0) goto L13
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L13
            java.lang.String r0 = "eventType isn't homepage_familiar"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r4
        L13:
            com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.LandingState r1 = com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.LandingState.FAST_REPLY
            com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.LandingState r0 = com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.FollowPublishPushLandingManager.LIZIZ
            r3 = 0
            if (r0 == r1) goto L25
            java.lang.String r0 = "curLandingState return"
            com.ss.android.agilelogger.ALog.i(r2, r0)
        L1f:
            java.lang.String r0 = "isFastReply isCommonBlockShoot return"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r4
        L25:
            java.lang.String r0 = com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.FollowPublishPushLandingManager.LIZ
            if (r0 == 0) goto L73
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L73
            java.lang.String r1 = com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.FollowPublishPushLandingManager.LIZ
            if (r5 == 0) goto L51
            java.lang.String r0 = r5.getAid()
        L37:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto L53
            java.lang.String r0 = "account isLogin return"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            goto L1f
        L51:
            r0 = r3
            goto L37
        L53:
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isTeenModeON()
            if (r0 == 0) goto L63
            java.lang.String r0 = "teen mode return"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            goto L1f
        L63:
            if (r5 == 0) goto L79
            int r1 = r5.getAwemeType()
            r0 = 122(0x7a, float:1.71E-43)
            if (r1 != r0) goto L79
            java.lang.String r0 = "isCloseFriendsMomentAweme return"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            goto L1f
        L73:
            java.lang.String r0 = "publishPushAwemeId isn't same return"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            goto L1f
        L79:
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService r0 = r0.getExperimentService()
            if (r5 == 0) goto L87
            java.lang.String r3 = r5.getSecAuthorUid()
        L87:
            boolean r0 = r0.LIZIZ(r3)
            if (r0 == 0) goto L93
            java.lang.String r0 = "im isLightReverse return"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r4
        L93:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.FollowPublishPushLandingManager.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):boolean");
    }
}
