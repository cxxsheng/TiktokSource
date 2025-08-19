package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C0ME3;
import X.C1230310i0o;
import X.C1B7Y;
import X.C1B8J;
import X.InterfaceC1231840i3H;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedFastLoadMoreOpt;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.OutFlowFastLoadMoreCacheManager;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class FastLoadMoreComponent extends C1B8J implements InterfaceC1231840i3H {
    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJIILIIL().y31().LJIIIZ(AFLambdaS405S0000000_46.get$arr$(222));
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1230310i0o.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 629));
        if (((C1B7Y) MLChannelFeedFastLoadMoreOpt.LIZIZ.getValue()).LIZLLL()) {
            OutFlowFastLoadMoreCacheManager outFlowFastLoadMoreCacheManager = OutFlowFastLoadMoreCacheManager.LIZ;
            OutFlowFastLoadMoreCacheManager.LJII = new ALambdaS897S0100000_13(this, 581);
        }
    }
}
