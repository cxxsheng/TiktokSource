package com.ss.android.ugc.aweme.following.unread;

import X.InterfaceC1659530tB6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FollowingListUnreadProfilePostFeedComponentFactory implements IBaseListFragmentComponentFactory {
    public static FollowingListUnreadProfilePostFeedComponentFactory LJJIIJ() {
        return new FollowingListUnreadProfilePostFeedComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.following.unread.FollowingListUnreadProfilePostFeedComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FollowingListUnreadProfilePostFeedComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        String str;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (Intrinsics.areEqual(feedParam.getPreviousPage(), "others_homepage") && Intrinsics.areEqual(feedParam.getEventType(), "compilation_play")) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(feedParam.getPreviousPage(), "compilation_detail") && Intrinsics.areEqual(feedParam.getEventType(), "compilation_play")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (Intrinsics.areEqual(feedParam.getPreviousPage(), "others_homepage") && Intrinsics.areEqual(feedParam.getEventType(), "playlet")) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (Intrinsics.areEqual(feedParam.getPreviousPage(), "profile_playlet_tab") && Intrinsics.areEqual(feedParam.getEventType(), "playlet")) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (Intrinsics.areEqual(feedParam.getPreviousPage(), "playlet_detail") && Intrinsics.areEqual(feedParam.getEventType(), "playlet")) {
            z5 = true;
        } else {
            z5 = false;
        }
        if ((Intrinsics.areEqual(feedParam.getPreviousPage(), "following") || Intrinsics.areEqual(feedParam.getPreviousPage(), "other_following")) && Intrinsics.areEqual(feedParam.getEventType(), "others_homepage")) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (Intrinsics.areEqual(feedParam.getPreviousPage(), "recent_update") && Intrinsics.areEqual(feedParam.getEventType(), "others_homepage")) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (Intrinsics.areEqual(feedParam.getPreviousPage(), "follow_recent_update") && Intrinsics.areEqual(feedParam.getEventType(), "others_homepage")) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (z || z2 || z3 || z4 || z5 || z6 || z7 || z8) {
            return true;
        }
        HashMap<String, String> extra = feedParam.getExtra();
        if (extra != null && (str = extra.get("following_list_sort_type")) != null) {
            try {
                if (Integer.parseInt(str) > 0) {
                    return true;
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.unr1.fol55", "ffol3liwrec5uordty", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
