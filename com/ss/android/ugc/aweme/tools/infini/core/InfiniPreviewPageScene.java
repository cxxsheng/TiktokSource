package com.ss.android.ugc.aweme.tools.infini.core;

import X.AbstractC2201941Azt;
import X.C0S08;
import X.C2274291DtI;
import X.InterfaceC715760Rvf;
import X.InterfaceC756950Tfu;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniPreviewPageScene extends AbstractC2201941Azt implements InterfaceC715760Rvf {
    public final C0S08 a;
    public InfiniWindowsPreviewComponent b;
    public final Lazy c;

    @Override // X.InterfaceC715760Rvf
    public final InfiniWindowsPreviewComponent LJJLIL() {
        return this.b;
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.c.getValue();
    }

    public InfiniPreviewPageScene(C0S08 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 508));
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        System.currentTimeMillis();
        vd0().restore();
        C2274291DtI.LIZIZ(this, false, new ALambdaS901S0100000_17(this, 424), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS901S0100000_17(this, 425));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e17, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
