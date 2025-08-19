package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.navigation;

import X.AbstractC767960Txf;
import X.C059O;
import X.C1473905j4;
import X.C767940Txd;
import X.InterfaceC680210QfQ;
import Y.ACListenerS16S0200000_2;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes11.dex */
public final class UnifyEditorNavigationScene extends AbstractC767960Txf implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final StateContainer<C767940Txd> b;
    public final C059O c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        UIScene.observe$default(this, this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.navigation.UnifyEditorNavigationScene.onActivityCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C767940Txd) obj).LIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 879), 2, null);
        UIScene.observe$default(this, this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.navigation.UnifyEditorNavigationScene.onActivityCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C767940Txd) obj).LIZIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 880), 2, null);
        UIScene.observe$default(this, this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.navigation.UnifyEditorNavigationScene.onActivityCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C767940Txd) obj).LIZJ);
            }
        }, null, new ALambdaS902S0100000_18(this, 881), 2, null);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) this.d.getValue();
        TextView textView = new TextView(requireActivity());
        textView.setText(requireActivity().getResources().getString(R.string.__res_0x7f11b4f2));
        textView.setTextSize(17.0f);
        textView.setGravity(17);
        textView.setHeight(-1);
        textView.setTextColor(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView, this, 1178));
        C1473905j4.LIZIZ(textView);
        viewGroup.addView(textView);
        ViewGroup viewGroup2 = (ViewGroup) this.e.getValue();
        TextView textView2 = new TextView(requireActivity());
        textView2.setText(requireActivity().getResources().getString(R.string.__res_0x7f11b4f3));
        textView2.setTextSize(17.0f);
        textView2.setGravity(17);
        textView2.setHeight(-1);
        textView2.setTextColor(-1);
        textView2.setTypeface(Typeface.defaultFromStyle(1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0200000_2(textView2, this, 1179));
        C1473905j4.LIZIZ(textView2);
        viewGroup2.addView(textView2);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2eb7, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public UnifyEditorNavigationScene(ObjectContainer diContainer, MutableStateContainer navigationUIState, C059O navigationUIAction) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(navigationUIState, "navigationUIState");
        Intrinsics.checkNotNullParameter(navigationUIAction, "navigationUIAction");
        this.a = diContainer;
        this.b = navigationUIState;
        this.c = navigationUIAction;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 863));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 865));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 864));
    }
}
