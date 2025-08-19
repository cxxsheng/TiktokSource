package com.ss.android.ugc.aweme.detail.operators;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UserStateDetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile UserStateDetailPageOperatorServiceImpl LIZ;

    public static UserStateDetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (UserStateDetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UserStateDetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("from_user_state_tab", new InterfaceC553750Lgw() { // from class: X.0Lh5
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C20777616Cd(abstractC1023460cdB);
            }
        });
        return map;
    }
}
