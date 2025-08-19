package com.ss.android.ugc.aweme.comment.util;

import X.AbstractC20793016Ib;
import X.C03CW;
import X.C1027220cjF;
import X.C1044620dBJ;
import X.C1052020dNF;
import X.C1053230dPC;
import X.C1054400dR5;
import X.C1062810dee;
import X.C1067490dmC;
import X.C1068800doJ;
import X.C1079320e5H;
import X.C14KB;
import X.C1994307ko;
import X.C1DCZ;
import X.C2025607pr;
import X.C2025707ps;
import X.C21629519e6;
import X.C21633819en;
import X.C2379609Dz;
import X.C2401111IsM;
import X.C562730LvQ;
import X.InterfaceC1067450dm8;
import X.InterfaceC1067480dmB;
import X.InterfaceC1069600dpb;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.SlidesDetailCommentParams;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.PostCommentEvent;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPreviewEdit;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PostCommentMobUtil {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x083c  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x085e  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x08ab  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0946  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0948  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0972  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0974  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0979  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x097b  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x097e  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0984  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0987  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x098d  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0990  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0996  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0999 A[PHI: r0
      0x0999: PHI (r0v187 java.lang.String) = (r0v186 java.lang.String), (r0v245 java.lang.String) binds: [B:382:0x0810, B:386:0x081a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v131, types: [int] */
    /* JADX WARN: Type inference failed for: r0v264 */
    /* JADX WARN: Type inference failed for: r0v332, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v373, types: [X.0vdr] */
    /* JADX WARN: Type inference failed for: r0v390, types: [com.ss.android.ugc.aweme.metrics.DefaultExtraEventParam, com.ss.android.ugc.aweme.metrics.ExtraMetricsParam] */
    /* JADX WARN: Type inference failed for: r0v421 */
    /* JADX WARN: Type inference failed for: r1v95, types: [com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.16Ib, com.ss.android.ugc.aweme.comment.statistics.PostCommentEvent, com.ss.android.ugc.aweme.metrics.CommonMetricsEvent, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(com.ss.android.ugc.aweme.comment.param.PublishMobParam r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.util.PostCommentMobUtil.LJIIIZ(com.ss.android.ugc.aweme.comment.param.PublishMobParam):void");
    }

    public static String LIZIZ(PublishMobParam publishMobParam) {
        boolean zIsHotPlayer;
        if (TextUtils.equals(publishMobParam.LJFF(), "homepage_fresh_topic")) {
            return publishMobParam.LJFF();
        }
        VideoCommentPageParam videoCommentPageParam = publishMobParam.LJII;
        if (videoCommentPageParam != null) {
            zIsHotPlayer = videoCommentPageParam.isHotPlayer();
        } else {
            zIsHotPlayer = false;
        }
        if (Intrinsics.areEqual(Boolean.valueOf(zIsHotPlayer), Boolean.TRUE)) {
            return "trending_page";
        }
        return publishMobParam.LJFF();
    }

    public static int LIZJ(Aweme aweme) {
        if (aweme.fromNearbyBar != null && C2401111IsM.LIZIZ.LLILII(aweme)) {
            return 31;
        }
        if (aweme.getRelationLabel() == null) {
            return -1;
        }
        RelationDynamicLabel relationLabel = aweme.getRelationLabel();
        Intrinsics.checkNotNull(relationLabel);
        return relationLabel.getType();
    }

    public static void LJII(AbstractC20793016Ib abstractC20793016Ib, PublishMobParam publishMobParam) {
        String str = publishMobParam.LJIJI;
        if (str != null && str.length() > 100) {
            abstractC20793016Ib.LIZLLL("is_long_comment", ProfileManager.VERSION);
        }
    }

    public static String LIZLLL(Comment comment, PublishMobParam publishMobParam) {
        Integer numIsNoteComment;
        if (TextUtils.equals(publishMobParam.LJJLI, "reply") && comment != null && (numIsNoteComment = comment.isNoteComment()) != null && numIsNoteComment.intValue() == 1) {
            return ProfileManager.VERSION;
        }
        if (TextUtils.equals(publishMobParam.LJJLI, "reply_to_reply") && publishMobParam.LJJLJ) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static void LIZ(PostCommentEvent postCommentEvent, PublishMobParam publishMobParam) {
        String str;
        String str2;
        String str3;
        String str4;
        if (CommentFeatureSettingsForPreviewEdit.LIZ() && publishMobParam.LJLJLLL) {
            boolean z = publishMobParam.LJLLI;
            String str5 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            postCommentEvent.LIZLLL("click_edit_finish", str);
            if (!publishMobParam.LJLLILLLL) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            postCommentEvent.LIZLLL("is_cut", str2);
            if (!publishMobParam.LJLLJ) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            postCommentEvent.LIZLLL("is_eraser", str3);
            if (!publishMobParam.LJLLL) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            postCommentEvent.LIZLLL("is_graffiti", str4);
            if (!publishMobParam.LJLL) {
                str5 = "0";
            }
            postCommentEvent.LIZLLL("is_livechange", str5);
        }
    }

    public static void LJI(PostCommentEvent postCommentEvent, Comment comment, PublishMobParam publishMobParam) {
        String str;
        if (comment != null && TextUtils.equals(publishMobParam.LJJLI, "reply") && postCommentEvent != null) {
            if (comment.isVisitorFirstCmt()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            postCommentEvent.LIZLLL("is_first_comment", str);
        }
    }

    public static void LJFF(PostCommentEvent postCommentEvent, Comment comment, PublishMobParam publishMobParam) {
        String str;
        if (comment != null) {
            if (TextUtils.equals(publishMobParam.LJJLI, "reply") || TextUtils.equals(publishMobParam.LJJLI, "reply_to_reply")) {
                if (postCommentEvent != null) {
                    List<TextExtraStruct> textExtra = comment.getTextExtra();
                    if (textExtra == null || ((textExtra instanceof Collection) && textExtra.isEmpty())) {
                        str = "0";
                        postCommentEvent.LIZLLL("parent_comment_has_at", str);
                    } else {
                        for (TextExtraStruct textExtraStruct : textExtra) {
                            if (textExtraStruct.getType() == 0 && textExtraStruct.getSubtype() == 0) {
                                str = ProfileManager.VERSION;
                                break;
                            }
                        }
                        str = "0";
                        postCommentEvent.LIZLLL("parent_comment_has_at", str);
                    }
                }
                if (TextUtils.equals(publishMobParam.LJJLI, "reply")) {
                    if (postCommentEvent != null) {
                        postCommentEvent.LIZLLL("is_high_quality_comment", String.valueOf(C1044620dBJ.LJIILIIL(comment)));
                    }
                } else {
                    if (postCommentEvent == null) {
                        return;
                    }
                    postCommentEvent.LIZLLL("is_high_quality_comment", "0");
                }
            }
        }
    }

    public static void LJIIIIZZ(AbstractC20793016Ib abstractC20793016Ib, Aweme aweme, PublishMobParam publishMobParam) {
        String str;
        for (Map.Entry entry : ((LinkedHashMap) C2379609Dz.LJ(aweme)).entrySet()) {
            abstractC20793016Ib.LIZLLL((String) entry.getKey(), (String) entry.getValue());
        }
        Integer numLJIJJ = publishMobParam.LJIJJ();
        if (numLJIJJ != null) {
            boolean z = true;
            if (numLJIJJ.intValue() == 1) {
                Boolean boolLJIJI = publishMobParam.LJIJI();
                Boolean bool = Boolean.TRUE;
                boolean zAreEqual = Intrinsics.areEqual(boolLJIJI, bool);
                String str2 = ProfileManager.VERSION;
                if (!zAreEqual) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                abstractC20793016Ib.LIZLLL("is_landscape_first", str);
                VideoCommentPageParam videoCommentPageParam = publishMobParam.LJII;
                if (videoCommentPageParam == null || !videoCommentPageParam.isLandscapeSlide()) {
                    z = false;
                }
                if (!Intrinsics.areEqual(Boolean.valueOf(z), bool)) {
                    str2 = "0";
                }
                abstractC20793016Ib.LIZLLL("is_slide_video", str2);
            }
        }
    }

    @JvmStatic
    public static final void LJ(CommentRoot<?> commentRoot, Comment comment, PublishMobParam param) {
        boolean z;
        String strValueOf;
        Activity currentActivity;
        VideoCommentPageParam videoCommentPageParam;
        Integer numValueOf;
        RelationDynamicLabel relationLabel;
        String labelText;
        Integer numValueOf2;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme awemeLIZIZ;
        Comment comment2;
        boolean zIsMyProfile;
        String strLJIIL;
        String uid;
        int orientationMode;
        int i;
        Object objValueOf;
        String str;
        int pageType;
        String str2;
        String str3;
        String string;
        int orientationMode2;
        String str4;
        HashMap<String, String> priceTrackerParam;
        VideoCommentPageParam videoCommentPageParam2;
        Map<String, Object> mobExtra;
        int openFromType;
        String strLJII;
        boolean zIsSlidesDetail;
        SlidesDetailCommentParams slidesDetailCommentParams;
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.LJFF == null && commentRoot != null) {
            param.LJFF = commentRoot;
        }
        if (param.LIZIZ() == null && commentRoot != null && C1052020dNF.LJIILJJIL(commentRoot)) {
            if (C1052020dNF.LIZIZ(commentRoot) == null) {
                return;
            } else {
                param.LJ = C1052020dNF.LIZIZ(commentRoot);
            }
        }
        if (param.LJI == null) {
            param.LJI = comment;
        }
        String strLJIIJ = param.LJIIJ();
        if (strLJIIJ != null && strLJIIJ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String strValueOf2 = "";
        if (z) {
            VideoCommentPageParam videoCommentPageParam3 = param.LJII;
            if (videoCommentPageParam3 != null) {
                openFromType = videoCommentPageParam3.getOpenFromType();
            } else {
                openFromType = -1;
            }
            Integer numValueOf3 = Integer.valueOf(openFromType);
            if (numValueOf3 == null || numValueOf3.intValue() != 4) {
                strLJII = "";
            } else {
                InterfaceC1069600dpb familiarFeedStaticsService = FamiliarFeedService.INSTANCE.getFamiliarFeedStaticsService();
                VideoCommentPageParam videoCommentPageParam4 = param.LJII;
                if (videoCommentPageParam4 != null && (slidesDetailCommentParams = videoCommentPageParam4.getSlidesDetailCommentParams()) != null) {
                    zIsSlidesDetail = slidesDetailCommentParams.isSlidesDetail();
                } else {
                    zIsSlidesDetail = false;
                }
                strLJII = familiarFeedStaticsService.LJII(zIsSlidesDetail);
            }
            param.LJIILJJIL = strLJII;
        }
        if (param.LJJLI == null) {
            param.LJJLI = C1062810dee.LIZIZ(param.LJI);
        }
        if (param.LJIIIZ == 2 && param.LJIIIIZZ && (awemeLIZIZ = param.LIZIZ()) != null && (comment2 = param.LJI) != null) {
            if (!Intrinsics.areEqual("opus", param.LJIIL()) && !Intrinsics.areEqual("collection", param.LJIIL())) {
                strLJIIL = param.LJIIL();
            } else {
                VideoCommentPageParam videoCommentPageParam5 = param.LJII;
                if (videoCommentPageParam5 != null) {
                    zIsMyProfile = videoCommentPageParam5.isMyProfile();
                } else {
                    zIsMyProfile = false;
                }
                if (Intrinsics.areEqual(Boolean.valueOf(zIsMyProfile), Boolean.TRUE)) {
                    strLJIIL = "personal_homepage";
                } else {
                    strLJIIL = "others_homepage";
                }
            }
            String cid = comment2.getCid();
            User user = comment2.getUser();
            if (user == null || (uid = user.getUid()) == null) {
                uid = "";
            }
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("reply_uid", uid);
            eventJsonBuilderNewBuilder.addValuePair("author_id", awemeLIZIZ.getAuthorUid());
            eventJsonBuilderNewBuilder.addValuePair("reply_comment_id", cid);
            eventJsonBuilderNewBuilder.addValuePair("is_photo", Integer.valueOf(C21629519e6.LJJJIL(awemeLIZIZ) ? 1 : 0));
            eventJsonBuilderNewBuilder.addValuePair("enter_method", param.LJJLIIIJILLIZJL);
            eventJsonBuilderNewBuilder.addValuePair("is_retry", Integer.valueOf(param.LJJLIIIIJ ? 1 : 0));
            Boolean boolLJIJI = param.LJIJI();
            Boolean bool = Boolean.TRUE;
            eventJsonBuilderNewBuilder.addValuePair("is_landscape_first", Integer.valueOf(Intrinsics.areEqual(boolLJIJI, bool) ? 1 : 0));
            eventJsonBuilderNewBuilder.addValuePair("is_landscape_status", param.LJIJJ());
            eventJsonBuilderNewBuilder.addValuePair("from_page", param.LJIIJ());
            VideoCommentPageParam videoCommentPageParam6 = param.LJII;
            if (videoCommentPageParam6 != null) {
                orientationMode = videoCommentPageParam6.getOrientationMode();
            } else {
                orientationMode = 0;
            }
            Integer numValueOf4 = Integer.valueOf(orientationMode);
            if (numValueOf4 != null && numValueOf4.intValue() == 1) {
                eventJsonBuilderNewBuilder.addValuePair("is_landscape_status", (Integer) 1);
            }
            int i2 = param.LJIJ;
            if (i2 != -1) {
                eventJsonBuilderNewBuilder.addValuePair("at_cnt", Integer.valueOf(i2));
            }
            MobClickHelper.onEvent(AppContextManager.INSTANCE.getApplicationContext(), "post_reply_comment", strLJIIL, awemeLIZIZ.getAid(), 0L, eventJsonBuilderNewBuilder.build());
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(C1027220cjF.LIZIZ().getCommerceEventParams(awemeLIZIZ));
            eventMapBuilderNewBuilder.appendParam("reply_uid", uid);
            eventMapBuilderNewBuilder.appendParam("reply_comment_id", cid);
            if (awemeLIZIZ.getAwemeType() == 2) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_photo", i);
            eventMapBuilderNewBuilder.appendParam("enter_method", param.LJJLIIIJILLIZJL);
            eventMapBuilderNewBuilder.appendParam("enter_from", strLJIIL);
            eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZIZ.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", awemeLIZIZ.getAuthorUid());
            User user2 = comment2.getUser();
            if (user2 == null) {
                objValueOf = "";
            } else {
                objValueOf = Integer.valueOf(user2.getFollowStatus());
            }
            eventMapBuilderNewBuilder.appendParam("relation_tag", objValueOf);
            boolean zLIZIZ = C1DCZ.LIZIZ.LIZ().LIZIZ("POST_REPLY_COMMENT", uid);
            String str5 = ProfileManager.VERSION;
            if (!zLIZIZ) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_friend", str);
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            C21633819en.LIZ(eventMapBuilderNewBuilder, appMonitor.getCurrentActivity());
            String fromGroupId = param.LJJLIIIJJIZ;
            if (fromGroupId == null) {
                VideoCommentPageParam videoCommentPageParam7 = param.LJII;
                if (videoCommentPageParam7 != null) {
                    fromGroupId = videoCommentPageParam7.getFromGroupId();
                } else {
                    fromGroupId = null;
                }
            }
            eventMapBuilderNewBuilder.appendParam("from_group_id", fromGroupId);
            eventMapBuilderNewBuilder.appendParam("is_retry", param.LJJLIIIIJ ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("is_landscape_first", Intrinsics.areEqual(param.LJIJI(), bool) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("is_landscape_status", param.LJIJJ());
            eventMapBuilderNewBuilder.appendParam("from_page", param.LJIIJ());
            String aid = awemeLIZIZ.getAid();
            VideoCommentPageParam videoCommentPageParam8 = param.LJII;
            if (videoCommentPageParam8 != null) {
                pageType = videoCommentPageParam8.getPageType();
            } else {
                pageType = 0;
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", C14KB.LIZIZ(Integer.valueOf(pageType), aid));
            eventMapBuilderNewBuilder.appendParam("is_ecom_video", Intrinsics.areEqual(awemeLIZIZ.isEcomVideo(), bool) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("is_ecom_live", Intrinsics.areEqual(awemeLIZIZ.isEcomLive(), bool) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("ecom_json_str", awemeLIZIZ.getEcomJsonStr());
            eventMapBuilderNewBuilder.appendParam("ecom_pitaya_json_str", AwemeRawAdExtensions.LIZ(awemeLIZIZ));
            eventMapBuilderNewBuilder.appendParam("aweme_type", awemeLIZIZ.getAwemeType());
            if (!awemeLIZIZ.isStory()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_story", str2);
            if (!C21629519e6.LJJL(awemeLIZIZ)) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_new_story", str3);
            Object obj = awemeLIZIZ.categoryDa;
            if (obj == null) {
                obj = "";
            }
            eventMapBuilderNewBuilder.appendParam("category_da", obj);
            Long l = param.LJJIJ;
            if (l != null) {
                string = l.toString();
            } else {
                string = null;
            }
            eventMapBuilderNewBuilder.appendParam("emoji_id", string);
            eventMapBuilderNewBuilder.appendParam("emoji_from", param.LJJJJZ);
            eventMapBuilderNewBuilder.appendParam("comment_category", param.LJJLI);
            if (!param.LJJJLIIL) {
                str5 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_pure_sticker", str5);
            VideoCommentPageParam videoCommentPageParam9 = param.LJII;
            if (videoCommentPageParam9 != null) {
                orientationMode2 = videoCommentPageParam9.getOrientationMode();
            } else {
                orientationMode2 = 0;
            }
            Integer numValueOf5 = Integer.valueOf(orientationMode2);
            if (numValueOf5 != null && numValueOf5.intValue() == 1) {
                eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
            }
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(param.LJIILIIL())) {
                eventMapBuilderNewBuilder.appendParam("previous_page", param.LJIILIIL());
            }
            if (C21629519e6.LJJJIL(awemeLIZIZ)) {
                eventMapBuilderNewBuilder.appendParam(FamiliarFeedService.INSTANCE.getFamiliarFeedStaticsService().LJFF(awemeLIZIZ));
            }
            Activity currentActivity2 = appMonitor.getCurrentActivity();
            if (currentActivity2 != null) {
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
                InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(currentActivity2, strLJIIL, awemeLIZIZ.getAid());
                c1067490dmC.getClass();
                C1068800doJ.LJFF(eventMapBuilderNewBuilder, C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ), CollectionsKt__CollectionsKt.emptyList());
            }
            eventMapBuilderNewBuilder.appendParam("at_cnt", param.LJIJ);
            for (Map.Entry entry : ((LinkedHashMap) param.LJJZ).entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
            if (Intrinsics.areEqual(strLJIIL, "homepage_learn") && (videoCommentPageParam2 = param.LJII) != null && (mobExtra = videoCommentPageParam2.getMobExtra()) != null) {
                for (Map.Entry<String, Object> entry2 : mobExtra.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
                }
            }
            SimplePromotion promotion = awemeLIZIZ.getPromotion();
            if ((promotion instanceof SimplePromotion) && promotion != null && (priceTrackerParam = promotion.getPriceTrackerParam()) != null) {
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) priceTrackerParam);
            }
            for (Map.Entry entry3 : ((LinkedHashMap) C2379609Dz.LJ(awemeLIZIZ)).entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry3.getKey(), (String) entry3.getValue());
            }
            INearbyVideoMobHelper iNearbyVideoMobHelperLJIJJLI = C2401111IsM.LIZIZ.LJIJJLI();
            if (strLJIIL == null) {
                str4 = "";
            } else {
                str4 = strLJIIL;
            }
            iNearbyVideoMobHelperLJIJJLI.LIZIZ(awemeLIZIZ, str4, "post_reply_comment", new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 25));
            SchoolService schoolService = SchoolService.INSTANCE;
            Aweme awemeLIZIZ2 = param.LIZIZ();
            C2025607pr c2025607pr = new C2025607pr();
            c2025607pr.LIZ = param.LJFF();
            schoolService.LJ(awemeLIZIZ2, new C2025707ps(c2025607pr), new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 26));
            ITrackContext[] iTrackContextArr = new ITrackContext[2];
            if (strLJIIL == null) {
                strLJIIL = "";
            }
            iTrackContextArr[0] = new C03CW(awemeLIZIZ, strLJIIL);
            iTrackContextArr[1] = new C1054400dR5(param);
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) iTrackContextArr);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1053230dPC.LIZ("post_reply_comment", mapBuilder, listListOf);
        }
        Aweme awemeLIZIZ3 = param.LIZIZ();
        if (awemeLIZIZ3 != null && awemeLIZIZ3.isAd()) {
            Aweme awemeLIZIZ4 = param.LIZIZ();
            if (awemeLIZIZ4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ4)) != null) {
                creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            param.LJLI = creativeIdStr;
        }
        Comment comment3 = param.LJI;
        if (comment3 == null || (labelText = comment3.getLabelText()) == null || labelText.length() == 0) {
            strValueOf = "";
        } else {
            Comment comment4 = param.LJI;
            if (comment4 != null) {
                numValueOf2 = Integer.valueOf(comment4.getLabelType());
            } else {
                numValueOf2 = null;
            }
            strValueOf = String.valueOf(numValueOf2);
        }
        param.LJIILL = strValueOf;
        Comment comment5 = param.LJI;
        if (comment5 != null && comment5.getRelationLabel() != null) {
            Comment comment6 = param.LJI;
            if (comment6 != null && (relationLabel = comment6.getRelationLabel()) != null) {
                numValueOf = Integer.valueOf(relationLabel.getType());
            } else {
                numValueOf = null;
            }
            strValueOf2 = String.valueOf(numValueOf);
        }
        param.LJIILLIIL = strValueOf2;
        String tabName = param.LJJLIIIJLJLI;
        if (((tabName == null && ((videoCommentPageParam = param.LJII) == null || (tabName = videoCommentPageParam.getTabName()) == null)) || tabName.length() == 0) && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
            C1994307ko.b.getClass();
            param.setTabName(C562730LvQ.LIZ(currentActivity).getTabName());
        }
        LJIIIZ(param);
    }
}
