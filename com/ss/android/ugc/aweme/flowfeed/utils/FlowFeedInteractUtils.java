package com.ss.android.ugc.aweme.flowfeed.utils;

import X.AbstractC922680a0d;
import X.C16EO;
import X.C1975207hj;
import X.C1B0H;
import X.C20862116dc;
import X.C2249061Cth;
import X.C620150ODy;
import X.C877450YNo;
import X.C923160a1P;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class FlowFeedInteractUtils {
    public static final FlowFeedInteractUtils LIZ = new FlowFeedInteractUtils();

    public static boolean LIZ(Aweme aweme, String str) {
        if (aweme != null && aweme.getAuthor() != null) {
            User author = aweme.getAuthor();
            Intrinsics.checkNotNull(author);
            if (author.getFollowStatus() == 0 && Intrinsics.areEqual("homepage_follow", str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme, User user, FragmentActivity fragmentActivity, String str) {
        if (aweme == null) {
            return false;
        }
        String str2 = "general_search";
        if (C877450YNo.LJIIIZ(user)) {
            if (TextUtils.equals(str, "challenge")) {
                str2 = "challenge";
            } else if (!TextUtils.equals(str, "general_search")) {
                str2 = "homepage_follow";
            }
            if (fragmentActivity == null || user == null) {
                return false;
            }
            C923160a1P c923160a1P = new C923160a1P(fragmentActivity, user);
            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
            abstractC922680a0d.LJ = str2;
            abstractC922680a0d.LJFF = "video_head";
            LiveOuterService.LLLLLLIL().LJJLIL();
            C620150ODy.LIZ.LIZJ(c923160a1P);
            return true;
        }
        if (user == null || TextUtils.isEmpty(user.getUid())) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://user/profile/");
        sb.append(user.getUid());
        C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
        c1b0h.LIZIZ("enter_from", str);
        c1b0h.LIZIZ("sec_user_id", user.getSecUid());
        c1b0h.LIZIZ("enter_from_request_id", aweme.getRequestId());
        if (LIZ(aweme, str)) {
            c1b0h.LIZIZ("extra_previous_page_position", "content_card_button");
        } else {
            c1b0h.LIZIZ("extra_previous_page_position", "main_head");
        }
        if (C1975207hj.LIZ(aweme) && TextUtils.equals(str, "general_search")) {
            c1b0h.LIZIZ("source_aid", aweme.getAid());
        }
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJI(fragmentActivity, c1b0h.LIZJ());
        return true;
    }

    public static boolean LIZJ(Aweme aweme, User user, FragmentActivity fragmentActivity, String str) {
        String requestId;
        if (user != null && !TextUtils.isEmpty(user.getUid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://user/profile/");
            sb.append(user.getUid());
            C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
            c1b0h.LIZIZ("enter_from", str);
            c1b0h.LIZIZ("sec_user_id", user.getSecUid());
            if (LIZ(aweme, str)) {
                c1b0h.LIZIZ("extra_previous_page_position", "content_card_button");
            } else {
                c1b0h.LIZIZ("extra_previous_page_position", "main_head");
            }
            if (aweme != null && !TextUtils.isEmpty(aweme.getRequestId())) {
                requestId = aweme.getRequestId();
            } else if (!TextUtils.isEmpty(user.getRequestId())) {
                requestId = user.getRequestId();
            } else {
                requestId = "";
            }
            c1b0h.LIZIZ("enter_from_request_id", requestId);
            if (C1975207hj.LIZ(aweme) && TextUtils.equals(str, "general_search")) {
                Intrinsics.checkNotNull(aweme);
                c1b0h.LIZIZ("source_aid", aweme.getAid());
            }
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJI(fragmentActivity, c1b0h.LIZJ());
            return true;
        }
        return false;
    }

    public final void onCommentAvatarClick(Aweme aweme, String uid, String str, Activity activity, String str2, String str3, int i, Comment comment, Map<String, String> map) {
        String uid2;
        User author;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!TextUtils.isEmpty(uid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://user/profile/");
            sb.append(uid);
            C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                uid2 = author.getUid();
            } else {
                uid2 = null;
            }
            c1b0h.LIZIZ("commment_from_aweme_author_uid", uid2);
            c1b0h.LIZIZ("enter_from", str2);
            c1b0h.LIZIZ("sec_user_id", str);
            if (C16EO.LJJJJ(str2)) {
                c1b0h.LIZIZ("event_map_json", ProfileMobEvent.LIZIZ(aweme, str2));
            }
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJI(activity, c1b0h.LIZJ());
            FollowStatisticsServiceImpl.LJJI().LJIJI(new C20862116dc(aweme, uid, str2, str3, i, comment, map));
            FollowStatisticsServiceImpl.LJJI().LJII(aweme, str2);
        }
    }
}
