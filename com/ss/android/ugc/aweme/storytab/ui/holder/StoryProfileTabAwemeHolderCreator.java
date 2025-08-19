package com.ss.android.ugc.aweme.storytab.ui.holder;

import X.C1D1U;
import X.C2253121D0p;
import X.C2253321D1j;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS321S0300000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StoryProfileTabAwemeHolderCreator implements C1D1U<Aweme> {
    public final StoryTabHolderType LIZ;
    public final Lazy LIZIZ;

    @Override // X.C1D1U
    public final Enum<?> type() {
        return this.LIZ;
    }

    @Override // X.C1D1U
    public final String LIZ(Aweme aweme) {
        Aweme data = aweme;
        Intrinsics.checkNotNullParameter(data, "data");
        String aid = data.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public StoryProfileTabAwemeHolderCreator(StoryTabHolderType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(667));
    }

    @Override // X.C1D1U
    public final boolean LIZLLL(Aweme aweme, Aweme aweme2) {
        return C2253321D1j.LIZ(this, aweme, aweme2);
    }

    @Override // X.C1D1U
    public final Function0 LIZJ(ViewGroup parent, C2253121D0p socialTabContext) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ALambdaS321S0300000_48(this, parent, socialTabContext, 19);
    }

    @Override // X.C1D1U
    public final Integer LIZIZ(C2253121D0p socialTabContext, int i, Object obj) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        return null;
    }
}
