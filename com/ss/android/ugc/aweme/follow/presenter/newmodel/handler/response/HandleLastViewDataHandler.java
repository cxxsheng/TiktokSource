package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.C1020750cYo;
import X.C1024430cek;
import X.InterfaceC1020340cY9;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class HandleLastViewDataHandler extends FollowFeedResponseHandler {
    @Override // com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler, X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> chain) {
        List<FollowFeed> items;
        Intrinsics.checkNotNullParameter(chain, "chain");
        FollowFeedList followFeedList = chain.request().LIZ;
        if (followFeedList != null) {
            items = followFeedList.getItems();
        } else {
            items = null;
        }
        return !CollectionUtils.isEmpty(items);
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        C1020750cYo<FollowFeedList> c1020750cYoRequest = interfaceC1020340cY9.request();
        FollowFeedList followFeedList = c1020750cYoRequest.LIZ;
        if (followFeedList == null) {
            return Unit.INSTANCE;
        }
        handleLastViewData(followFeedList, interfaceC1020340cY9.LIZIZ());
        Object objLIZ = interfaceC1020340cY9.LIZ(c1020750cYoRequest, continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    private final void handleLastViewData(FollowFeedList followFeedList, FollowFeedModelV2 followFeedModelV2) {
        if (followFeedList.getLastViewData() != null) {
            int listQueryType = followFeedModelV2.getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType == 4) {
                    List<Aweme> awemeList = followFeedModelV2.getAwemeList();
                    if (followFeedModelV2.getData() != null && followFeedModelV2.getData().getLastViewData() == null && awemeList != null && (true ^ awemeList.isEmpty())) {
                        int size = ((ArrayList) awemeList).size();
                        C1024430cek lastViewData = followFeedList.getLastViewData();
                        Intrinsics.checkNotNull(lastViewData);
                        followFeedModelV2.d = size + lastViewData.LIZ();
                        followFeedModelV2.getData().setLastViewData(followFeedList.getLastViewData());
                    }
                }
            } else {
                C1024430cek lastViewData2 = followFeedList.getLastViewData();
                Intrinsics.checkNotNull(lastViewData2);
                if (lastViewData2.LIZ() > 0) {
                    C1024430cek lastViewData3 = followFeedList.getLastViewData();
                    Intrinsics.checkNotNull(lastViewData3);
                    followFeedModelV2.d = lastViewData3.LIZ();
                } else {
                    followFeedList.setLastViewData(null);
                }
            }
        } else if (followFeedModelV2.getListQueryType() == 1) {
            followFeedModelV2.d = -1;
        }
        if (followFeedList.getXDaysGuide() != null && followFeedList.getAlreadyXDaysGuide() != 0 && followFeedModelV2.getListQueryType() == 4) {
            FollowFeedList data = followFeedModelV2.getData();
            if (data == null || data.getXDaysGuide() == null) {
                FollowFeedList data2 = followFeedModelV2.getData();
                if (data2 != null) {
                    data2.setAlreadyXDaysGuide(followFeedList.getAlreadyXDaysGuide());
                }
                FollowFeedList data3 = followFeedModelV2.getData();
                if (data3 != null) {
                    data3.setXDaysGuide(followFeedList.getXDaysGuide());
                }
            }
        }
    }
}
