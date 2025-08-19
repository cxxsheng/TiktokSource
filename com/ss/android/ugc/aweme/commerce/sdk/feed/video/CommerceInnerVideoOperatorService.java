package com.ss.android.ugc.aweme.commerce.sdk.feed.video;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommerceInnerVideoOperatorService implements IDetailPageOperatorService {
    public static volatile CommerceInnerVideoOperatorService LIZ;

    public static CommerceInnerVideoOperatorService LIZIZ() {
        if (LIZ == null) {
            synchronized (CommerceInnerVideoOperatorService.class) {
                if (LIZ == null) {
                    LIZ = new CommerceInnerVideoOperatorService();
                }
            }
        }
        return LIZ;
    }

    static {
        new Object() { // from class: X.02pC
        };
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("commerce_inner_video", new InterfaceC553750Lgw() { // from class: X.0hod
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C1013110cMU(abstractC1023460cdB);
            }
        });
        return map;
    }
}
