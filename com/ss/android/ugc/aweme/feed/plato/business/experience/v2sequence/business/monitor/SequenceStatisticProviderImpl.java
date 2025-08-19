package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.monitor;

import X.C03B3;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.monitor.SequenceStatisticProvider;

/* loaded from: classes12.dex */
public final class SequenceStatisticProviderImpl implements SequenceStatisticProvider {
    public static volatile SequenceStatisticProviderImpl LIZ;

    public static SequenceStatisticProviderImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SequenceStatisticProviderImpl.class) {
                if (LIZ == null) {
                    LIZ = new SequenceStatisticProviderImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.monitor.SequenceStatisticProvider
    public final void LIZ() {
        C03B3 c03b3 = C03B3.LIZ;
    }
}
