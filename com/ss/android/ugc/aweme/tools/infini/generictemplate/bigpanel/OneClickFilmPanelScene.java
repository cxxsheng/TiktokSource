package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel;

import X.AbstractViewOnClickListenerC693200R0x;
import X.InterfaceC1826220xVx;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelStates;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes31.dex */
public final class OneClickFilmPanelScene extends UIScene<GenericEffectPanelStates, GenericEffectPanelActions> {
    public final ObjectContainer a;
    public final AppCompatActivity b;
    public final InterfaceC1826220xVx c;
    public StyleTextView d;
    public StyleTextView e;
    public final Lazy f;
    public final Lazy g;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = (StyleTextView) requireViewById(R.id.tv_cancel);
        this.e = (StyleTextView) requireViewById(R.id._4gq_res_0x7f0ac5b9);
        ((IGenericPanelView) this.f.getValue()).show();
        getUiActions().getOnPanelShow().invoke();
        StyleTextView styleTextView = this.d;
        if (styleTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleTextView, (AbstractViewOnClickListenerC693200R0x) this.g.getValue());
        }
        StyleTextView styleTextView2 = this.e;
        if (styleTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleTextView2, (AbstractViewOnClickListenerC693200R0x) this.g.getValue());
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.OneClickFilmPanelScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((GenericEffectPanelStates) obj).LIZIZ;
            }
        }, null, new ALambdaS920S0100000_36(this, 550), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e5a, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public OneClickFilmPanelScene(ObjectContainer parentContainer, AppCompatActivity activity, InterfaceC1826220xVx stickerViewFactory, CreationData creationData) {
        Intrinsics.checkNotNullParameter(parentContainer, "parentContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(stickerViewFactory, "stickerViewFactory");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.a = parentContainer;
        this.b = activity;
        this.c = stickerViewFactory;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 927));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 926));
    }
}
