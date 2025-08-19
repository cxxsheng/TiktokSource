package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C05WE;
import X.C0ME3;
import X.C1230110i0U;
import X.C1B8J;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes20.dex */
public final class DebugComponent extends C1B8J {
    public boolean b;

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C05WE c05we = new C05WE(context);
        c05we.LIZ("新双列");
        c05we.setGetAwemes(new ALambdaS857S0100000_26(this, 429));
        c05we.setFragment(LJIILIIL().getFragment());
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ifm);
        if (viewGroup != null) {
            viewGroup.addView(c05we);
        }
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1230110i0U.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS499S0200000_26(this, c05we, 41));
    }
}
