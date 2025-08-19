package com.ss.android.ugc.aweme.feed.plato.business.experience.feature;

import X.C030A;
import X.C030B;
import X.InterfaceC803402yD;
import com.ss.android.ugc.aweme.feed.service.IFeatureProviderService;
import java.util.Collection;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommentFeatureProvider implements IFeatureProviderService {
    public static CommentFeatureProvider LIZIZ() {
        return new CommentFeatureProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeatureProviderService
    public final Collection<C030B> LIZ() {
        return C030A.LIZ(TuplesKt.to("comment_index_in_session", new InterfaceC803402yD() { // from class: X.02yC
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                Intrinsics.checkNotNullParameter(name, "name");
                return Integer.valueOf(C03D8.b);
            }
        }));
    }
}
