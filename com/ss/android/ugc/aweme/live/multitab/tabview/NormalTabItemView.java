package com.ss.android.ugc.aweme.live.multitab.tabview;

import X.InterfaceC1881200ywd;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class NormalTabItemView implements InterfaceC1881200ywd {
    public final Context LIZ;
    public final Lazy LIZIZ;
    public int LIZJ;

    @Override // X.InterfaceC1881200ywd
    public final int position() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1881200ywd
    public final View LIZIZ() {
        return (View) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1881200ywd
    public final void LIZ() {
        ((TextView) this.LIZIZ.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
    }

    @Override // X.InterfaceC1881200ywd
    public final void LIZJ() {
        ((TextView) this.LIZIZ.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
    }

    public NormalTabItemView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 305));
    }
}
