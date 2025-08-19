package com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor;

import X.C707230Rhu;
import X.C707430RiE;
import X.C707490RiK;
import X.InterfaceC707270Rhy;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PlaceHolderProcessor implements InterfaceC707270Rhy<SlipEffect> {
    public final int LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 874));

    @Override // X.InterfaceC707270Rhy
    public final int getPriority() {
        return C707490RiK.LIZ();
    }

    public PlaceHolderProcessor(int i) {
        this.LIZ = i;
    }

    @Override // X.InterfaceC707270Rhy
    public final C707430RiE LIZ(SlideDataProcessSession session, C707230Rhu chain) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (session.LIZLLL) {
            return new C707430RiE((List) this.LIZIZ.getValue(), null);
        }
        return chain.LIZ(session);
    }
}
