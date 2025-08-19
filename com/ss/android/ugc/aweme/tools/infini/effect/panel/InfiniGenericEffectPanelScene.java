package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0XNL;
import X.InterfaceC1826220xVx;
import Y.AConsumerS123S0100000_36;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelStates;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericEffectPanelButtonStyleOpt;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericEffectPanelSupportAutoScroll;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class InfiniGenericEffectPanelScene extends UIScene<GenericEffectPanelStates, GenericEffectPanelActions> implements View.OnClickListener {
    public final ObjectContainer a;
    public final AppCompatActivity b;
    public final InterfaceC1826220xVx c;
    public StyleTextView d;
    public StyleTextView e;
    public final CompositeDisposable f;
    public final Lazy g;
    public final Lazy h;

    public final IGenericPanelView LLJJIJIL() {
        return (IGenericPanelView) this.g.getValue();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.f.clear();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, InfiniGenericEffectPanelScene.class.getName());
            LLJJIJIIJIL(this, view);
        }
    }

    public static void LLJJIJIIJIL(InfiniGenericEffectPanelScene infiniGenericEffectPanelScene, View view) {
        String simpleName;
        if (Intrinsics.areEqual(view, infiniGenericEffectPanelScene.d)) {
            infiniGenericEffectPanelScene.getUiActions().getCancel().invoke();
        } else if (Intrinsics.areEqual(view, infiniGenericEffectPanelScene.e)) {
            infiniGenericEffectPanelScene.getUiActions().getSave().invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(infiniGenericEffectPanelScene.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.pa.InfiniGenericEffectPanelScene", "com_ss_android_ugc_aweme_tools_infini_effect_panel_InfiniGenericEffectPanelScene_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = (StyleTextView) requireViewById(R.id.tv_cancel);
        this.e = (StyleTextView) requireViewById(R.id._4gq_res_0x7f0ac5b9);
        LLJJIJIL().show();
        getUiActions().getOnPanelShow().invoke();
        StyleTextView styleTextView = this.d;
        if (styleTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleTextView, (AbstractViewOnClickListenerC693200R0x) this.h.getValue());
        }
        StyleTextView styleTextView2 = this.e;
        if (styleTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleTextView2, (AbstractViewOnClickListenerC693200R0x) this.h.getValue());
        }
        if (((Boolean) GenericEffectPanelButtonStyleOpt.LIZ.getValue()).booleanValue()) {
            StyleTextView styleTextView3 = this.d;
            ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
            if (styleTextView3 != null) {
                styleTextView3.setTextSize(2, 14.0f);
                styleTextView3.setBackground(ResourcesCompat.getDrawable(styleTextView3.getResources(), R.drawable.__res_0x7f0822ac, null));
                styleTextView3.LJIJJ();
                styleTextView3.setPadding(0, 0, 0, 0);
                ViewGroup.LayoutParams layoutParams = styleTextView3.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.width = (int) UIUtils.dip2Px(this.b, 54.0f);
                    marginLayoutParams2.height = (int) UIUtils.dip2Px(this.b, 28.0f);
                    marginLayoutParams2.setMarginStart((int) UIUtils.dip2Px(this.b, 16.0f));
                } else {
                    marginLayoutParams2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(styleTextView3, marginLayoutParams2);
            }
            StyleTextView styleTextView4 = this.e;
            if (styleTextView4 != null) {
                styleTextView4.setTextSize(2, 14.0f);
                styleTextView4.setTextColor(ResourcesCompat.getColor(styleTextView4.getResources(), R.color.TextPrimary, null));
                styleTextView4.setBackground(ResourcesCompat.getDrawable(styleTextView4.getResources(), R.drawable.__res_0x7f0822ad, null));
                styleTextView4.LJIJJ();
                styleTextView4.setPadding(0, 0, 0, 0);
                ViewGroup.LayoutParams layoutParams2 = styleTextView4.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.width = (int) UIUtils.dip2Px(this.b, 54.0f);
                    marginLayoutParams.height = (int) UIUtils.dip2Px(this.b, 28.0f);
                    marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(this.b, 16.0f));
                    marginLayoutParams3 = marginLayoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(styleTextView4, marginLayoutParams3);
            }
        }
        if (((Boolean) GenericEffectPanelSupportAutoScroll.LIZ.getValue()).booleanValue()) {
            this.f.add(LLJJIJIL().LJLIL().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 544), 90)));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2df1, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public InfiniGenericEffectPanelScene(ObjectContainer parentContainer, AppCompatActivity activity, InterfaceC1826220xVx stickerViewFactory) {
        Intrinsics.checkNotNullParameter(parentContainer, "parentContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(stickerViewFactory, "stickerViewFactory");
        this.a = parentContainer;
        this.b = activity;
        this.c = stickerViewFactory;
        this.f = new CompositeDisposable();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 913));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 912));
    }
}
