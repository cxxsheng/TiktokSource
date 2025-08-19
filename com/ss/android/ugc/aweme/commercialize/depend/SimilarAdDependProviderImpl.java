package com.ss.android.ugc.aweme.commercialize.depend;

import android.view.Surface;
import com.ss.android.ugc.aweme.commercialize.pitaya.similar.ISimilarAdDependProvider;

/* loaded from: classes36.dex */
public final class SimilarAdDependProviderImpl implements ISimilarAdDependProvider {
    public static volatile SimilarAdDependProviderImpl LIZ;

    public static SimilarAdDependProviderImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SimilarAdDependProviderImpl.class) {
                if (LIZ == null) {
                    LIZ = new SimilarAdDependProviderImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.pitaya.similar.ISimilarAdDependProvider
    public final SimilarAdDependImpl LIZ(Surface surface) {
        return new SimilarAdDependImpl(surface);
    }
}
