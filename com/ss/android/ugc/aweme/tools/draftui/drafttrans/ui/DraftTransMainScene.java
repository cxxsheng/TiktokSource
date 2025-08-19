package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import X.AbstractC1382270lxu;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DraftTransMainScene extends AbstractC1382270lxu {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(760));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(608));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(607));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(604));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(606));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(605));
    public DraftTransLoadingLayout h;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.iye);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.h = (DraftTransLoadingLayout) viewRequireViewById;
        add(R.id.iyf, (Scene) this.b.getValue(), "DraftTransTopBarScene");
    }

    @Override // X.AbstractC1382270lxu, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2daf, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
