package com.ss.android.ugc.aweme.dsp.common.eventbus;

import X.C2192451Aka;
import X.C2194521Anv;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CollectStatusChanged extends C2192451Aka {
    public final MDMediaStruct LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final C2194521Anv LIZ() {
        return (C2194521Anv) this.LIZLLL.getValue();
    }

    public final CollectStatus LIZIZ() {
        return (CollectStatus) this.LJFF.getValue();
    }

    public CollectStatusChanged(MDMediaStruct mediaStruct) {
        Intrinsics.checkNotNullParameter(mediaStruct, "mediaStruct");
        this.LIZJ = mediaStruct;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 350));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 351));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 352));
    }
}
