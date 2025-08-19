package com.ss.android.ugc.aweme.account.business.integration.ui;

import X.C0VCQ;
import X.C0VD0;
import X.C0VDR;
import X.C0VEN;
import X.C0VIR;
import X.C793650Uy0;
import X.InterfaceC798150VCo;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.integration.IntegratedLoginViewModel;
import com.ss.android.ugc.aweme.account.business.login.open.DouyinOpenViewModel;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.ui.theme.legou.LegouLoginNewStyleExp;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.service.mayaPreLogin.IIMMayaPreLoginService;
import com.ss.android.ugc.aweme.im.service.mayaPreLogin.IMDefaultPreLoginServiceImpl;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class IntegratedLoginFragment extends BaseAccountLoginFragment implements InterfaceC798150VCo {
    public final Step R = Step.INTEGRATED_LOGIN;
    public IntegratedLoginViewModel S;
    public IntegratedLoginFragmentDelegate T;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "IntegratedLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d037c;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/integration/ui/IntegratedLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "IntegratedLoginFragment";
    }

    @Override // X.InterfaceC798150VCo
    public final boolean lb() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.R;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        return new ALambdaS850S0100000_19(this, 122);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.INTEGRATED_LOGIN.getValue());
    }

    public final IntegratedLoginFragmentDelegate oW() {
        IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate = this.T;
        if (integratedLoginFragmentDelegate != null) {
            return integratedLoginFragmentDelegate;
        }
        Intrinsics.throwUninitializedPropertyAccessException("delegate");
        return null;
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, R.id.p0__res_0x7f0a6a57, R.id.title, R.id.e88, R.id.p0_, R.id.p0__res_0x7f0a6a55);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final DuxAccountActionButton gW() {
        View view = getView();
        if (view != null) {
            return (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p0__res_0x7f0a6a57);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        if (oW().LJII()) {
            return "notify_multi_account";
        }
        if (oW().LIZLLL().LIZIZ()) {
            return "trustdevice_one_click";
        }
        return "normal_one_click";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean kW(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        oW().getClass();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        oW().LJIIJJI(message);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void vV(C793650Uy0 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        uV(builder);
        oW().LIZ(builder);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void ZV(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.ZV(nextStep, bundle);
        oW().LIZIZ(nextStep, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void jW(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.jW(nextStep, bundle);
        oW().LJIIIZ(nextStep, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IntegratedLoginViewModel integratedLoginViewModel = (IntegratedLoginViewModel) ViewModelProviders.of(this).get(IntegratedLoginViewModel.class);
        Intrinsics.checkNotNullParameter(integratedLoginViewModel, "<set-?>");
        this.S = integratedLoginViewModel;
        C0VCQ c0vcq = new C0VCQ((ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.d0e), (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.rpj), (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.title), (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.uvg), (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.user_name), (DuxAvatar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.avatar), (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.p0__res_0x7f0a6a57), (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.ft__res_0x7f0a29e2), (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.p1l), (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.ehv));
        IntegratedLoginViewModel integratedLoginViewModel2 = this.S;
        if (integratedLoginViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            integratedLoginViewModel2 = null;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f = 12;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 1;
        this.T = new IntegratedLoginFragmentDelegate(this, integratedLoginViewModel2, c0vcq, new C0VDR(iRoundToInt, iRoundToInt2, iRoundToInt3, iRoundToInt4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        oW().LJI();
        if (oW().LJII()) {
            for (View view2 : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p0_), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p0__res_0x7f0a6a55), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e88)})) {
                if (view2 != null) {
                    ViewExtensionKt.LJFF(view2);
                }
            }
        }
        if (!BV().LIZ()) {
            C0VEN.LIZIZ.LJIILJJIL(getContext());
            NV(c0vcq.LIZJ, null);
        } else if (LegouLoginNewStyleExp.LIZ() && !oW().LJII()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.e88);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.p0_);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.p0__res_0x7f0a6a55);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            }
            SmartImageView smartImageViewLIZIZ = BV().LIZIZ();
            if (smartImageViewLIZIZ != null && (layoutParams = smartImageViewLIZIZ.getLayoutParams()) != null) {
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 370, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.p0__res_0x7f0a6a57);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.d0e);
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.clear(R.id.title, 3);
            constraintSet.connect(R.id.title, 3, 0, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 173, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet.applyTo(constraintLayout);
        }
        LegouBizServiceDefault.LJJIJLIJ().LJJIII();
        IIMMayaPreLoginService iIMMayaPreLoginServiceLIZJ = IMDefaultPreLoginServiceImpl.LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        iIMMayaPreLoginServiceLIZJ.LIZ();
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id._43f_res_0x7f0ac94a);
        iLegouBizServiceLJJIJLIJ.LJIJ(new ALambdaS885S0100000_1(this, 44));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 100) {
            IntegratedLoginViewModel integratedLoginViewModel = this.S;
            if (integratedLoginViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                integratedLoginViewModel = null;
            }
            DouyinOpenViewModel douyinOpenViewModel = integratedLoginViewModel.d;
            if (douyinOpenViewModel != null && !douyinOpenViewModel.c) {
                douyinOpenViewModel.d.setValue(Boolean.FALSE);
            }
        }
        C0VIR.LIZIZ(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (oW().LJIIJ(i, errorMsg, scene, step, extra)) {
            return true;
        }
        return super.onInterceptError(i, errorMsg, scene, step, extra);
    }
}
