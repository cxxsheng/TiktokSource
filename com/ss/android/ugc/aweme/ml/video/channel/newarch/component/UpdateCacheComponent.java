package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C03UR;
import X.C0ME3;
import X.C1230110i0U;
import X.C1B8J;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.RefreshRecallExp;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class UpdateCacheComponent extends C1B8J {
    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (MLChannelCacheCategoryOpt.LIZ().LJIIJJI() == 2) {
            C0ME3 c0me3LJIILIIL = LJIILIIL();
            c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1230110i0U.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), AFLambdaS384S0000000_26.get$arr$(67));
        }
        C03UR c03urLIZ = RefreshRecallExp.LIZ();
        if (c03urLIZ != null && c03urLIZ.LIZ() && MLChannelCacheCategoryOpt.LIZ().LJJIIJ()) {
            LJIILIIL().y31().LJIIIZ(new ALambdaS897S0100000_13(this, 586));
        }
    }
}
