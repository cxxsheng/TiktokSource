package com.ss.android.ugc.aweme.following.recent;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DetailRecentUpdatePageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile DetailRecentUpdatePageOperatorServiceImpl LIZ;

    public static DetailRecentUpdatePageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DetailRecentUpdatePageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DetailRecentUpdatePageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("from_recent_update", new InterfaceC553750Lgw() { // from class: X.0Lh8
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3K(abstractC1023460cdB, param);
            }
        });
        return map;
    }
}
