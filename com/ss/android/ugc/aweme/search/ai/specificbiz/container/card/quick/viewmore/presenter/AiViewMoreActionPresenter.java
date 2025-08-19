package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.viewmore.presenter;

import X.C1207240hPb;
import X.C882050YcC;
import X.C957403hx;
import Y.ACListenerS34S0200000_21;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiViewMoreActionPresenter extends C882050YcC<C1207240hPb<C957403hx>> {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 847));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 846));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 399));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    @Override // X.C882050YcC
    public final void T(C1207240hPb<C957403hx> c1207240hPb) {
        String title;
        C1207240hPb<C957403hx> model = c1207240hPb;
        Intrinsics.checkNotNullParameter(model, "model");
        TextView textView = (TextView) this.e.getValue();
        if (textView != null) {
            C957403hx c957403hx = model.c;
            if (c957403hx != null) {
                title = c957403hx.getTitle();
            } else {
                title = null;
            }
            textView.setText(title);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS34S0200000_21(this, model, 44));
    }
}
