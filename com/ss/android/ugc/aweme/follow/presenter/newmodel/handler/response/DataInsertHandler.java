package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.C1020750cYo;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* loaded from: classes17.dex */
public final class DataInsertHandler extends FollowFeedResponseHandler {
    private final void handleFirstInsert(FollowFeedList followFeedList, FollowFeedModelV2 followFeedModelV2) {
        if (followFeedList != null && (!followFeedModelV2.f10213m.isEmpty())) {
            if (followFeedList.getItems() == null) {
                followFeedList.setItems(new ArrayList());
            }
            List<FollowFeed> items = followFeedList.getItems();
            if (items != null) {
                items.addAll(0, followFeedModelV2.f10213m);
            }
        }
        followFeedModelV2.f10213m.clear();
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        FollowFeedModelV2 followFeedModelV2LIZIZ = interfaceC1020340cY9.LIZIZ();
        FollowFeedList followFeedList = interfaceC1020340cY9.request().LIZ;
        if (followFeedModelV2LIZIZ.getListQueryType() == 1) {
            handleFirstInsert(followFeedList, followFeedModelV2LIZIZ);
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
