package com.ss.android.ugc.aweme.search.common.manager;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECSearchDetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile ECSearchDetailPageOperatorServiceImpl LIZ;

    public static ECSearchDetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ECSearchDetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ECSearchDetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("from_ec_search_commodity", new InterfaceC553750Lgw() { // from class: X.0LhF
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C566200M2l(abstractC1023460cdB);
            }
        });
        return map;
    }
}
