package com.ss.android.ugc.aweme.socialnotice.view.transmit.general;

import X.C1066020djp;
import X.C2240671CgA;
import X.C2242301Cin;
import X.C2242381Civ;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService;
import com.ss.android.ugc.aweme.interaction.mention.feed.service.MentionFeedServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CompatTipStruct;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS165S0400000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InteractiveGeneralAtTransmit extends C2242381Civ {
    @Override // X.C2242381Civ
    public final void LJ(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        LJIILJJIL(notice, (FragmentActivity) activity, new ALambdaS165S0400000_48(this, notice, activity, iNoticeMobParams, 0));
    }

    @Override // X.C2242381Civ
    public final void LJI(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        LJIILJJIL(notice, (FragmentActivity) activity, new ALambdaS165S0400000_48(this, notice, activity, iNoticeMobParams, 1));
    }

    public static void LJIILJJIL(BaseNotice notice, FragmentActivity fragmentActivity, Function0 function0) {
        String toastText;
        boolean z;
        Aweme aweme;
        String queryParameter;
        CommentNotice commentNoticeLJIIIZ;
        String strLJIIIIZZ;
        Uri uri;
        CommentNotice commentNoticeLJIIIZ2;
        Comment comment;
        User user;
        C2242301Cin c2242301Cin;
        String strLJIIIIZZ2;
        String strLJIIIIZZ3;
        Intrinsics.checkNotNullParameter(notice, "notice");
        CompatTipStruct compatTipStruct = notice.compatTipStruct;
        String aid = null;
        if (compatTipStruct != null) {
            toastText = compatTipStruct.getToastText();
        } else {
            toastText = null;
        }
        CompatTipStruct compatTipStruct2 = notice.compatTipStruct;
        int commentUnvisible = 0;
        if (compatTipStruct2 != null && compatTipStruct2.getShowCompatTip() && StringExtKt.isNotNullOrEmpty(toastText) && fragmentActivity != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, toastText, null, null, 0, false, null, false, 252, null);
            return;
        }
        C2242301Cin c2242301Cin2 = notice.interactiveGeneralNoticeStruct;
        if (c2242301Cin2 != null && (strLJIIIIZZ3 = c2242301Cin2.LJIIIIZZ()) != null && Intrinsics.areEqual(Uri.parse(strLJIIIIZZ3).getQueryParameter("is_mention_aweme_channel"), ProfileManager.VERSION) && !TextUtils.isEmpty(C2240671CgA.LIZ(notice))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (fragmentActivity != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("from_notification", true);
                AtMe atMe = notice.getAtMe();
                if (atMe == null || (user = atMe.getUser()) == null) {
                    C2242301Cin c2242301Cin3 = notice.interactiveGeneralNoticeStruct;
                    if (c2242301Cin3 != null) {
                        user = c2242301Cin3.getUser();
                    } else {
                        user = null;
                    }
                }
                String strLIZ = C2240671CgA.LIZ(notice);
                AtMe atMe2 = notice.getAtMe();
                String str = "";
                if ((atMe2 == null || (strLJIIIIZZ2 = atMe2.getSchemaUrl()) == null) && ((c2242301Cin = notice.interactiveGeneralNoticeStruct) == null || (strLJIIIIZZ2 = c2242301Cin.LJIIIIZZ()) == null)) {
                    strLJIIIIZZ2 = "";
                }
                String queryParameter2 = Uri.parse(strLJIIIIZZ2).getQueryParameter("cid");
                if (user != null && !TextUtils.isEmpty(strLIZ)) {
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        IMentionFeedService iMentionFeedServiceLIZ = MentionFeedServiceImpl.LIZ();
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        if (queryParameter2 != null) {
                            str = queryParameter2;
                        }
                        iMentionFeedServiceLIZ.LJII(fragmentActivity, bundle, strLIZ, user, str);
                    } else {
                        IMentionFeedService iMentionFeedServiceLIZ2 = MentionFeedServiceImpl.LIZ();
                        if (strLIZ != null) {
                            str = strLIZ;
                        }
                        iMentionFeedServiceLIZ2.LJFF(fragmentActivity, bundle, str, user, 1);
                    }
                } else {
                    MentionFeedServiceImpl.LIZ().LJ(fragmentActivity, bundle);
                }
            }
        } else {
            function0.invoke();
        }
        C2242301Cin c2242301Cin4 = notice.interactiveGeneralNoticeStruct;
        if (c2242301Cin4 != null) {
            aweme = c2242301Cin4.getAweme();
        } else {
            aweme = null;
        }
        C2242301Cin c2242301Cin5 = notice.interactiveGeneralNoticeStruct;
        if (c2242301Cin5 != null && (commentNoticeLJIIIZ2 = c2242301Cin5.LJIIIZ()) != null && (comment = commentNoticeLJIIIZ2.getComment()) != null) {
            queryParameter = comment.getCid();
        } else {
            queryParameter = null;
        }
        if (TextUtils.isEmpty(queryParameter)) {
            C2242301Cin c2242301Cin6 = notice.interactiveGeneralNoticeStruct;
            if (c2242301Cin6 != null && (strLJIIIIZZ = c2242301Cin6.LJIIIIZZ()) != null && (uri = Uri.parse(strLJIIIIZZ)) != null) {
                queryParameter = uri.getQueryParameter("cid");
            } else {
                queryParameter = null;
            }
        }
        if (aweme != null) {
            aid = aweme.getAid();
        }
        C2242301Cin c2242301Cin7 = notice.interactiveGeneralNoticeStruct;
        if (c2242301Cin7 != null && (commentNoticeLJIIIZ = c2242301Cin7.LJIIIZ()) != null) {
            commentUnvisible = commentNoticeLJIIIZ.getCommentUnvisible();
        }
        C1066020djp.LIZ(commentUnvisible, queryParameter, aid);
    }
}
