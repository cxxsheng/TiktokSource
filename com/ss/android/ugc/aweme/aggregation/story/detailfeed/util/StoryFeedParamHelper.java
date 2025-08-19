package com.ss.android.ugc.aweme.aggregation.story.detailfeed.util;

import X.C1149180ftx;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.model.StoryFeedDetailPageParam;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.story.StoryFeedPageParam;
import java.util.List;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StoryFeedParamHelper {
    public static StoryFeedPageParam LIZIZ(DetailFeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (param instanceof StoryFeedDetailPageParam) {
            return C1149180ftx.LIZ(new ALambdaS913S0100000_29(param, 75));
        }
        return C1149180ftx.LIZ(new ALambdaS913S0100000_29(param, 76));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StoryFeedDetailPageParam LIZ(StoryFeedPageParam param) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(param, "param");
        StoryFeedPageParam storyFeedPageParam = param.LJIJI;
        if (storyFeedPageParam != null) {
            return LIZ(storyFeedPageParam);
        }
        StoryFeedDetailPageParam storyFeedDetailPageParam = new StoryFeedDetailPageParam();
        storyFeedDetailPageParam.setSource(param.LIZ);
        storyFeedDetailPageParam.setUserId(param.LIZJ);
        Integer num = param.LJIILIIL;
        if (num != null) {
            storyFeedDetailPageParam.setPageType(num.intValue());
        }
        storyFeedDetailPageParam.setEnterType(param.LIZIZ);
        storyFeedDetailPageParam.setCircleSource(param.LJIIIIZZ);
        storyFeedDetailPageParam.setClickEntryTimestamp(param.LJFF);
        storyFeedDetailPageParam.setInsertCid(param.LJI);
        storyFeedDetailPageParam.setTopCommentId(param.LJI);
        storyFeedDetailPageParam.setEnterMethod(param.LJIIL);
        storyFeedDetailPageParam.setEventType(param.LJIILL);
        storyFeedDetailPageParam.setColorRingReadStatus(param.LJIIIZ);
        storyFeedDetailPageParam.setInsertedAwemeId(param.LIZLLL);
        storyFeedDetailPageParam.setHeadCount(param.LJII);
        storyFeedDetailPageParam.setFromMomentTab(param.LJ);
        storyFeedDetailPageParam.setEnterFrom(param.LJIILJJIL);
        storyFeedDetailPageParam.setFromDiggNotice(param.LJIIJJI);
        storyFeedDetailPageParam.setShouldOpenVisitorPanel(param.LJIIJ);
        Integer num2 = param.LJIILLIIL;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        storyFeedDetailPageParam.setAnimType(iIntValue);
        String str = param.LJIILL;
        if (str == null) {
            str = "close_friends_moment";
        }
        storyFeedDetailPageParam.setEventType(str);
        List<? extends User> list = param.LJIJ;
        if (list != null) {
            storyFeedDetailPageParam.setFromUserList(list);
        }
        Integer num3 = param.LJIIZILJ;
        if (num3 != null) {
            storyFeedDetailPageParam.setCommentListTab(num3.intValue());
        }
        return storyFeedDetailPageParam;
    }
}
