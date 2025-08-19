package com.ss.android.ugc.aweme.profile.ui;

import X.AbstractC1506330pC0;
import X.C20718215vV;
import X.C20718315vW;
import X.C20718415vX;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.bullet.api.IBulletBridgeProvider;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class HeaderStampMethodProvider implements IBulletBridgeProvider {
    public static volatile HeaderStampMethodProvider LIZ;

    public static HeaderStampMethodProvider LIZ() {
        if (LIZ == null) {
            synchronized (HeaderStampMethodProvider.class) {
                if (LIZ == null) {
                    LIZ = new HeaderStampMethodProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletBridgeProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory contextFactory) {
        Intrinsics.checkNotNullParameter(contextFactory, "contextFactory");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506330pC0[]{new C20718215vV(contextFactory), new C20718415vX(contextFactory), new C20718315vW(contextFactory)});
    }
}
