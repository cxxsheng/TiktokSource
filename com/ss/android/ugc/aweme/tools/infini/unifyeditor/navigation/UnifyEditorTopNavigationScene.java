package com.ss.android.ugc.aweme.tools.infini.unifyeditor.navigation;

import X.C01JG;
import X.C1248604np;
import X.C1473905j4;
import Y.ACListenerS16S0200000_2;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class UnifyEditorTopNavigationScene extends UIScene<C01JG, C1248604np> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 440));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 441));

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) this.a.getValue();
        TextView textView = new TextView(requireActivity());
        textView.setText(requireActivity().getResources().getString(R.string.__res_0x7f11b4f2));
        textView.setTextSize(17.0f);
        textView.setGravity(17);
        textView.setHeight(-1);
        textView.setTextColor(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView, this, 1175));
        C1473905j4.LIZIZ(textView);
        viewGroup.addView(textView);
        ViewGroup viewGroup2 = (ViewGroup) this.b.getValue();
        TextView textView2 = new TextView(requireActivity());
        textView2.setText(requireActivity().getResources().getString(R.string.__res_0x7f11b4f3));
        textView2.setTextSize(17.0f);
        textView2.setGravity(17);
        textView2.setHeight(-1);
        textView2.setTextColor(-1);
        textView2.setTypeface(Typeface.defaultFromStyle(1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0200000_2(textView2, this, 1176));
        C1473905j4.LIZIZ(textView2);
        viewGroup2.addView(textView2);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ebb, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
