package com.ss.android.ugc.aweme.detail.operators;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ProfileDetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile ProfileDetailPageOperatorServiceImpl LIZ;

    public static ProfileDetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ProfileDetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ProfileDetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        InterfaceC553750Lgw interfaceC553750Lgw = new InterfaceC553750Lgw() { // from class: X.0Lgr
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C20783916Eo(abstractC1023460cdB, param);
            }
        };
        map.put("from_profile_self", interfaceC553750Lgw);
        map.put("from_profile_other", interfaceC553750Lgw);
        map.put("from_fanstong_self_refresh", interfaceC553750Lgw);
        map.put("from_co_create_panel_post", interfaceC553750Lgw);
        map.put("from_rec_large_card", interfaceC553750Lgw);
        map.put("from_relation_list_card", interfaceC553750Lgw);
        return map;
    }
}
