package com.ss.android.ugc.aweme.tools.infini.previewbottombar;

import X.C1239904mQ;
import X.C1283804tV;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIPreview;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreview;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CustomInfiniPreviewBottomBarScene extends UIScene<C1283804tV, C1239904mQ> {
    public FlowControlUIPreview a;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        FlowControlUIPreview view;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d98, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        IFlowControlUIPreview iFlowControlUIPreview = getUiStates().getState().LIZLLL;
        if (iFlowControlUIPreview != null) {
            Context context = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view = iFlowControlUIPreview.getView(context);
        } else {
            view = null;
        }
        this.a = view;
        if (view != null) {
            viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
        }
        UIScene.observe$default(this, getUiStates(), null, new ALambdaS886S0100000_2(this, 406), 1, null);
        return viewGroup;
    }
}
