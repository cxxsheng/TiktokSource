package com.ss.android.ugc.aweme.hotspot.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class HotSpotTopNLabelWithOutPadding {
    public final ViewGroup LIZ;
    public final ViewGroup LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public HotSpotTopNLabelWithOutPadding(ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(itemView.getContext()), R.layout.__res_0x7f0d15e9, itemView, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.LIZIZ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 393));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 394));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 392));
    }
}
