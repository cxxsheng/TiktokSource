package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.C1020750cYo;
import X.C20218813x9;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.commercialize.service.FeedAdServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IFeedAdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* loaded from: classes21.dex */
public final class AdProcessHandler extends FollowFeedResponseHandler {
    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        List<FollowFeed> items;
        int i;
        C1020750cYo<FollowFeedList> c1020750cYoRequest = interfaceC1020340cY9.request();
        FollowFeedList followFeedList = c1020750cYoRequest.LIZ;
        if (followFeedList != null && (items = followFeedList.getItems()) != null) {
            C20218813x9 c20218813x9 = interfaceC1020340cY9.LIZIZ().n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme != null) {
                    arrayList.add(aweme);
                }
            }
            IFeedAdService iFeedAdServiceLIZLLL = FeedAdServiceImpl.LIZLLL();
            if (c20218813x9 != null) {
                i = c20218813x9.LIZIZ;
            } else {
                i = 0;
            }
            iFeedAdServiceLIZLLL.LIZJ(Boxing.boxInt(i), arrayList);
            Object objLIZ = interfaceC1020340cY9.LIZ(c1020750cYoRequest, continuation);
            if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZ;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
