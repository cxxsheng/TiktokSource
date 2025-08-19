package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import X.AbstractC1307870k1u;
import X.C1362860lSb;
import X.C1CI9;
import X.ViewOnTouchListenerC2204408db;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.services.IEyeProtectionService;
import com.ss.android.ugc.aweme.teen.profile.mine.TeenProfileMineViewModel;
import com.ss.android.ugc.aweme.views.MorphVectorView;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class TeenProfileMineTitleBarViewHelper extends AbstractC1307870k1u {
    @Override // X.AbstractC1307870k1u, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LIZLLL() {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        boolean zIsTeenModeQuickSwitchEnableInTeenMode = ComplianceServiceProvider.teenModeService().isTeenModeQuickSwitchEnableInTeenMode();
        TeenProfileMineViewModel teenProfileMineViewModel = this.c;
        float fMin = 1.0f;
        boolean z = true;
        if (teenProfileMineViewModel != null && (mutableLiveData = teenProfileMineViewModel.b) != null && (value = mutableLiveData.getValue()) != null) {
            fMin = 1 - Math.min(Math.max(0.0f, value.intValue() / 64.0f), 1.0f);
        }
        TeenAmeBaseFragment teenAmeBaseFragment = this.a;
        if (teenAmeBaseFragment != null && (view = teenAmeBaseFragment.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z34)) != null) {
            if (!zIsTeenModeQuickSwitchEnableInTeenMode || fMin == 0.0f) {
                z = false;
            }
            UiExtKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1307870k1u
    public final void onResume() {
        View view;
        int iLJIIZILJ;
        View view2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onResume();
        LIZLLL();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (ComplianceServiceProvider.teenModeService().isTeenModeQuickSwitchEnableInTeenMode()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            TeenAmeBaseFragment teenAmeBaseFragment = this.a;
            if (teenAmeBaseFragment != null && (view2 = teenAmeBaseFragment.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z33)) != null) {
                iLJIIZILJ = UiExtKt.LJIIZILJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                iLJIIZILJ = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_yellow", iLJIIZILJ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_fast_entrance_exit_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineTitleBarViewHelper", "com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineTitleBarViewHelper", "onResume", "()V", "0");
        }
        boolean zShouldShowEyeProtectionDot = ((IEyeProtectionService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(IEyeProtectionService.class))).shouldShowEyeProtectionDot();
        TeenAmeBaseFragment teenAmeBaseFragment2 = this.a;
        if (teenAmeBaseFragment2 != null && (view = teenAmeBaseFragment2.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z4d);
        }
        UiExtKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, zShouldShowEyeProtectionDot);
    }

    @Override // X.AbstractC1307870k1u
    public final void LIZIZ(TeenProfileMineViewModel teenProfileMineViewModel) {
        Intrinsics.checkNotNullParameter(teenProfileMineViewModel, "<this>");
        LIZJ(teenProfileMineViewModel.a, new TeenProfileMineTitleBarViewHelper$initViewModel$1(this));
        LIZJ(teenProfileMineViewModel.b, new TeenProfileMineTitleBarViewHelper$initViewModel$2(this));
        LIZJ(teenProfileMineViewModel.e, new ALambdaS912S0100000_28(this, 535));
    }

    @Override // X.AbstractC1307870k1u
    public final void LIZ(TeenAmeBaseFragment teenAmeBaseFragment) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FragmentActivity activity;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2;
        Intrinsics.checkNotNullParameter(teenAmeBaseFragment, "<this>");
        View view3 = teenAmeBaseFragment.getView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.z4f);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (dmtTextView != null) {
            dmtTextView.setAlpha(0.0f);
        }
        TeenAmeBaseFragment teenAmeBaseFragment2 = this.a;
        if (teenAmeBaseFragment2 != null && (view2 = teenAmeBaseFragment2.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z4e);
        }
        MorphVectorView morphVectorView = (MorphVectorView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (morphVectorView != null) {
            if (morphVectorView.getDrawable() != null && (morphVectorView.getDrawable() instanceof C1CI9)) {
                Drawable drawable = morphVectorView.getDrawable();
                Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat");
                if (((C1CI9) drawable).isRunning()) {
                    Drawable drawable2 = morphVectorView.getDrawable();
                    Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat");
                    ((C1CI9) drawable2).stop();
                }
            }
            morphVectorView.setImageDrawable(morphVectorView.d);
            morphVectorView.a = false;
            morphVectorView.setAnimatorId(R.drawable.__res_0x7f085e76);
            morphVectorView.setReverseAnimatorId(R.drawable.__res_0x7f085e73);
            C1362860lSb.LIZJ(morphVectorView);
            UiExtKt.LJIL(morphVectorView, new ALambdaS912S0100000_28(this, 534));
        }
        TeenAmeBaseFragment teenAmeBaseFragment3 = this.a;
        if (teenAmeBaseFragment3 != null && (activity = teenAmeBaseFragment3.getActivity()) != null) {
            TeenAmeBaseFragment teenAmeBaseFragment4 = this.a;
            if (teenAmeBaseFragment4 != null && (view = teenAmeBaseFragment4.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z34)) != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
                UiExtKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS485S0200000_12(activity, this, 327));
            }
            LIZLLL();
        }
    }
}
