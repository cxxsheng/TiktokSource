package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar;

import X.C1233904lS;
import X.C1283704tU;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIPublish;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublish;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CustomBottomBarScene extends UIScene<C1283704tU, C1233904lS> {
    public FlowControlUIPublish a;

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        FlowControlUIPublish view;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e6d, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        IFlowControlUIPublish iFlowControlUIPublish = getUiStates().getState().LIZIZ;
        if (iFlowControlUIPublish != null) {
            Context context = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view = iFlowControlUIPublish.getView(context);
        } else {
            view = null;
        }
        this.a = view;
        if (view != null) {
            viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
        }
        UIScene.observe$default(this, getUiStates(), null, new ALambdaS886S0100000_2(this, 369), 1, null);
        return viewGroup;
    }
}
