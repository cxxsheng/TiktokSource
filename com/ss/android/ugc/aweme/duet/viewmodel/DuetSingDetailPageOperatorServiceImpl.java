package com.ss.android.ugc.aweme.duet.viewmodel;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DuetSingDetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile DuetSingDetailPageOperatorServiceImpl LIZ;

    public static DuetSingDetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DuetSingDetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DuetSingDetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("duet_page_duet", new InterfaceC553750Lgw() { // from class: X.0LhI
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (abstractC1023460cdB == null) {
                    abstractC1023460cdB = null;
                }
                return new C0Z2T(abstractC1023460cdB);
            }
        });
        map.put("duet_page_sing", new InterfaceC553750Lgw() { // from class: X.0LhJ
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (abstractC1023460cdB == null) {
                    abstractC1023460cdB = null;
                }
                return new C0Z2T(abstractC1023460cdB);
            }
        });
        return map;
    }
}
