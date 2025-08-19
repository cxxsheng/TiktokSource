package com.ss.android.ugc.aweme.im.feedguide.displayer;

import X.C1849400y7L;
import X.C21643019gH;
import X.C968700bCr;
import X.C968710bCs;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenterV2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class FeedImShareGuideDisplayV2 {
    public static final GroupFeedImShareGuideDisplay LIZ = new GroupFeedImShareGuideDisplay();
    public static final RemoteFeedImShareGuideDisplayV2 LIZIZ = new RemoteFeedImShareGuideDisplayV2();
    public static final FeedImShareGuideDisplayV2 LIZJ = new FeedImShareGuideDisplayV2();

    public boolean LIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        C968700bCr c968700bCr = C968710bCs.LIZ;
        FeedImShareGuidePresenterV2.Companion.getClass();
        if (C1849400y7L.LIZ(videoItemParams) > 0) {
            return true;
        }
        return false;
    }

    public void LIZIZ(FeedImShareGuidePresenterV2 presenterV2, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(presenterV2, "presenterV2");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        presenterV2.queryRelationDataAsync(new ALambdaS509S0200000_36(this, presenterV2, 25), new ALambdaS920S0100000_36(presenterV2, 159));
    }

    public static void LIZJ(List users, FeedImShareGuidePresenterV2 presenterV2) {
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(presenterV2, "presenterV2");
        if (!users.isEmpty() && presenterV2.checkBtnStatues()) {
            presenterV2.updateShowUI(users);
            presenterV2.showWithAnimation();
        } else {
            presenterV2.makeUiStateWaiting();
            C21643019gH.LIZJ(IMLog.LIZ, " FeedImShareGuideDisplayV2 no contact, reset gone");
        }
    }
}
