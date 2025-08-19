package com.ss.android.ugc.aweme.feed.utils;

import X.C0G0D;
import X.C10W6;
import X.C1233120i5L;
import X.C14F4;
import X.C1675600tb1;
import X.C16EO;
import X.C1758820vlF;
import X.C19315810an;
import X.C19421210rn;
import X.C19423210s7;
import X.C19423410s9;
import X.C19423510sA;
import X.C19423610sB;
import X.C19423710sC;
import X.C21629519e6;
import X.C381700Er7;
import X.C488501oW;
import X.C818920Vxf;
import X.InterfaceC19423310s8;
import android.text.TextUtils;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.statistics.UnFollowFamiliarVideoMonitorSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.flowfeed.utils.i;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.ugc.aweme.LabelData;
import com.ss.ugc.aweme.RecommendReasonData;
import com.xiaomi.push.BuildConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class RelationStatistics {
    public static final Set<String> LIZ = new LinkedHashSet();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(306));

    public static boolean LJI(Aweme aweme) {
        String str;
        if (aweme.getMobParams() == null) {
            return false;
        }
        HashMap<String, String> mobParams = aweme.getMobParams();
        if (mobParams != null) {
            str = mobParams.get("is_from_recommend_card_publishment");
        } else {
            str = null;
        }
        return TextUtils.equals(str, ProfileManager.VERSION);
    }

    public static String LIZIZ(Aweme aweme) {
        String str;
        if (aweme == null) {
            return "item";
        }
        if (aweme.getMobParams() != null) {
            HashMap<String, String> mobParams = aweme.getMobParams();
            if (mobParams != null) {
                str = mobParams.get("is_from_recommend_card_publishment");
            } else {
                str = null;
            }
            if (TextUtils.equals(str, ProfileManager.VERSION)) {
                if (LJFF(aweme)) {
                    return "big_card";
                }
                return "card";
            }
        }
        if (!aweme.isForwardAweme()) {
            return "item";
        }
        return UGCMonitor.TYPE_REPOST;
    }

    public static boolean LIZLLL(Aweme aweme) {
        HashMap<String, String> mobParams;
        String str;
        if (aweme != null && (mobParams = aweme.getMobParams()) != null && mobParams.get("gd_label") != null) {
            HashMap<String, String> mobParams2 = aweme.getMobParams();
            if (mobParams2 != null) {
                str = mobParams2.get("is_outer_push");
            } else {
                str = null;
            }
            return TextUtils.equals(str, ProfileManager.VERSION);
        }
        return false;
    }

    public static boolean LJ(Aweme aweme) {
        String str;
        HashMap<String, String> mobParams = aweme.getMobParams();
        if (mobParams != null && mobParams.get("gd_label") != null) {
            HashMap<String, String> mobParams2 = aweme.getMobParams();
            if (mobParams2 != null) {
                str = mobParams2.get("is_push_familiar_publishment");
            } else {
                str = null;
            }
            return TextUtils.equals(str, ProfileManager.VERSION);
        }
        return false;
    }

    public static boolean LJFF(Aweme aweme) {
        String str;
        if (aweme != null && aweme.getMobParams() != null) {
            HashMap<String, String> mobParams = aweme.getMobParams();
            if (mobParams != null) {
                str = mobParams.get("is_from_recommend_feed_large_card_publishment");
            } else {
                str = null;
            }
            return TextUtils.equals(str, ProfileManager.VERSION);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            r3 = 0
            if (r4 != 0) goto L4
            return r3
        L4:
            boolean r0 = X.C10W6.LJIIL(r4)
            if (r0 != 0) goto L5b
            boolean r0 = r4.isFamiliar()
            if (r0 != 0) goto L5a
            java.util.HashMap r0 = r4.getMobParams()
            r2 = 0
            if (r0 == 0) goto L2d
            java.util.HashMap r1 = r4.getMobParams()
            if (r1 == 0) goto L5c
            java.lang.String r0 = "is_feed_familiar_publishment"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
        L25:
            java.lang.String r0 = "1"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L5a
        L2d:
            boolean r0 = LJI(r4)
            if (r0 != 0) goto L5a
            boolean r0 = LIZLLL(r4)
            if (r0 != 0) goto L5a
            boolean r0 = LJ(r4)
            if (r0 != 0) goto L5a
            com.ss.android.ugc.aweme.service.RelationService r1 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.10cQ r0 = r1.abService()
            boolean r0 = r0.LJIJ(r2)
            if (r0 == 0) goto L5b
            X.10s8 r1 = r1.feedService()
            X.10s7 r0 = new X.10s7
            r0.<init>(r4, r2, r2)
            boolean r0 = r1.LJIILJJIL(r0)
            if (r0 == 0) goto L5b
        L5a:
            r3 = 1
        L5b:
            return r3
        L5c:
            r1 = r2
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.utils.RelationStatistics.LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static void LJII(C19423610sB param) {
        String str;
        RecommendReasonData recommendReasonData;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!C10W6.LJIIL(param.LIZ)) {
            if ((!i.LIZIZ(param.LIZ) && param.LIZ.getAwemeType() != 2) || C21629519e6.LJJJJLL(param.LIZ)) {
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
            eventMapBuilderNewBuilder.appendParam("event_type", param.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("rec_uid", C16EO.LJIIJJI(param.LIZ));
            eventMapBuilderNewBuilder.appendParam("req_id", param.LIZ.getRequestId());
            eventMapBuilderNewBuilder.appendParam("rec_reason", param.LIZJ);
            eventMapBuilderNewBuilder.appendParam("card_type", param.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("impr_order", param.LJ);
            eventMapBuilderNewBuilder.appendParam("group_id", param.LIZ.getAid());
            if (param.LIZ.showAddMateBtn) {
                eventMapBuilderNewBuilder.appendParam("is_add_friend", 1);
            }
            User author = param.LIZ.getAuthor();
            if (author != null && (recommendReasonData = author.recommendReasonData) != null) {
                str = recommendReasonData.followCardClientTrackInfo;
            } else {
                str = null;
            }
            C488501oW.LIZ(str, new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 46));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.RelationStatistics", "com.ss.android.ugc.aweme.feed.utils.RelationStatistics", "mobFollowCardBind", "(Lcom/ss/android/ugc/aweme/feed/param/MobFollowCardBindParam;)V", "0");
        }
    }

    public static boolean LJIIIIZZ(C19423510sA param) {
        Boolean boolValueOf;
        String str;
        String str2;
        String str3;
        String strLIZ;
        RecommendReasonData recommendReasonData;
        Intrinsics.checkNotNullParameter(param, "param");
        Aweme aweme = param.LIZ;
        if (aweme == null || !LJIIJ(aweme)) {
            return false;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
        eventMapBuilderNewBuilder.appendParam("previous_page", param.LIZJ);
        eventMapBuilderNewBuilder.appendParam("to_user_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("log_pb", param.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("card_type", LIZIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("rec_user_type", RelationService.INSTANCE.recommendService().LJIIIIZZ(aweme.getAuthor()));
        eventMapBuilderNewBuilder.appendParam("rec_uid", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("rec_reason", param.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("is_next_item", 0);
        eventMapBuilderNewBuilder.appendParam("second_previous_page", param.LJFF);
        User author = aweme.getAuthor();
        String str4 = null;
        if (author != null) {
            boolValueOf = Boolean.valueOf(author.hideRecFollowButton);
        } else {
            boolValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("hide_rec_follow_button", C0G0D.LIZLLL(boolValueOf) ? 1 : 0);
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            str = author2.recUserRecallType;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("rec_user_recall_type", str);
        if (LIZLLL(aweme) || LJ(aweme)) {
            HashMap<String, String> mobParams = aweme.getMobParams();
            if (mobParams != null) {
                str2 = mobParams.get("gd_label");
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("gd_label", str2);
            eventMapBuilderNewBuilder.appendParam("previous_page", param.LIZJ);
            eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
            HashMap<String, String> mobParams2 = aweme.getMobParams();
            if (mobParams2 != null) {
                str3 = mobParams2.get("push_id");
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("push_id", str3);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder, aweme);
        User author3 = aweme.getAuthor();
        if (author3 != null) {
            strLIZ = C19315810an.LIZ(author3);
        } else {
            strLIZ = "";
        }
        eventMapBuilderNewBuilder.appendParam("follow_type", strLIZ);
        if (aweme.showAddMateBtn) {
            eventMapBuilderNewBuilder.appendParam("is_add_friend", 1);
        }
        eventMapBuilderNewBuilder.appendParam("now_type", "others");
        if (param.LJ) {
            eventMapBuilderNewBuilder.appendParam("from_homepage_familiar", ProfileManager.VERSION);
        }
        User author4 = aweme.getAuthor();
        if (author4 != null && (recommendReasonData = author4.recommendReasonData) != null) {
            str4 = recommendReasonData.followCardClientTrackInfo;
        }
        C488501oW.LIZ(str4, new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 47));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_from_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.RelationStatistics", "com.ss.android.ugc.aweme.feed.utils.RelationStatistics", "mobFollowFromCard", "(Lcom/ss/android/ugc/aweme/feed/param/MobFollowFromCardParam;)Z", "0");
        return true;
    }

    public static void LJIIIZ(C19423410s9 param) throws JSONException {
        FeedParam feedParam;
        C19423710sC c19423710sC;
        String str;
        String str2;
        int iIntValue;
        String watchType;
        String roomId;
        String anchorId;
        String privacyStatus;
        String coPlayUserType;
        String coPlayBelongUserType;
        String coPlayOperateUser;
        Boolean boolValueOf;
        String str3;
        String strLIZ;
        FeedParam feedParam2;
        User author;
        RecommendReasonData recommendReasonData;
        String str4;
        String str5;
        FeedLiveShareParams feedLiveShareParams;
        FeedLiveShareParams feedLiveShareParams2;
        FeedLiveShareParams feedLiveShareParams3;
        FeedLiveShareParams feedLiveShareParams4;
        FeedLiveShareParams feedLiveShareParams5;
        FeedLiveShareParams feedLiveShareParams6;
        FeedLiveShareParams feedLiveShareParams7;
        LabelData labelData;
        String uid;
        String uid2;
        List<Integer> listLIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        Aweme aweme = param.LIZ;
        if (aweme == null) {
            return;
        }
        String str6 = param.LIZIZ;
        String str7 = param.LIZJ;
        C1233120i5L c1233120i5L = param.LJFF;
        String str8 = null;
        if (!C21629519e6.LJJJJLL(aweme)) {
            if ((!TextUtils.equals(str6, "follow_card_push_publish") || TextUtils.equals(str7, "impression")) && ((!aweme.isFamiliar() || C10W6.LJIIL(aweme) || (!TextUtils.equals("homepage_hot", str6) && !TextUtils.equals(BuildConfig.BUILD_TYPE, str6))) && (((C10W6.LJIIL(aweme) && ((c19423710sC = (C19423710sC) UnFollowFamiliarVideoMonitorSettings.LIZ.getValue()) == null || !c19423710sC.LIZIZ())) || !TextUtils.equals("homepage_familiar", str6)) && !LIZLLL(aweme)))) {
                RelationService relationService = RelationService.INSTANCE;
                if (relationService.abService().LJIJ(str6)) {
                    InterfaceC19423310s8 interfaceC19423310s8FeedService = relationService.feedService();
                    if (c1233120i5L != null) {
                        feedParam = c1233120i5L.LIZIZ;
                    } else {
                        feedParam = null;
                    }
                    if (!interfaceC19423310s8FeedService.LJIILJJIL(new C19423210s7(aweme, str6, feedParam))) {
                        return;
                    }
                } else {
                    return;
                }
            }
            String str9 = param.LIZIZ;
            String str10 = param.LIZJ;
            String str11 = aweme.getAid() + '@' + str9;
            if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn() && Intrinsics.areEqual(str10, "impression") && !LIZ.contains(str11)) {
                Set<String> set = C1675600tb1.LIZ;
                boolean zLIZJ = C1675600tb1.LIZJ(aweme);
                RelationLog.i("unfollow_familiar_video", "video show when personalRecommendOff, prepare monitor, aid=" + aweme.getAid() + ", aweme_type=" + aweme.getAwemeType() + ", isAlienCard=" + zLIZJ);
                if (zLIZJ) {
                    RelationLog.i("unfollow_familiar_video", "video show when personalRecommendOff, skip monitor because isAlienCard");
                } else {
                    C19423710sC c19423710sC2 = (C19423710sC) UnFollowFamiliarVideoMonitorSettings.LIZ.getValue();
                    if (c19423710sC2 != null && (listLIZ = c19423710sC2.LIZ()) != null && listLIZ.contains(Integer.valueOf(aweme.getAwemeType()))) {
                        RelationLog.i("unfollow_familiar_video", "video show when personalRecommendOff, skip monitor because awemeType");
                    } else {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("aid", aweme.getAid());
                            jSONObject.put("enter_from", str9);
                            jSONObject.put("type", "impression_with_rec_switch_off");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.rel22", "chper5rec2sw", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.log("RelationStatistics", e.getStackTrace().toString());
                        }
                        ApmAgent.monitorEvent("unfollow_familiar_video_monitor", jSONObject, null, null);
                        RelationLog.i("unfollow_familiar_video", "real monitor, " + FormatExtensionKtKt.toJSONString(jSONObject));
                        LIZ.add(str11);
                    }
                }
            }
            if (TextUtils.equals(param.LIZJ, "impression")) {
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    uid = author2.getUid();
                } else {
                    uid = null;
                }
                if (!TextUtils.isEmpty(uid)) {
                    RelationService.INSTANCE.recUserLegacyService().LIZ();
                    C1758820vlF c1758820vlF = C818920Vxf.LIZ;
                    User author3 = aweme.getAuthor();
                    if (author3 != null) {
                        uid2 = author3.getUid();
                    } else {
                        uid2 = null;
                    }
                    c1758820vlF.LIZ(-1, uid2);
                }
            }
            Map mapLIZLLL = C14F4.LIZLLL(aweme);
            String str12 = "";
            if (!mapLIZLLL.containsKey("default_data") || (labelData = (LabelData) ((LinkedHashMap) mapLIZLLL).get("default_data")) == null || (str = labelData.recommendReason) == null) {
                str = "";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", param.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("event_type", param.LIZJ);
            eventMapBuilderNewBuilder.appendParam("rec_uid", C16EO.LIZJ(aweme));
            eventMapBuilderNewBuilder.appendParam("req_id", aweme.getRequestId());
            eventMapBuilderNewBuilder.appendParam("rec_reason", str);
            if (aweme.isForwardAweme()) {
                str2 = UGCMonitor.TYPE_REPOST;
            } else {
                str2 = "item";
            }
            eventMapBuilderNewBuilder.appendParam("card_type", str2);
            eventMapBuilderNewBuilder.appendParam("repost_from_group_id", aweme.getRepostFromGroupId());
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            IGoldFamiliarFollowService iGoldFamiliarFollowService = (IGoldFamiliarFollowService) LIZIZ.getValue();
            aweme.getAuthor();
            iGoldFamiliarFollowService.LJIILL();
            eventMapBuilderNewBuilder.appendParam("is_gold_coins_show", "0");
            Integer num = (Integer) ((LinkedHashMap) C19421210rn.LIZ).get(aweme.getAid());
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            eventMapBuilderNewBuilder.appendParam("impr_order", iIntValue);
            C1233120i5L c1233120i5L2 = param.LJFF;
            if (c1233120i5L2 != null && (feedLiveShareParams7 = c1233120i5L2.LIZ) != null) {
                watchType = feedLiveShareParams7.getWatchType();
            } else {
                watchType = null;
            }
            eventMapBuilderNewBuilder.appendParam("watch_type", watchType);
            C1233120i5L c1233120i5L3 = param.LJFF;
            if (c1233120i5L3 != null && (feedLiveShareParams6 = c1233120i5L3.LIZ) != null) {
                roomId = feedLiveShareParams6.getRoomId();
            } else {
                roomId = null;
            }
            eventMapBuilderNewBuilder.appendParam("co_play_room_id", roomId);
            C1233120i5L c1233120i5L4 = param.LJFF;
            if (c1233120i5L4 != null && (feedLiveShareParams5 = c1233120i5L4.LIZ) != null) {
                anchorId = feedLiveShareParams5.getAnchorId();
            } else {
                anchorId = null;
            }
            eventMapBuilderNewBuilder.appendParam("co_play_anchor_id", anchorId);
            C1233120i5L c1233120i5L5 = param.LJFF;
            if (c1233120i5L5 != null && (feedLiveShareParams4 = c1233120i5L5.LIZ) != null) {
                privacyStatus = feedLiveShareParams4.getPrivacyStatus();
            } else {
                privacyStatus = null;
            }
            eventMapBuilderNewBuilder.appendParam("co_play_privacy_status", privacyStatus);
            C1233120i5L c1233120i5L6 = param.LJFF;
            if (c1233120i5L6 != null && (feedLiveShareParams3 = c1233120i5L6.LIZ) != null) {
                coPlayUserType = feedLiveShareParams3.getCoPlayUserType();
            } else {
                coPlayUserType = null;
            }
            eventMapBuilderNewBuilder.appendParam("co_play_user_type", coPlayUserType);
            C1233120i5L c1233120i5L7 = param.LJFF;
            if (c1233120i5L7 != null && (feedLiveShareParams2 = c1233120i5L7.LIZ) != null) {
                coPlayBelongUserType = feedLiveShareParams2.getCoPlayBelongUserType();
            } else {
                coPlayBelongUserType = null;
            }
            eventMapBuilderNewBuilder.appendParam("co_play_belong_user_type", coPlayBelongUserType);
            C1233120i5L c1233120i5L8 = param.LJFF;
            if (c1233120i5L8 != null && (feedLiveShareParams = c1233120i5L8.LIZ) != null) {
                coPlayOperateUser = feedLiveShareParams.getCoPlayOperateUser();
            } else {
                coPlayOperateUser = null;
            }
            eventMapBuilderNewBuilder.appendParam("co_play_operate_user", coPlayOperateUser);
            User author4 = aweme.getAuthor();
            if (author4 != null) {
                boolValueOf = Boolean.valueOf(author4.hideRecFollowButton);
            } else {
                boolValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("hide_rec_follow_button", C0G0D.LIZLLL(boolValueOf) ? 1 : 0);
            User author5 = aweme.getAuthor();
            if (author5 != null) {
                str3 = author5.recUserRecallType;
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("rec_user_recall_type", str3);
            eventMapBuilderNewBuilder.appendParam("is_next_item", 0);
            User author6 = aweme.getAuthor();
            if (author6 != null) {
                strLIZ = C19315810an.LIZ(author6);
            } else {
                strLIZ = null;
            }
            eventMapBuilderNewBuilder.appendParam("follow_type", strLIZ);
            C1233120i5L c1233120i5L9 = param.LJFF;
            if (c1233120i5L9 != null) {
                feedParam2 = c1233120i5L9.LIZIZ;
            } else {
                feedParam2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("item_source", LIZJ(aweme, feedParam2));
            if (LIZLLL(aweme)) {
                HashMap<String, String> mobParams = aweme.getMobParams();
                if (mobParams != null) {
                    str4 = mobParams.get("gd_label");
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("gd_label", str4);
                eventMapBuilderNewBuilder.appendParam("previous_page", "out_push");
                eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
                HashMap<String, String> mobParams2 = aweme.getMobParams();
                if (mobParams2 != null) {
                    str5 = mobParams2.get("push_id");
                } else {
                    str5 = null;
                }
                eventMapBuilderNewBuilder.appendParam("push_id", str5);
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LIZ(eventMapBuilderNewBuilder, aweme);
            if (Intrinsics.areEqual(param.LIZJ, "impression")) {
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                String authorUid = aweme.getAuthorUid();
                if (authorUid != null) {
                    str12 = authorUid;
                }
                Map<String, Integer> map = FamiliarFollowActionPresenter.C;
                boolean z = !((LinkedHashMap) map).keySet().contains(aid);
                boolean zLJJIJL = CommonFeedServiceImpl.LJJJ().LJJIJL(aid);
                eventMapBuilderNewBuilder.appendParam("can_show_button", ObjectExtKt.toInt(z));
                eventMapBuilderNewBuilder.appendParam("can_show_reason", ObjectExtKt.toInt(zLJJIJL));
                if (!z || !zLJJIJL) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("hide_button_reason", ((LinkedHashMap) map).get(aid));
                        jSONObject2.put("can_show_button", ObjectExtKt.toInt(z));
                        jSONObject2.put("can_show_reason", ObjectExtKt.toInt(zLJJIJL));
                        jSONObject2.put("is_in_user_center", ObjectExtKt.toInt(C381700Er7.LIZIZ.LJIIJ(str12)));
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ut.rel22", "apuicanspar", "org/json/JSONException", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e2);
                    }
                    ApmAgent.monitorEvent("unfollow_familiar_video_hide_follow_button_wrongly", jSONObject2, null, null);
                }
            }
            if (C21629519e6.LJIJI(aweme)) {
                eventMapBuilderNewBuilder.appendParam("now_type", "clear_moment");
            } else {
                eventMapBuilderNewBuilder.appendParam("now_type", "others");
            }
            if (!TextUtils.isEmpty(param.LIZLLL)) {
                eventMapBuilderNewBuilder.appendParam("enter_method", param.LIZLLL);
            }
            int i = param.LJ;
            if (i != -1) {
                eventMapBuilderNewBuilder.appendParam("feed_order", i);
            }
            Aweme aweme2 = param.LIZ;
            if (aweme2 != null && aweme2.showAddMateBtn) {
                eventMapBuilderNewBuilder.appendParam("is_add_friend", 1);
            }
            Aweme aweme3 = param.LIZ;
            if (aweme3 != null && (author = aweme3.getAuthor()) != null && (recommendReasonData = author.recommendReasonData) != null) {
                str8 = recommendReasonData.followCardClientTrackInfo;
            }
            C488501oW.LIZ(str8, new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 48));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.RelationStatistics", "com.ss.android.ugc.aweme.feed.utils.RelationStatistics", "mobRecommendFamiliarVideoAction", "(Lcom/ss/android/ugc/aweme/feed/param/MobRecommendFamiliarVideoActionParam;)V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r3, com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            java.util.HashMap r0 = r4.getMobParams()
            java.lang.String r2 = "is_next_item"
            if (r0 == 0) goto L1e
            java.util.HashMap r0 = r4.getMobParams()
            java.lang.Object r0 = r0.get(r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.String r1 = "1"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L1e
        L1a:
            r3.appendParam(r2, r1)
            return
        L1e:
            java.lang.String r1 = "0"
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.utils.RelationStatistics.LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static String LIZJ(Aweme aweme, FeedParam feedParam) {
        HashMap<String, String> logExtra;
        String str;
        if (aweme == null) {
            return null;
        }
        if (LJI(aweme)) {
            return "card";
        }
        if (LJFF(aweme)) {
            return "big_card";
        }
        if (feedParam != null && (logExtra = feedParam.getLogExtra()) != null && (str = logExtra.get("item_source")) != null) {
            return str;
        }
        return "";
    }
}
