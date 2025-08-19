package com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.processor;

import X.C707230Rhu;
import X.C707430RiE;
import X.C707490RiK;
import X.InterfaceC707270Rhy;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class TemplateRecommendListProcessor implements InterfaceC707270Rhy<SlipEffect> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(778));

    @Override // X.InterfaceC707270Rhy
    public final int getPriority() {
        return C707490RiK.LIZ();
    }

    @Override // X.InterfaceC707270Rhy
    public final C707430RiE LIZ(SlideDataProcessSession session, C707230Rhu chain) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (session.LJFF.isEmpty() && session.LIZLLL) {
            return new C707430RiE((List) this.LIZ.getValue(), null);
        }
        session.LJII.addAll(session.LJFF);
        return chain.LIZ(session);
    }
}
