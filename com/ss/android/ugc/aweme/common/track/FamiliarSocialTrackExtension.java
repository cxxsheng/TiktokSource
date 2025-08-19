package com.ss.android.ugc.aweme.common.track;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.C1054400dR5;
import X.C1054420dR7;
import X.C1054740dRd;
import X.C1056340dUD;
import X.C1068800doJ;
import X.C10W6;
import X.C1656390t62;
import X.C16EO;
import X.C1DCZ;
import X.C1ISK;
import X.C2025607pr;
import X.C2025707ps;
import X.C21629519e6;
import X.C2253641D2p;
import X.C404380Fmb;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Triple;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FamiliarSocialTrackExtension extends C032S {
    public static volatile FamiliarSocialTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time", "video_pause", "comment_at_when_publish", "like", "like_cancel", "favourite_video", "cancel_favourite_video", "enter_personal_detail", "click_comment_button", "like_comment", "post_reply_comment", "post_comment"});

    public static FamiliarSocialTrackExtension LJIILL() {
        if (LIZIZ == null) {
            synchronized (FamiliarSocialTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FamiliarSocialTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    public static void LJIIIIZZ(C03B7 c03b7, Aweme aweme) {
        User author;
        if (aweme != null) {
            author = aweme.getAuthor();
        } else {
            author = null;
        }
        LJIIIZ(c03b7, author);
    }

    public static void LJFF(C03B7 c03b7, Aweme aweme) {
        String str;
        if (aweme.isFamiliar()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1068800doJ.LIZ(c03b7, "is_familiar", str, InterfaceC1992507kW.LIZ);
    }

    public static void LJI(C03B7 c03b7, String str) {
        String str2;
        if (C1DCZ.LIZIZ.LIZ().LIZIZ("MateTrackExtension", str)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        C1068800doJ.LIZ(c03b7, "is_friend", str2, InterfaceC1992507kW.LIZ);
    }

    public static void LJIIIZ(C03B7 c03b7, User user) {
        if (user == null) {
            return;
        }
        C1068800doJ.LIZ(c03b7, "is_real_relation", C404380Fmb.LJFF(C1DCZ.LIZIZ.LIZ().LIZJ(user, "FamiliarSocialTrackExtension")), InterfaceC1992507kW.LIZ);
    }

    public static void LJIIJ(C03B7 c03b7, String str) {
        if (str == null) {
            return;
        }
        C1068800doJ.LIZ(c03b7, "is_real_relation", C404380Fmb.LJFF(C1DCZ.LIZIZ.LIZ().LJ("FamiliarSocialTrackExtension", str)), InterfaceC1992507kW.LIZ);
    }

    public static void LJIIJJI(C03B7 c03b7, Aweme aweme) {
        String str;
        if (aweme.isStrangerStory == 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1068800doJ.LIZ(c03b7, "is_stranger_story", str, InterfaceC1992507kW.LIZ);
    }

    public static void LJIIL(C03B7 c03b7, Aweme aweme) {
        if (aweme.getStatus() != null) {
            C1068800doJ.LIZ(c03b7, "is_video_close_friend_visible", String.valueOf(C1ISK.LIZIZ.LJIIIIZZ(aweme) ? 1 : 0), InterfaceC1992507kW.LIZ);
        }
    }

    public static void LJIILJJIL(C03B7 c03b7, Aweme aweme) {
        String str;
        FriendRecommendInfoStruct friendRecommendInfoStruct = aweme.friendRecommendInfo;
        if (friendRecommendInfoStruct != null && (str = friendRecommendInfoStruct.recommendUserAppList) != null && str.length() > 0) {
            C1068800doJ.LIZ(c03b7, "recommend_user_app_list", str, InterfaceC1992507kW.LIZ);
        }
    }

    public static void LJIILIIL(C03B7 c03b7, FeedParam feedParam) {
        if (feedParam != null && feedParam.getIsInMentionFeed()) {
            String mentionPlayMethod = feedParam.getMentionPlayMethod();
            if (mentionPlayMethod == null) {
                mentionPlayMethod = "";
            }
            String accountType = feedParam.getAccountType();
            Intrinsics.checkNotNullExpressionValue(accountType, "getAccountType(...)");
            if (!TextUtils.isEmpty(mentionPlayMethod)) {
                C1068800doJ.LIZ(c03b7, "mention_play_method", mentionPlayMethod, InterfaceC1992507kW.LIZ);
            }
            C1068800doJ.LIZ(c03b7, "account_type", accountType, InterfaceC1992507kW.LIZ);
        }
    }

    public static void LJII(C03B7 c03b7, Aweme aweme, String str) {
        if (!TextUtils.equals("homepage_familiar", str)) {
            return;
        }
        C1068800doJ.LIZ(c03b7, "is_from_familiar_cache", String.valueOf(aweme.isFromFamiliarCache()), InterfaceC1992507kW.LIZ);
    }

    public static void LJ(C03B7 c03b7, Aweme aweme, String str) {
        Map<String, String> mapLJII = RelationService.INSTANCE.feedService().LJII(aweme, str);
        if (mapLJII != null) {
            for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                C1068800doJ.LIZ(c03b7, entry.getKey(), entry.getValue(), InterfaceC1992507kW.LIZ);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.C032S
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        User user;
        PublishMobParam publishMobParam;
        Comment comment;
        Comment comment2;
        PublishMobParam publishMobParam2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        String str = null;
        awemeLIZIZ = null;
        Aweme awemeLIZIZ = null;
        user = null;
        User user2 = null;
        String str2 = null;
        String uid = null;
        switch (eventName.hashCode()) {
            case -1642623552:
                if (eventName.equals("post_comment")) {
                    C1054400dR5 c1054400dR5 = (C1054400dR5) contextGetter.get(C1054400dR5.class);
                    if (c1054400dR5 != null && (publishMobParam2 = c1054400dR5.LIZ) != null) {
                        awemeLIZIZ = publishMobParam2.LIZIZ();
                    }
                    LJIIIIZZ(params, awemeLIZIZ);
                    break;
                }
                break;
            case -1348026953:
                if (eventName.equals("like_comment")) {
                    C1054740dRd c1054740dRd = (C1054740dRd) contextGetter.get(C1054740dRd.class);
                    if (c1054740dRd != null && (comment2 = c1054740dRd.LIZIZ) != null) {
                        user2 = comment2.getUser();
                    }
                    LJIIIZ(params, user2);
                    break;
                }
                break;
            case -795864119:
                if (eventName.equals("enter_personal_detail")) {
                    C1056340dUD c1056340dUD = (C1056340dUD) contextGetter.get(C1056340dUD.class);
                    if (c1056340dUD != null) {
                        str2 = c1056340dUD.LIZ;
                    }
                    LJIIJ(params, str2);
                    break;
                }
                break;
            case 583135403:
                if (eventName.equals("post_reply_comment")) {
                    C1054400dR5 c1054400dR52 = (C1054400dR5) contextGetter.get(C1054400dR5.class);
                    if (c1054400dR52 != null && (publishMobParam = c1054400dR52.LIZ) != null && (comment = publishMobParam.LJI) != null) {
                        user = comment.getUser();
                    } else {
                        user = null;
                    }
                    LJIIIZ(params, user);
                    if (user != null) {
                        uid = user.getUid();
                    }
                    LJI(params, uid);
                    break;
                }
                break;
            case 1809630134:
                if (eventName.equals("comment_at_when_publish")) {
                    C1054420dR7 c1054420dR7 = (C1054420dR7) contextGetter.get(C1054420dR7.class);
                    if (c1054420dR7 != null) {
                        str = c1054420dR7.LIZ;
                    }
                    LJIIJ(params, str);
                    break;
                }
                break;
        }
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        FeedParam feedParamLJJ;
        String uid;
        String str2;
        Fragment fragment;
        FragmentActivity activity;
        float fFloatValue;
        Float third;
        String string;
        Integer numValueOf;
        String string2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        int iHashCode = eventName.hashCode();
        String str3 = "follow";
        String str4 = ProfileManager.VERSION;
        int length = 0;
        switch (iHashCode) {
            case -1877516040:
                if (!eventName.equals("play_time")) {
                    return;
                }
                LJIIIIZZ(params, aweme);
                LJIIJJI(params, aweme);
                LJFF(params, aweme);
                C1068800doJ.LIZ(params, "is_from_familiar_landing", FamiliarTabService.INSTANCE.getLandingService().getLandingFamiliarTypeForPitaya(), InterfaceC1992507kW.LIZ);
                LJ(params, aweme, str);
                LJII(params, aweme, str);
                return;
            case -1642623552:
                if (!eventName.equals("post_comment")) {
                    return;
                }
                LJIILJJIL(params, aweme);
                LJII(params, aweme, str);
                return;
            case -1617968008:
                if (!eventName.equals("video_play")) {
                    return;
                }
                LJIIIIZZ(params, aweme);
                LJIIJJI(params, aweme);
                LJFF(params, aweme);
                LJ(params, aweme, str);
                C1068800doJ.LIZ(params, "category_da", String.valueOf(aweme.categoryDa), InterfaceC1992507kW.LIZ);
                if (!aweme.isStory()) {
                    str4 = "0";
                }
                C1068800doJ.LIZ(params, "is_story", str4, InterfaceC1992507kW.LIZ);
                if (aweme.pushPermissionButton != null) {
                    length = 1;
                }
                C1068800doJ.LIZ(params, "out_app_notify_guide", String.valueOf(length), InterfaceC1992507kW.LIZ);
                if (C1ISK.LIZIZ.LJIILLIIL(aweme)) {
                    C1068800doJ.LIZ(params, "moment_type", C21629519e6.LJI(aweme), InterfaceC1992507kW.LIZ);
                    User author = aweme.getAuthor();
                    if (author != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("");
                        sb.append(author.getFollowStatus());
                        C1068800doJ.LIZ(params, "relation_tag", StringBuilderCache.release(sb), InterfaceC1992507kW.LIZ);
                    }
                    if (aweme.original == 0) {
                        str2 = "upload";
                    } else {
                        str2 = "shoot";
                    }
                    C1068800doJ.LIZ(params, "content_source", str2, InterfaceC1992507kW.LIZ);
                }
                LJIIL(params, aweme);
                C1068800doJ.LIZ(params, "video_visible_status", PrivacyPermissionService.LIZIZ.LIZLLL(aweme), InterfaceC1992507kW.LIZ);
                SchoolService schoolService = SchoolService.INSTANCE;
                C2025607pr c2025607pr = new C2025607pr();
                c2025607pr.LIZIZ = str;
                schoolService.LJ(aweme, new C2025707ps(c2025607pr), new ALambdaS938S0100000_1(params, 4));
                if (feedParamLJJ != null) {
                    if (!TextUtils.isEmpty(feedParamLJJ.getToUserId())) {
                        C1068800doJ.LIZ(params, "to_user_id", feedParamLJJ.getToUserId(), InterfaceC1992507kW.LIZ);
                    }
                    LJIILIIL(params, feedParamLJJ);
                    if (C16EO.LJJIL(str)) {
                        if (!C10W6.LJIIL(aweme)) {
                            str3 = "unfollow";
                        }
                        C1068800doJ.LIZ(params, "relation_type", str3, InterfaceC1992507kW.LIZ);
                        C1068800doJ.LIZ(params, "video_type", C16EO.LJIIL(aweme), InterfaceC1992507kW.LIZ);
                        C1068800doJ.LIZ(params, "rec_uid", C16EO.LJIIJJI(aweme), InterfaceC1992507kW.LIZ);
                        C1068800doJ.LIZ(params, "history_or_rec", String.valueOf(C16EO.LJJIJLIJ(aweme)), InterfaceC1992507kW.LIZ);
                        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
                        int currentAwemeUnreadType = familiarTabService.getCurrentAwemeUnreadType(aweme);
                        if (currentAwemeUnreadType != -1) {
                            C1068800doJ.LIZ(params, "is_from_familiar_old_unread", String.valueOf(currentAwemeUnreadType), InterfaceC1992507kW.LIZ);
                        }
                        int familiarVideoPlayType = familiarTabService.getFamiliarVideoPlayType(str);
                        if (familiarVideoPlayType == 1) {
                            C1068800doJ.LIZ(params, "is_cold_launch_familiar_first_play", String.valueOf(familiarVideoPlayType), InterfaceC1992507kW.LIZ);
                        }
                    }
                }
                LJIILJJIL(params, aweme);
                return;
            case -1330248535:
                if (!eventName.equals("click_comment_button")) {
                    return;
                }
                LJIIIIZZ(params, aweme);
                LJII(params, aweme, str);
                return;
            case -405326491:
                if (!eventName.equals("favourite_video")) {
                    return;
                }
                break;
            case -17674694:
                if (!eventName.equals("video_play_finish")) {
                    return;
                }
                VideoItemParams videoItemParams2 = feedViewHolder.getVideoItemParams();
                if (videoItemParams2 != null && (fragment = videoItemParams2.fragment) != null && (activity = fragment.getActivity()) != null) {
                    Triple<String, String, Float> value = ((C1656390t62) ViewModelProviders.of(activity).get(C1656390t62.class)).a.getValue();
                    if (value != null && (third = value.getThird()) != null) {
                        fFloatValue = third.floatValue();
                    } else {
                        fFloatValue = 1.0f;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(fFloatValue);
                    sb2.append("");
                    C1068800doJ.LIZ(params, "speed_mode", StringBuilderCache.release(sb2), InterfaceC1992507kW.LIZ);
                }
                LJIIIIZZ(params, aweme);
                LJIIJJI(params, aweme);
                LJFF(params, aweme);
                C1068800doJ.LIZ(params, "is_from_familiar_landing", FamiliarTabService.INSTANCE.getLandingService().getLandingFamiliarTypeForPitaya(), InterfaceC1992507kW.LIZ);
                LJ(params, aweme, str);
                LJIILIIL(params, feedParamLJJ);
                LJIIL(params, aweme);
                C1068800doJ.LIZ(params, "video_visible_status", PrivacyPermissionService.LIZIZ.LIZLLL(aweme), InterfaceC1992507kW.LIZ);
                SchoolService schoolService2 = SchoolService.INSTANCE;
                C2025607pr c2025607pr2 = new C2025607pr();
                c2025607pr2.LIZIZ = str;
                schoolService2.LJ(aweme, new C2025707ps(c2025607pr2), new ALambdaS938S0100000_1(params, 4));
                LJIILJJIL(params, aweme);
                LJII(params, aweme, str);
                return;
            case 3321751:
                if (!eventName.equals("like")) {
                    return;
                }
                C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
                if (c2253641D2p.LJJJJJ(aweme)) {
                    C1068800doJ.LIZ(params, "friend_user_id", c2253641D2p.LJIIIZ(aweme, true), InterfaceC1992507kW.LIZ);
                }
                LJIIIIZZ(params, aweme);
                LJIIJJI(params, aweme);
                C1068800doJ.LIZ(params, "moment_type", C21629519e6.LJI(aweme), InterfaceC1992507kW.LIZ);
                LJFF(params, aweme);
                if (aweme.getAwemeType() == 122) {
                    AwemeStatistics statistics = aweme.getStatistics();
                    if (statistics != null) {
                        string = Long.valueOf(statistics.getDiggCount()).toString();
                    } else {
                        string = null;
                    }
                    C1068800doJ.LIZ(params, "like_cnt", string, InterfaceC1992507kW.LIZ);
                }
                LJIIL(params, aweme);
                C1068800doJ.LIZ(params, "video_visible_status", PrivacyPermissionService.LIZIZ.LIZLLL(aweme), InterfaceC1992507kW.LIZ);
                LJIILIIL(params, feedParamLJJ);
                if (aweme.getAuthorUid() != null) {
                    if (!AccountProxyService.userService().isMe(aweme.getAuthorUid())) {
                        str4 = "0";
                    }
                    C1068800doJ.LIZ(params, "is_author", str4, InterfaceC1992507kW.LIZ);
                }
                if (!C10W6.LJIIL(aweme)) {
                    str3 = "unfollow";
                }
                C1068800doJ.LIZ(params, "relation_type", str3, InterfaceC1992507kW.LIZ);
                C1068800doJ.LIZ(params, "video_type", C16EO.LJIIL(aweme), InterfaceC1992507kW.LIZ);
                C1068800doJ.LIZ(params, "rec_uid", C16EO.LJIIJJI(aweme), InterfaceC1992507kW.LIZ);
                C1068800doJ.LIZ(params, "history_or_rec", String.valueOf(C16EO.LJJIJLIJ(aweme)), InterfaceC1992507kW.LIZ);
                LJIILJJIL(params, aweme);
                LJII(params, aweme, str);
                return;
            case 239764896:
                if (!eventName.equals("cancel_favourite_video")) {
                    return;
                }
                break;
            case 1190532130:
                if (!eventName.equals("like_cancel")) {
                    return;
                }
                LJFF(params, aweme);
                LJIIIIZZ(params, aweme);
                LJIIJJI(params, aweme);
                LJII(params, aweme, str);
                return;
            case 1382290738:
                if (!eventName.equals("video_pause") || !C21629519e6.LJJJIL(aweme)) {
                    return;
                }
                if (!TextUtils.isEmpty(aweme.getDesc())) {
                    String desc = aweme.getDesc();
                    if (desc != null) {
                        length = desc.length();
                        numValueOf = Integer.valueOf(length);
                    } else {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = Integer.valueOf(length);
                }
                List<ImageUrlStruct> list = aweme.images;
                if (list != null) {
                    string2 = Integer.valueOf(list.size()).toString();
                } else {
                    string2 = null;
                }
                C1068800doJ.LIZ(params, "pic_cnt", string2, InterfaceC1992507kW.LIZ);
                C1068800doJ.LIZ(params, "text_length", String.valueOf(numValueOf), InterfaceC1992507kW.LIZ);
                return;
            default:
                return;
        }
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            uid = author2.getUid();
        } else {
            uid = null;
        }
        LJI(params, uid);
        LJIIIIZZ(params, aweme);
        LJIIJJI(params, aweme);
        LJII(params, aweme, str);
    }
}
