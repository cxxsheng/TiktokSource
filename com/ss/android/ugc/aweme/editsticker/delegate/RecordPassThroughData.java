package com.ss.android.ugc.aweme.editsticker.delegate;

import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.delegate.impl.DefaultRecordPassThroughDataDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RecordPassThroughData extends DefaultRecordPassThroughDataDelegate {
    public final ShortVideoContext LIZIZ;
    public final Lazy LIZJ;

    @Override // com.ss.android.ugc.aweme.sticker.delegate.impl.DefaultRecordPassThroughDataDelegate, X.InterfaceC737500Spd
    public final String LIZ() {
        this.LIZIZ.getClass();
        return "";
    }

    public RecordPassThroughData(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZIZ = shortVideoContext;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 101));
    }
}
