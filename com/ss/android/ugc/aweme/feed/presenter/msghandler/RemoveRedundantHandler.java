package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.C1021130cZQ;
import X.C1021150cZS;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.bytedance.aweme.smart_client_api.RecommendFeedAIHelper;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class RemoveRedundantHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    public final String TAG = "RecommendFeedFetchModel";

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        FeedItemList feedItemList = interfaceC1020340cY9.request().LIZ;
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        if (feedItemList != null) {
            List<Aweme> items = feedItemList.getItems();
            if (!C1021130cZQ.LIZIZ && C1021130cZQ.LIZ) {
                C1021130cZQ.LIZIZ = true;
                if (items != null && items.size() > 0 && items.get(0) != null && items.get(0).getVideo() != null) {
                    items.get(0).getVideo().setForceUseSoftwareDecode(true);
                }
            }
        }
        FeedItemList data = c1020630cYcLIZIZ.getData();
        if (data != null) {
            RecommendFeedAIHelper recommendFeedAIHelper = RecommendFeedAIHelper.LIZ;
            List<Aweme> items2 = data.getItems();
            int listQueryType = c1020630cYcLIZIZ.getListQueryType();
            recommendFeedAIHelper.getClass();
            if (!SmartClientExperiment.isOpenRecommendFeedLoadMoreAI()) {
                System.out.print((Object) "SmartClientHelper - handleData：isOpenRecommendFeedLoadMoreAI = false");
            } else {
                ((ArrayList) RecommendFeedAIHelper.LJI).clear();
                if (listQueryType == 1) {
                    RecommendFeedAIHelper.LJII.clear();
                }
                if (items2 != null && !items2.isEmpty()) {
                    int size = items2.size();
                    for (int i = 0; i < size; i++) {
                        String aid = items2.get(i).getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        if (listQueryType != 1) {
                            if (listQueryType != 4) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("SmartClientHelper - handleData：type not REFRESH & LOAD_MORE , type = ");
                                sb.append(listQueryType);
                                sb.append(' ');
                                System.out.print((Object) StringBuilderCache.release(sb));
                            } else {
                                HashMap<String, C1021150cZS> map = RecommendFeedAIHelper.LJII;
                                C1021150cZS c1021150cZS = map.get(aid);
                                if (c1021150cZS == null) {
                                    c1021150cZS = new C1021150cZS(0, 0, false);
                                }
                                ((ArrayList) RecommendFeedAIHelper.LJI).add(c1021150cZS);
                                map.put(aid, c1021150cZS);
                            }
                        } else {
                            C1021150cZS c1021150cZS2 = new C1021150cZS(0, 0, false);
                            ((ArrayList) RecommendFeedAIHelper.LJI).add(c1021150cZS2);
                            RecommendFeedAIHelper.LJII.put(aid, c1021150cZS2);
                        }
                    }
                }
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
