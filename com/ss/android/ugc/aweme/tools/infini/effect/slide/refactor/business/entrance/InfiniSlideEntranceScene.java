package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.entrance;

import X.C0RSY;
import X.C1246804nX;
import X.C772140UAn;
import X.C772170UAq;
import X.C772200UAt;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.experiment.EditSlideSlipEntranceOpt;
import com.ss.android.ugc.aweme.tools.infini.utils.EditLayoutViewIds;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes11.dex */
public final class InfiniSlideEntranceScene extends UIScene<C772170UAq, C1246804nX> {
    public View a;
    public View b;
    public View c;
    public View d;
    public RemoteImageView e;
    public DuxTextView f;
    public View g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(771));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(770));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(607));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(608));

    public final C772200UAt LLJJIJIIJIL() {
        return (C772200UAt) this.k.getValue();
    }

    public final View LLJJIJIL() {
        if (LLJJJIL()) {
            return this.d;
        }
        return this.a;
    }

    public final boolean LLJJJIL() {
        if (!LLJJIJIIJIL().LIZ() || ((Keva) this.j.getValue()).getInt(EditSlideSlipEntranceOpt.LIZ(), 0) >= LLJJIJIIJIL().LIZJ()) {
            return false;
        }
        return true;
    }

    public final void LLJJJ(SlideEntranceViewType type) {
        View viewLLJJIJIL;
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C772140UAn.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                viewLLJJIJIL = null;
            } else {
                viewLLJJIJIL = this.c;
            }
        } else {
            viewLLJJIJIL = LLJJIJIL();
        }
        this.g = viewLLJJIJIL;
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lmu);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lmv);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lm4);
        this.e = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_0_res_0x7f0a5950);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_2_res_0x7f0a5952);
        View view3 = this.c;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS16S0200000_2(view3, this, 1146));
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.entrance.InfiniSlideEntranceScene$initEntranceObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C772170UAq) obj).LIZ);
            }
        }, null, new ALambdaS902S0100000_18(this, 598), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.entrance.InfiniSlideEntranceScene$initEntranceObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C772170UAq) obj).LIZIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 599), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.entrance.InfiniSlideEntranceScene$initEntranceObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C772170UAq) obj).LIZJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 600), 2, null);
        if (LLJJIJIIJIL().LIZ()) {
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lmw);
            if (QuickSwitchEditMultiMaterial.LIZ() && (view2 = this.d) != null) {
                view2.setBackgroundResource(R.drawable.__res_0x7f080b70);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_0_res_0x7f0a5979);
            if (textView != null) {
                textView.setText(StyleRecommendTextManager.LIZ(12));
            }
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        int iLIZ = EditLayoutViewIds.LIZ("scene_infini_edit_slide_entrance");
        if (C0RSY.LIZ(iLIZ, "InfiniSlideEntranceScene")) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C0RSY.LIZIZ(activityRequireActivity, iLIZ, "InfiniSlideEntranceScene");
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, iLIZ, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
