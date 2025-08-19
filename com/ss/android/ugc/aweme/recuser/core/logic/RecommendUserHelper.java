package com.ss.android.ugc.aweme.recuser.core.logic;

import X.C0G0D;
import X.C1901420zTF;
import X.C19315810an;
import X.C19315910ao;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeGoldFamiliarFollowServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.metrics.RecommendUserEvent;
import com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.RecommendReasonData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecommendUserHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(RecommendUserEvent recommendUserEvent, User user) {
        boolean z;
        List listLIZIZ = C1901420zTF.LIZIZ(user);
        int size = ((ArrayList) listLIZIZ).size();
        recommendUserEvent.LIZLLL("new_story_show", String.valueOf(ObjectExtKt.toInt(C1901420zTF.LIZ(listLIZIZ))));
        if (size > 0) {
            z = true;
        } else {
            z = false;
        }
        recommendUserEvent.LIZLLL("item_show", String.valueOf(ObjectExtKt.toInt(z)));
    }

    public static void LJ(User user, RelationItemViewMobParams mobParams, int i) {
        AFLambdaS396S0000000_38 hookBlock = AFLambdaS396S0000000_38.get$arr$(450);
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(hookBlock, "hookBlock");
        LJIIJ(user, mobParams, "dislike", i, hookBlock);
    }

    public static void LJFF(User user, RelationItemViewMobParams mobParams, int i) {
        AFLambdaS396S0000000_38 hookBlock = AFLambdaS396S0000000_38.get$arr$(451);
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(hookBlock, "hookBlock");
        LJIIJ(user, mobParams, "chat", i, hookBlock);
    }

    public static void LJI(User user, RelationItemViewMobParams mobParams, int i) {
        AFLambdaS396S0000000_38 hookBlock = AFLambdaS396S0000000_38.get$arr$(452);
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(hookBlock, "hookBlock");
        LJIIJ(user, mobParams, "decrease_rec", i, hookBlock);
    }

    public static void LJIIIZ(User user, RelationItemViewMobParams mobParams, int i) {
        AFLambdaS396S0000000_38 hookBlock = AFLambdaS396S0000000_38.get$arr$(455);
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(hookBlock, "hookBlock");
        LJIIJ(user, mobParams, "enter_video", i, new ALambdaS511S0200000_38(user, (User) hookBlock, (Function1<? super RecommendUserEvent, Unit>) 137));
    }

    public static void LJIIJJI(User user, RelationItemViewMobParams mobParams, int i) {
        AFLambdaS396S0000000_38 hookBlock = AFLambdaS396S0000000_38.get$arr$(456);
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(hookBlock, "hookBlock");
        LJIIJ(user, mobParams, "follow_cancel", i, new ALambdaS511S0200000_38(user, (User) hookBlock, (Function1<? super RecommendUserEvent, Unit>) 138));
    }

    public static void LJIIZILJ(User user, RelationItemViewMobParams mobParams, int i) {
        AFLambdaS396S0000000_38 hookBlock = AFLambdaS396S0000000_38.get$arr$(460);
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(hookBlock, "hookBlock");
        LJIIJ(user, mobParams, "rec_detail_info", i, hookBlock);
    }

    public static void LJII(User user, RelationItemViewMobParams mobParams, int i) {
        AFLambdaS396S0000000_38 hookBlock = AFLambdaS396S0000000_38.get$arr$(453);
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(hookBlock, "hookBlock");
        if (mobParams.LJJI == 1) {
            LJIILLIIL(i, user, mobParams, "rec_user_delete");
        } else {
            LJIIJ(user, mobParams, "delete", i, hookBlock);
        }
    }

    public static void LJIIIIZZ(User user, RelationItemViewMobParams mobParams, int i) {
        AFLambdaS396S0000000_38 hookBlock = AFLambdaS396S0000000_38.get$arr$(454);
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(hookBlock, "hookBlock");
        if (mobParams.LJJI == 1) {
            LJIILLIIL(i, user, mobParams, "rec_user_click");
        } else {
            LJIIJ(user, mobParams, "enter_profile", i, new ALambdaS511S0200000_38(user, (User) hookBlock, (Function1<? super RecommendUserEvent, Unit>) 136));
        }
    }

    public static void LJIIL(User user, RelationItemViewMobParams mobParams, int i) {
        AFLambdaS396S0000000_38 hookBlock = AFLambdaS396S0000000_38.get$arr$(457);
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(hookBlock, "hookBlock");
        if (mobParams.LJJI == 1) {
            LJIILLIIL(i, user, mobParams, "rec_user_follow");
        } else {
            LJIIJ(user, mobParams, "follow", i, new ALambdaS511S0200000_38(user, (User) hookBlock, (Function1<? super RecommendUserEvent, Unit>) 139));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILL(com.ss.android.ugc.aweme.profile.model.User r5, com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams r6, int r7) {
        /*
            r0 = 459(0x1cb, float:6.43E-43)
            kotlin.jvm.internal.AFLambdaS396S0000000_38 r1 = kotlin.jvm.internal.AFLambdaS396S0000000_38.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS396S0000000_38 r1 = (kotlin.jvm.internal.AFLambdaS396S0000000_38) r1
            java.lang.String r0 = "mobParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "hookBlock"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.ss.android.ugc.aweme.profile.model.RelationClientStruct r0 = r5.getRelationClientStruct()
            int r0 = r0.getRecommendUserCellType()
            r2 = 1
            if (r0 != 0) goto L21
            LJIILIIL(r5, r6, r7, r1)
            return
        L21:
            com.ss.android.ugc.aweme.profile.model.RelationClientStruct r0 = r5.getRelationClientStruct()
            int r0 = r0.getRecommendUserCellType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r4 = ""
            if (r1 == 0) goto L73
            int r0 = r1.intValue()
            if (r0 != r2) goto L69
            java.lang.String r3 = "follow_approve"
        L39:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = r6.LIZ
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r1)
            java.lang.String r0 = r5.getUid()
            if (r0 == 0) goto L4b
            r4 = r0
        L4b:
            java.lang.String r0 = "to_user_id"
            r2.appendParam(r0, r4)
            java.lang.String r0 = "cell_type"
            r2.appendParam(r0, r3)
            java.lang.String r0 = "unfollow_card_notify_cell_show"
            java.util.Map r1 = r2.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper"
            java.lang.String r3 = "com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper"
            java.lang.String r4 = "logRecommendCardImpressionEventWithMultiCell"
            java.lang.String r5 = "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/recuser/config/RelationItemViewMobParams;ILkotlin/jvm/functions/Function1;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        L69:
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto L73
            java.lang.String r3 = "lite_interaction"
            goto L39
        L73:
            r3 = r4
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper.LJIILL(com.ss.android.ugc.aweme.profile.model.User, com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams, int):void");
    }

    public static void LJIILIIL(User user, RelationItemViewMobParams mobParams, int i, Function1 hookBlock) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(hookBlock, "hookBlock");
        if (mobParams.LJJI == 1) {
            LJIILLIIL(i, user, mobParams, "rec_user_show");
        } else {
            LJIIJ(user, mobParams, "impression", i, new ALambdaS511S0200000_38(user, (User) hookBlock, (Function1<? super RecommendUserEvent, Unit>) 140));
        }
    }

    public static void LIZJ(User user, RelationItemViewMobParams mobParams, String enterMethod, int i) {
        String str;
        AFLambdaS396S0000000_38 hookBlock = AFLambdaS396S0000000_38.get$arr$(448);
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(hookBlock, "hookBlock");
        if (user != null) {
            Intrinsics.areEqual(mobParams.LJJII, "share_token_card");
            EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
            enterPersonalDetailEvent.LJJLI = user.getUid();
            enterPersonalDetailEvent.LJLJLLL = String.valueOf(user.nowIcon);
            enterPersonalDetailEvent.LJLJJLL = user.getFollowStatus();
            String str2 = mobParams.LIZ;
            enterPersonalDetailEvent.LIZJ = str2;
            enterPersonalDetailEvent.LLIIJI = str2;
            enterPersonalDetailEvent.LJJLIIIJLLLLLLLZ = mobParams.LIZJ;
            if (StringUtilsKt.isNonNullOrEmpty(mobParams.LJJII)) {
                str = mobParams.LJJII;
            } else {
                str = "card";
            }
            enterPersonalDetailEvent.LJLIIIL = str;
            enterPersonalDetailEvent.LJJLIIIIJ = user.getUid();
            enterPersonalDetailEvent.LJJJJIZL(enterMethod);
            enterPersonalDetailEvent.LJJLIIIJ = user.getRequestId();
            enterPersonalDetailEvent.LJLIL = i;
            enterPersonalDetailEvent.LJLJI = user.getFollowerCount();
            enterPersonalDetailEvent.LJLILLLLZI = user.getRecommendReason();
            Intrinsics.checkNotNull(enterPersonalDetailEvent);
            hookBlock.invoke(enterPersonalDetailEvent);
            enterPersonalDetailEvent.post();
        }
    }

    public static void LJIILLIIL(int i, User user, RelationItemViewMobParams relationItemViewMobParams, String str) {
        if (user == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", relationItemViewMobParams.LIZ);
        eventMapBuilderNewBuilder.appendParam("previous_page", relationItemViewMobParams.LIZJ);
        eventMapBuilderNewBuilder.appendParam("request_id", user.getRequestId());
        eventMapBuilderNewBuilder.appendParam("rec_uid", user.getUid());
        eventMapBuilderNewBuilder.appendParam("impr_order", i);
        eventMapBuilderNewBuilder.appendParam("rec_reason", user.getRecommendReason());
        eventMapBuilderNewBuilder.appendParam("req_id", user.getRequestId());
        eventMapBuilderNewBuilder.appendParam("rec_user_fans_num", user.getFollowerCount());
        String str2 = relationItemViewMobParams.LJI;
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("parent_uid", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper", "com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper", "logRecommendCardNewStrategyEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/recuser/config/RelationItemViewMobParams;I)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.ugc.aweme.profile.model.User r9, com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper.LIZLLL(com.ss.android.ugc.aweme.profile.model.User, com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.content.Context r9, com.ss.android.ugc.aweme.profile.model.User r10, com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams r11, int r12) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.profile.model.User, com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams, int):void");
    }

    public static void LJIIJ(User user, RelationItemViewMobParams relationItemViewMobParams, String str, int i, Function1 function1) {
        boolean z;
        String str2;
        Boolean boolValueOf;
        String cardBackground;
        int iIntValue;
        Integer numInvoke;
        String str3;
        String str4;
        if (user == null) {
            return;
        }
        IGoldFamiliarFollowService iGoldFamiliarFollowServiceLJIJ = DowngradeGoldFamiliarFollowServiceImpl.LJIJ();
        iGoldFamiliarFollowServiceLJIJ.setEnterFrom(relationItemViewMobParams.LIZ);
        iGoldFamiliarFollowServiceLJIJ.setScene(relationItemViewMobParams.LJJII);
        RecommendUserEvent recommendUserEvent = new RecommendUserEvent(0);
        String uid = user.getUid();
        String str5 = "";
        if (uid == null) {
            uid = "";
        }
        recommendUserEvent.LJJJJZ = uid;
        String str6 = relationItemViewMobParams.LIZ;
        if (str6 == null) {
            str6 = "";
        }
        recommendUserEvent.LIZJ = str6;
        recommendUserEvent.LJJJLIIL = str;
        recommendUserEvent.LJJJLZIJ = i;
        List<Aweme> awemeList = user.getAwemeList();
        if (awemeList != null && !awemeList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        recommendUserEvent.LJJJJZI = str2;
        String requestId = user.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        recommendUserEvent.LJJJLL = requestId;
        String recommendReason = user.getRecommendReason();
        if (recommendReason == null) {
            recommendReason = "";
        }
        recommendUserEvent.LJJJZ = recommendReason;
        recommendUserEvent.LJJL = relationItemViewMobParams.LJJIIZI;
        recommendUserEvent.LJJLI = C19315910ao.LIZ(user);
        String str7 = relationItemViewMobParams.LJJII;
        if (str7 == null) {
            str7 = "";
        }
        recommendUserEvent.LJJLIIIIJ = str7;
        recommendUserEvent.LJJLIIIJILLIZJL = "nonempty";
        user.getUid();
        iGoldFamiliarFollowServiceLJIJ.LIZLLL();
        recommendUserEvent.LJJLIIIJJI = false;
        String strLJIIIIZZ = RelationService.INSTANCE.recommendService().LJIIIIZZ(user);
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "";
        }
        recommendUserEvent.LJJLJ = strLJIIIIZZ;
        RecLargeCardUserExtra recLargeCardUserExtra = user.getRecLargeCardUserExtra();
        if (recLargeCardUserExtra != null) {
            boolValueOf = Boolean.valueOf(recLargeCardUserExtra.isNextCard());
        } else {
            boolValueOf = null;
        }
        recommendUserEvent.LJJZ = C0G0D.LIZLLL(boolValueOf);
        RecLargeCardUserExtra recLargeCardUserExtra2 = user.getRecLargeCardUserExtra();
        if (recLargeCardUserExtra2 == null || (cardBackground = recLargeCardUserExtra2.getCardBackground()) == null) {
            cardBackground = "default";
        }
        recommendUserEvent.LJJLL = cardBackground;
        String str8 = relationItemViewMobParams.LIZJ;
        if (str8 != null) {
            str5 = str8;
        }
        recommendUserEvent.LJJLIL = str5;
        Integer numValueOf = Integer.valueOf(user.nowIcon);
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        recommendUserEvent.LJLIIL = iIntValue;
        Function0<Integer> function0 = relationItemViewMobParams.LJJIJ;
        if (function0 != null) {
            numInvoke = function0.invoke();
        } else {
            numInvoke = null;
        }
        recommendUserEvent.LJLIL = numInvoke;
        recommendUserEvent.LJJLJLI = C19315810an.LIZ(user);
        recommendUserEvent.LJJJJI = relationItemViewMobParams.LJJIIZ;
        if (Intrinsics.areEqual(str, "impression") && user.isNewRecommend()) {
            recommendUserEvent.LJJZZI = 1;
        } else {
            recommendUserEvent.LJJZZI = 0;
        }
        HashMap<String, String> mobParams = user.getMobParams();
        if (mobParams != null) {
            str3 = mobParams.get("is_from_cache");
        } else {
            str3 = null;
        }
        if (Intrinsics.areEqual(str3, ProfileManager.VERSION)) {
            recommendUserEvent.LJJZZIII = true;
        }
        if (relationItemViewMobParams.LJJIIJ) {
            recommendUserEvent.LIZLLL("from_homepage_familiar", ProfileManager.VERSION);
        }
        Intrinsics.checkNotNull(recommendUserEvent);
        function1.invoke(recommendUserEvent);
        RecommendReasonData recommendReasonData = user.recommendReasonData;
        if (recommendReasonData != null) {
            str4 = recommendReasonData.followCardClientTrackInfo;
        } else {
            str4 = null;
        }
        recommendUserEvent.LJLJI = str4;
        recommendUserEvent.LJLJJI = null;
        recommendUserEvent.post();
    }
}
