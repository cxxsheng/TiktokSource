package com.ss.android.ugc.aweme.account.business.trusted;

import X.C0VC0;
import X.C0VCE;
import X.C0VHP;
import X.C798000VBz;
import X.InterfaceC797830VBi;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class TrustedEnvLoginDialogFragment extends BaseAccountLoginFragment {
    public TrustedEnvViewModel R;
    public final Step S = Step.TRUSTED_ENV_LOGIN;
    public DialogFragment T;
    public final TrustedEnvFragmentConfig U;
    public final Lazy V;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "TrustedEnvLoginDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/trusted/TrustedEnvLoginDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TrustedEnvLoginDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "trustdevice_one_click";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean kW(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.TRUSTED_ENV_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getPanelType() {
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            return "window";
        }
        return "halfscreen";
    }

    public TrustedEnvLoginDialogFragment() {
        TrustedEnvFragmentConfig trustedEnvFragmentConfig;
        Bundle arguments = getArguments();
        this.U = (arguments == null || (trustedEnvFragmentConfig = (TrustedEnvFragmentConfig) arguments.getParcelable("trusted_env_page_config")) == null) ? C0VCE.LIZ() : trustedEnvFragmentConfig;
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 346));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0VBi, androidx.fragment.app.DialogFragment] */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        if (((Boolean) this.V.getValue()).booleanValue()) {
            return AFLambdaS317S0000000_19.get$arr$(260);
        }
        ?? r2 = this.T;
        if (r2 == 0) {
            return null;
        }
        return new ALambdaS850S0100000_19((InterfaceC797830VBi) r2, 345);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtToast.makeNegativeToast(getContext(), message).show();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TrustedEnvViewModel trustedEnvViewModel = (TrustedEnvViewModel) ViewModelProviders.of(this).get(TrustedEnvViewModel.class);
        Intrinsics.checkNotNullParameter(trustedEnvViewModel, "<set-?>");
        this.R = trustedEnvViewModel;
        Intent intent = null;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            intent = activity.getIntent();
        }
        trustedEnvViewModel.al1(this, intent, getArguments());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void ZV(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.ZV(nextStep, bundle);
        TrustedEnvViewModel trustedEnvViewModel = this.R;
        if (trustedEnvViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
            trustedEnvViewModel = null;
        }
        trustedEnvViewModel.Zk1(nextStep, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void jW(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.jW(nextStep, bundle);
        TrustedEnvViewModel trustedEnvViewModel = this.R;
        if (trustedEnvViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
            trustedEnvViewModel = null;
        }
        trustedEnvViewModel.bl1(nextStep, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DialogFragment trustedEnvLoginBottomDialog;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TrustedEnvViewModel trustedEnvViewModel = null;
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            C0VC0 c0vc0 = TrustedEnvLoginCenterDialog.Companion;
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            c0vc0.getClass();
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("TrustedEnvLoginCenterDialog");
            if (!(fragmentFindFragmentByTag instanceof TrustedEnvLoginCenterDialog) || (trustedEnvLoginBottomDialog = (DialogFragment) fragmentFindFragmentByTag) == null) {
                trustedEnvLoginBottomDialog = new TrustedEnvLoginCenterDialog();
                trustedEnvLoginBottomDialog.setArguments(arguments);
            }
            if (!trustedEnvLoginBottomDialog.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(trustedEnvLoginBottomDialog, "TrustedEnvLoginCenterDialog");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        } else {
            C798000VBz c798000VBz = TrustedEnvLoginBottomDialog.Companion;
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "getChildFragmentManager(...)");
            Bundle arguments2 = getArguments();
            if (arguments2 == null) {
                arguments2 = new Bundle();
            }
            c798000VBz.getClass();
            Fragment fragmentFindFragmentByTag2 = childFragmentManager2.findFragmentByTag("TrustedEnvLoginBottomDialog");
            if (!(fragmentFindFragmentByTag2 instanceof TrustedEnvLoginBottomDialog) || (trustedEnvLoginBottomDialog = (DialogFragment) fragmentFindFragmentByTag2) == null) {
                trustedEnvLoginBottomDialog = new TrustedEnvLoginBottomDialog(null);
                trustedEnvLoginBottomDialog.setArguments(arguments2);
            }
            if (!trustedEnvLoginBottomDialog.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager2.beginTransaction();
                fragmentTransactionBeginTransaction2.add(trustedEnvLoginBottomDialog, "TrustedEnvLoginBottomDialog");
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            }
        }
        this.T = trustedEnvLoginBottomDialog;
        TrustedEnvViewModel trustedEnvViewModel2 = this.R;
        if (trustedEnvViewModel2 != null) {
            trustedEnvViewModel = trustedEnvViewModel2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
        }
        trustedEnvViewModel.dl1(this.U);
        C0VHP.LJIIL("trustdevice_one_click");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        if (TextUtils.equals(getEnterFrom(), "homepage_follow")) {
            frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(frameLayout.getContext(), R.color.__res_0x7f060183));
            return frameLayout;
        }
        frameLayout.setBackground(null);
        return frameLayout;
    }
}
