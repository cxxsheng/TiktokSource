package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean;

import X.C036U;
import com.ss.android.ugc.aweme.feed.experiment.FeedRequestExceptionOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.ALambdaS133S1200000_1;
import kotlin.jvm.internal.ALambdaS276S0300000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SequenceItemProviderWrapper implements C036U {
    public final C036U LIZ;

    public SequenceItemProviderWrapper(C036U provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
    }

    @Override // X.C036U
    public final Object LIZ(Object obj, Object obj2) {
        return FeedRequestExceptionOpt.LIZLLL(new ALambdaS276S0300000_1(this, obj, obj2, 6));
    }

    @Override // X.C036U
    public final Object LIZIZ(Aweme aweme, String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return FeedRequestExceptionOpt.LIZLLL(new ALambdaS133S1200000_1(this, tab, aweme, 5));
    }
}
