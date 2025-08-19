package com.ss.android.ugc.aweme.mate.track;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.C03CW;
import X.C1052020dNF;
import X.C1054740dRd;
import X.C1056060dTl;
import X.C1056340dUD;
import X.C1068800doJ;
import X.C1DCZ;
import X.InterfaceC19380410lD;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MateTrackExtension extends C032S {
    public static volatile MateTrackExtension LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like", "like_cancel", "video_play", "video_play_finish", "play_time", "post_comment"});
    public final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like_comment", "click_comment_button", "enter_personal_detail"});

    public static MateTrackExtension LJ() {
        if (LIZJ == null) {
            synchronized (MateTrackExtension.class) {
                if (LIZJ == null) {
                    LIZJ = new MateTrackExtension();
                }
            }
        }
        return LIZJ;
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!this.LIZ.contains(eventName) && !this.LIZIZ.contains(eventName)) {
            return false;
        }
        return true;
    }

    @Override // X.C032S
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        Aweme aweme;
        C1056060dTl c1056060dTl;
        CommentRoot<?> commentRoot;
        Aweme awemeLIZIZ;
        String str;
        String str2;
        C1056340dUD c1056340dUD;
        String str3;
        User user;
        String str4;
        Comment comment;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        boolean zAreEqual = Intrinsics.areEqual(eventName, "like_comment");
        String authorUid = null;
        String str5 = ProfileManager.VERSION;
        if (zAreEqual) {
            C1054740dRd c1054740dRd = (C1054740dRd) contextGetter.get(C1054740dRd.class);
            InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
            if (c1054740dRd != null && (comment = c1054740dRd.LIZIZ) != null) {
                user = comment.getUser();
            } else {
                user = null;
            }
            if (!interfaceC19380410lDLIZ.LJI(user, "MateTrackExtension")) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            C1068800doJ.LIZ(params, "is_friend", str4, InterfaceC1992507kW.LIZ);
        }
        if (Intrinsics.areEqual(eventName, "enter_personal_detail") && (c1056340dUD = (C1056340dUD) contextGetter.get(C1056340dUD.class)) != null) {
            if (!C1DCZ.LIZIZ.LIZ().LIZIZ("MateTrackExtension", c1056340dUD.LIZ)) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            C1068800doJ.LIZ(params, "is_friend", str3, InterfaceC1992507kW.LIZ);
        }
        if (Intrinsics.areEqual(eventName, "click_comment_button") && (c1056060dTl = (C1056060dTl) contextGetter.get(C1056060dTl.class)) != null && (commentRoot = c1056060dTl.LIZ) != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
            if (!C1DCZ.LIZIZ.LIZ().LIZIZ("MateTrackExtension", awemeLIZIZ.getAuthorUid())) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            C1068800doJ.LIZ(params, "is_friend", str, InterfaceC1992507kW.LIZ);
            if (!awemeLIZIZ.isFamiliar()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            C1068800doJ.LIZ(params, "is_familiar", str2, InterfaceC1992507kW.LIZ);
        }
        C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
        if (this.LIZ.contains(eventName)) {
            if (c03cw != null) {
                aweme = c03cw.LIZ;
            } else {
                aweme = null;
            }
            InterfaceC19380410lD interfaceC19380410lDLIZ2 = C1DCZ.LIZIZ.LIZ();
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            }
            if (!interfaceC19380410lDLIZ2.LIZIZ("MateTrackExtension", authorUid)) {
                str5 = "0";
            }
            C1068800doJ.LIZ(params, "is_friend", str5, InterfaceC1992507kW.LIZ);
        }
    }
}
