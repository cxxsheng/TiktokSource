package com.bytedance.ies.ugc.aweme.learning.utils.mob;

import X.C1027220cjF;
import X.C1027860ckH;
import X.C1067020dlR;
import X.C14KB;
import X.C1AHQ;
import X.C1AI0;
import X.C444930HQa;
import X.C928940aAj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.learning.base.LearningScene;
import com.bytedance.ies.ugc.aweme.learning.experiment.LearningFeedVideoCardExperiment;
import com.bytedance.ies.ugc.aweme.learning.manager.LearningFeedFirstDataManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.learning.LearningClientExtra;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LearningMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJI(String refreshMethod) {
        Intrinsics.checkNotNullParameter(refreshMethod, "refreshMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("refresh_method", refreshMethod);
        C1067020dlR.LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_learn", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "mobHomePageRefresh", "(Ljava/lang/String;)V", "0");
    }

    public static int LIZIZ(C1AHQ viewModel, int i) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if ((!((ArrayList) viewModel.d).isEmpty()) && LearningFeedVideoCardExperiment.LIZ()) {
            return i;
        }
        return i + 1;
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        String strLJII;
        String str;
        AnchorInfo anchorInfo;
        ShopAnchorInfoExtra shopAnchorInfoExtraLIZIZ;
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (shopAnchorInfoExtraLIZIZ = C928940aAj.LIZIZ(anchorInfo)) == null || (strLJII = shopAnchorInfoExtraLIZIZ.LJII()) == null) {
            strLJII = "";
        }
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(strLJII)) {
            eventMapBuilder.appendParam("product_id", strLJII);
        }
        if (loaderUtil.isNotNullOrEmpty(strLJII)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilder.appendParam("show_cart", str);
    }

    public static void LJIIIIZZ(Aweme aweme, boolean z) {
        String str;
        String aid;
        String authorUid;
        Integer numValueOf;
        String promotionId;
        Long lValueOf;
        String productId;
        String str2;
        SimplePromotion promotion;
        SimplePromotion promotion2;
        SimplePromotion promotion3;
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        if (z) {
            str = "product_entrance_show";
        } else {
            str = "product_entrance_click";
        }
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJ = "homepage_learn";
        String challengeId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1027860ckH.LJFF = aid;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1027860ckH.LJI = authorUid;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getFollowStatus());
        } else {
            numValueOf = null;
        }
        c1027860ckH.LJIILLIIL = numValueOf;
        if (aweme != null && (promotion3 = aweme.getPromotion()) != null) {
            promotionId = promotion3.getPromotionId();
        } else {
            promotionId = null;
        }
        c1027860ckH.LJIIJJI = promotionId;
        if (aweme != null && (promotion2 = aweme.getPromotion()) != null) {
            lValueOf = Long.valueOf(promotion2.getPromotionSource());
        } else {
            lValueOf = null;
        }
        c1027860ckH.LJIIL = lValueOf;
        if (aweme != null && (promotion = aweme.getPromotion()) != null) {
            productId = promotion.getProductId();
        } else {
            productId = null;
        }
        c1027860ckH.LJJII = productId;
        c1027860ckH.LJJIIJ = "video_cart_tag";
        if (aweme != null) {
            challengeId = aweme.getChallengeId();
        }
        c1027860ckH.LJJIIZI = challengeId;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("inner_rank", GeckoXAdapter.INVALID_BUCKET_ID);
        if (aweme != null) {
            if (aweme.learningCardType == 2) {
                str2 = "top_big_card";
            } else if (aweme.learningCardType == 1) {
                str2 = "big_card";
            } else {
                str2 = "small_card";
            }
        } else {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("outer_type", str2);
        c1027860ckH.LIZIZ = MapsKt__MapsKt.mapOf(pairArr);
        iCommerceServiceLIZIZ.logCommerceEvents(str, c1027860ckH);
    }

    public static void LJII(Aweme aweme, String str, boolean z) {
        String groupId;
        String authorUid;
        LogPbBean logPbBean;
        Integer numValueOf;
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder, aweme);
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_learn");
        if (aweme != null) {
            groupId = aweme.getGroupId();
        } else {
            groupId = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            logPbBean = aweme.logPb;
        } else {
            logPbBean = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", logPbBean);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("is_outer", (String) null);
        eventMapBuilderNewBuilder.appendParam("outer_type", str);
        if (z) {
            str2 = "open_mute";
        } else {
            str2 = "close_mute";
        }
        eventMapBuilderNewBuilder.appendParam("mute_status", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("learn_mute", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "reportLearnMute", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)V", "0");
    }

    public static void LJIIIZ(int i, String str, String str2, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        C1067020dlR.LIZ(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("rank", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_learn_edit_choice_video_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "reportTopCardShowEvent", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static void LIZJ(long j, long j2, long j3, long j4, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("total_cost", j);
        eventMapBuilderNewBuilder.appendParam("total_page_cost", j2);
        eventMapBuilderNewBuilder.appendParam("view_draw_cost", j3);
        eventMapBuilderNewBuilder.appendParam("player_cost", j4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("learning_detail_performance", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "mobDetailRenderFirstFrame", "(Ljava/lang/String;JJJJ)V", "0");
    }

    public static void LJ(FeedScene scene, Aweme aweme, Integer num, String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LJFF("learn_click", scene, aweme, num, str, str2, i);
    }

    public static void LJFF(String str, FeedScene feedScene, Aweme aweme, Integer num, String str2, String str3, int i) {
        if (aweme == null) {
            return;
        }
        String strLIZIZ = RequestIdService.LJ().LIZIZ(feedScene.LIZJ, aweme);
        int iIntValue = 0;
        if (strLIZIZ == null || strLIZIZ.length() == 0) {
            strLIZIZ = aweme.getRequestId();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        eventMapBuilderNewBuilder.appendParam("enter_from", feedScene.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilderNewBuilder.appendParam("log_pb", C14KB.LIZIZ(Integer.valueOf(feedScene.LIZJ), aweme.getAid()));
        LearningClientExtra learningClientExtra = aweme.getLearningClientExtra();
        if (learningClientExtra != null) {
            eventMapBuilderNewBuilder.appendParam("req_cnt", learningClientExtra.LIZ());
            eventMapBuilderNewBuilder.appendParam("req_method", learningClientExtra.LIZIZ());
        }
        LIZ(eventMapBuilderNewBuilder, aweme);
        eventMapBuilderNewBuilder.appendParam("request_id", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("channel_id", num);
        eventMapBuilderNewBuilder.appendParam("channel_title", str2);
        eventMapBuilderNewBuilder.appendParam("show_order", i);
        eventMapBuilderNewBuilder.appendParamIfNotNull("outer_type", str3);
        Integer num2 = aweme.duration;
        if (num2 != null) {
            iIntValue = num2.intValue();
        }
        eventMapBuilderNewBuilder.appendParam("item_duration", String.valueOf(iIntValue / 1000));
        C1067020dlR.LIZ(eventMapBuilderNewBuilder);
        String aid = aweme.getAid();
        String strValueOf = "0";
        if (aid == null) {
            aid = "0";
        }
        LearningFeedFirstDataManager learningFeedFirstDataManager = LearningFeedFirstDataManager.LIZ;
        int i2 = LearningFeedFirstDataManager.LJFF.get();
        if (Intrinsics.areEqual(str, "learn_show")) {
            strValueOf = String.valueOf(i2);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("点击：aid=");
            sb.append(aid);
            C444930HQa.LIZ("封面展示与点击", StringBuilderCache.release(sb));
            LearningFeedFirstDataManager.LJIIJ.contains(aid);
        }
        eventMapBuilderNewBuilder.appendParam("used_cache", strValueOf);
        C928940aAj.LIZ(aweme, new LearningMob$mobFeedCoverShowOrClick$params$1$1(eventMapBuilderNewBuilder));
        C1AI0 c1ai0 = C1AI0.LIZIZ;
        eventMapBuilderNewBuilder.appendParamIfNotNull("previous_enter_method", c1ai0.getRouteParams().c);
        eventMapBuilderNewBuilder.appendParamIfNotNull("previous_enter_from", c1ai0.getRouteParams().b);
        eventMapBuilderNewBuilder.appendParamIfNotNull("from_group_id", c1ai0.getRouteParams().d);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "mobFeedCoverShowOrClick", "(Ljava/lang/String;Lcom/bytedance/ies/ugc/aweme/hangout/feed/config/FeedScene;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LIZLLL(LearningScene scene, Aweme aweme, boolean z, String str, String str2, String str3, String str4, String str5, int i) {
        String enterMethod;
        String strLIZIZ;
        ShopAnchorInfoExtra shopAnchorInfoExtraLIZIZ;
        String strLJII;
        Object objValueOf;
        if ((i & 8) != 0) {
            enterMethod = "click_like";
        } else {
            enterMethod = null;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        if ((i & 32) != 0) {
            str2 = null;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        if ((i & 128) != 0) {
            str4 = null;
        }
        if ((i & 256) != 0) {
            str5 = null;
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (z) {
            strLIZIZ = DiggNotCheckLoginExperiment.LIZJ();
        } else {
            strLIZIZ = DiggNotCheckLoginExperiment.LIZIZ();
        }
        LikeVideoEvent likeVideoEvent = new LikeVideoEvent(strLIZIZ);
        likeVideoEvent.LIZJ = scene.LIZIZ;
        likeVideoEvent.LJJJLZIJ = scene.LIZJ;
        likeVideoEvent.LJJLIIIJ = enterMethod;
        if (scene.LIZ == LearningScene.ID.RECOMMEND) {
            likeVideoEvent.LIZLLL("is_double_rank", "3");
        }
        LearningScene.ID id = scene.LIZ;
        LearningScene.ID id2 = LearningScene.ID.LEARNING;
        String str6 = ProfileManager.VERSION;
        if (id == id2) {
            likeVideoEvent.LIZLLL("is_double_rank", ProfileManager.VERSION);
        }
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(str)) {
            likeVideoEvent.LIZLLL("outer_type", str);
        }
        if (loaderUtil.isNotNullOrEmpty(str3)) {
            likeVideoEvent.LIZLLL("inner_rank", str3);
        }
        String str7 = "";
        if (loaderUtil.isNotNullOrEmpty(str2)) {
            likeVideoEvent.LIZLLL("to_user_id", str2);
            User author = aweme.getAuthor();
            if (author == null) {
                objValueOf = "";
            } else {
                objValueOf = Integer.valueOf(author.getFollowStatus());
            }
            likeVideoEvent.LIZLLL("relation_tag", objValueOf.toString());
        }
        if (loaderUtil.isNotNullOrEmpty(str4)) {
            likeVideoEvent.LIZLLL("previous_enter_from", str4);
        }
        if (loaderUtil.isNotNullOrEmpty(str5)) {
            likeVideoEvent.LIZLLL("previous_enter_from", str5);
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null && (shopAnchorInfoExtraLIZIZ = C928940aAj.LIZIZ(anchorInfo)) != null && (strLJII = shopAnchorInfoExtraLIZIZ.LJII()) != null) {
            str7 = strLJII;
        }
        if (loaderUtil.isNotNullOrEmpty(str7)) {
            likeVideoEvent.LIZLLL("product_id", str7);
        }
        if (!loaderUtil.isNotNullOrEmpty(str7)) {
            str6 = "0";
        }
        likeVideoEvent.LIZLLL("show_cart", str6);
        likeVideoEvent.LJJJJIZL(aweme);
        likeVideoEvent.post();
    }
}
