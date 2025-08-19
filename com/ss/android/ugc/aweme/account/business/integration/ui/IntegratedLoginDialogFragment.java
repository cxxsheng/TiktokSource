package com.ss.android.ugc.aweme.account.business.integration.ui;

import X.C793650Uy0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class IntegratedLoginDialogFragment extends BaseAccountLoginFragment {
    public final Step R = Step.INTEGRATED_LOGIN;
    public IntegratedLoginDialog S;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "IntegratedLoginDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/integration/ui/IntegratedLoginDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "IntegratedLoginDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.R;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        return new ALambdaS850S0100000_19(this, BuildConfig.VERSION_CODE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.INTEGRATED_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getPanelType() {
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            return "window";
        }
        return "halfscreen";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void hW() {
        super.hW();
        IntegratedLoginDialog integratedLoginDialog = this.S;
        if (integratedLoginDialog != null) {
            integratedLoginDialog.hide();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        IntegratedLoginDialog integratedLoginDialog = this.S;
        if (integratedLoginDialog != null) {
            integratedLoginDialog.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        IntegratedLoginDialog integratedLoginDialog = this.S;
        if (integratedLoginDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(integratedLoginDialog);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate;
        IntegratedUser integratedUserLIZLLL;
        IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate2;
        IntegratedLoginDialog integratedLoginDialog = this.S;
        if (integratedLoginDialog != null && (integratedLoginFragmentDelegate2 = integratedLoginDialog.getIntegratedLoginFragmentDelegate()) != null && integratedLoginFragmentDelegate2.LJII()) {
            return "notify_multi_account";
        }
        IntegratedLoginDialog integratedLoginDialog2 = this.S;
        if (integratedLoginDialog2 != null && (integratedLoginFragmentDelegate = integratedLoginDialog2.getIntegratedLoginFragmentDelegate()) != null && (integratedUserLIZLLL = integratedLoginFragmentDelegate.LIZLLL()) != null && integratedUserLIZLLL.LIZIZ()) {
            return "trustdevice_one_click";
        }
        return "normal_one_click";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean kW(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        IntegratedLoginDialog integratedLoginDialog = this.S;
        if (integratedLoginDialog != null) {
            integratedLoginDialog.getIntegratedLoginFragmentDelegate();
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate;
        Intrinsics.checkNotNullParameter(message, "message");
        IntegratedLoginDialog integratedLoginDialog = this.S;
        if (integratedLoginDialog != null && (integratedLoginFragmentDelegate = integratedLoginDialog.getIntegratedLoginFragmentDelegate()) != null) {
            integratedLoginFragmentDelegate.LJIIJJI(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void vV(C793650Uy0 builder) {
        IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate;
        Intrinsics.checkNotNullParameter(builder, "builder");
        IntegratedLoginDialog integratedLoginDialog = this.S;
        if (integratedLoginDialog != null && (integratedLoginFragmentDelegate = integratedLoginDialog.getIntegratedLoginFragmentDelegate()) != null) {
            integratedLoginFragmentDelegate.LIZ(builder);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void ZV(Step nextStep, Bundle bundle) {
        IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate;
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.ZV(nextStep, bundle);
        IntegratedLoginDialog integratedLoginDialog = this.S;
        if (integratedLoginDialog != null && (integratedLoginFragmentDelegate = integratedLoginDialog.getIntegratedLoginFragmentDelegate()) != null) {
            integratedLoginFragmentDelegate.LIZIZ(nextStep, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void jW(Step nextStep, Bundle bundle) {
        IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate;
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.jW(nextStep, bundle);
        IntegratedLoginDialog integratedLoginDialog = this.S;
        if (integratedLoginDialog != null && (integratedLoginFragmentDelegate = integratedLoginDialog.getIntegratedLoginFragmentDelegate()) != null) {
            integratedLoginFragmentDelegate.LJIIIZ(nextStep, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.S == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            this.S = new IntegratedLoginDialog(this, contextRequireContext);
        }
        IntegratedLoginDialog integratedLoginDialog = this.S;
        if (integratedLoginDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(integratedLoginDialog);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        IntegratedLoginDialog integratedLoginDialog = this.S;
        if (integratedLoginDialog != null) {
            integratedLoginDialog.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        FrameLayout frameLayout = new FrameLayout(requireContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        frameLayout.setBackgroundColor(0);
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        IntegratedLoginDialog integratedLoginDialog = this.S;
        if (integratedLoginDialog != null && (integratedLoginFragmentDelegate = integratedLoginDialog.getIntegratedLoginFragmentDelegate()) != null && integratedLoginFragmentDelegate.LJIIJ(i, errorMsg, scene, step, extra)) {
            return true;
        }
        return super.onInterceptError(i, errorMsg, scene, step, extra);
    }
}
