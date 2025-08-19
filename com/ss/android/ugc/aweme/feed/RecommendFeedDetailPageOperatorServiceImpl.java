package com.ss.android.ugc.aweme.feed;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.feed.model.FriendVideoMoreOperator;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecommendFeedDetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile RecommendFeedDetailPageOperatorServiceImpl LIZ;

    public static RecommendFeedDetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (RecommendFeedDetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new RecommendFeedDetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("friend_more", new InterfaceC553750Lgw() { // from class: X.0LhE
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new FriendVideoMoreOperator(abstractC1023460cdB);
            }
        });
        return map;
    }
}
