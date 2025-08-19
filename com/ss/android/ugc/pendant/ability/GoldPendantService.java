package com.ss.android.ugc.pendant.ability;

import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class GoldPendantService {
    public static final GoldPendantService INSTANCE = new GoldPendantService();

    public final <T extends IGoldPendantAbility> T query(Class<T> clazz) {
        IVideoPendant iVideoPendantLIZIZ;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
            return (T) iVideoPendantLIZIZ.query(clazz);
        }
        return null;
    }
}
