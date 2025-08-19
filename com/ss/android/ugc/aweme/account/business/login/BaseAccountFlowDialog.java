package com.ss.android.ugc.aweme.account.business.login;

import X.C793650Uy0;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class BaseAccountFlowDialog<M extends AndroidViewModel> extends DialogFragment {
    public AccountHeaderView headerView;
    public boolean isViewValid;
    public BaseAccountFlowFragment mParentFragment;
    public View mView;
    public M mViewModel;

    public boolean cancelable() {
        return true;
    }

    public abstract M createViewModel();

    public abstract int getLayoutId();

    public void init() {
    }

    public boolean keyboardWatch() {
        return false;
    }

    public boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return false;
    }

    public boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return false;
    }

    public void onKeyboardClosed() {
    }

    public void onKeyboardOpened() {
    }

    public final AccountHeaderView getHeaderView() {
        return this.headerView;
    }

    public final M getViewModel() {
        return this.mViewModel;
    }

    public final boolean viewValid() {
        return this.isViewValid;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.isViewValid = false;
    }

    public final void clickHelp() {
        BaseAccountFlowFragment baseAccountFlowFragment = this.mParentFragment;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParentFragment");
            baseAccountFlowFragment = null;
        }
        baseAccountFlowFragment.clickHelp();
    }

    public final String getEnterFrom() {
        BaseAccountFlowFragment baseAccountFlowFragment = this.mParentFragment;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParentFragment");
            baseAccountFlowFragment = null;
        }
        return baseAccountFlowFragment.getEnterFrom();
    }

    public final String getEnterMethod() {
        BaseAccountFlowFragment baseAccountFlowFragment = this.mParentFragment;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParentFragment");
            baseAccountFlowFragment = null;
        }
        return baseAccountFlowFragment.getEnterMethod();
    }

    public final String getPanelType() {
        BaseAccountFlowFragment baseAccountFlowFragment = this.mParentFragment;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParentFragment");
            baseAccountFlowFragment = null;
        }
        return baseAccountFlowFragment.getPanelType();
    }

    public final BaseAccountFlowFragment getParentAccountFlowFragment() {
        BaseAccountFlowFragment baseAccountFlowFragment = this.mParentFragment;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParentFragment");
            return null;
        }
        return baseAccountFlowFragment;
    }

    public final String getSuggestMethod() {
        BaseAccountFlowFragment baseAccountFlowFragment = this.mParentFragment;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParentFragment");
            baseAccountFlowFragment = null;
        }
        return baseAccountFlowFragment.getSuggestMethod();
    }

    public boolean onBackPressed() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.mView = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Fragment parentFragment = getParentFragment();
        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment");
        this.mParentFragment = (BaseAccountFlowFragment) parentFragment;
        this.mViewModel = (M) createViewModel();
        init();
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireActivity(), R.style.__res_0x7f120635);
        dialog.setCanceledOnTouchOutside(cancelable());
        return dialog;
    }

    public void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtToast.makeNeutralToast(getContext(), message).show();
    }

    public final void appendCommonParams(C793650Uy0 builder, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        BaseAccountFlowFragment baseAccountFlowFragment = this.mParentFragment;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParentFragment");
            baseAccountFlowFragment = null;
        }
        baseAccountFlowFragment.appendCommonParams(builder, map);
    }

    public final void notifyResult(Bundle bundle, int i) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        BaseAccountFlowFragment baseAccountFlowFragment = this.mParentFragment;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParentFragment");
            baseAccountFlowFragment = null;
        }
        baseAccountFlowFragment.notifyResult(bundle, i);
    }

    public final void resetHelpButton(TextView textView, boolean z) {
        BaseAccountFlowFragment baseAccountFlowFragment = this.mParentFragment;
        if (baseAccountFlowFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParentFragment");
            baseAccountFlowFragment = null;
        }
        baseAccountFlowFragment.RV(textView);
        if (z && textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, 378));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AccountHeaderView accountHeaderView = (AccountHeaderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.header_view);
        this.headerView = accountHeaderView;
        if (accountHeaderView != null) {
            BaseAccountFlowFragment baseAccountFlowFragment = this.mParentFragment;
            if (baseAccountFlowFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mParentFragment");
                baseAccountFlowFragment = null;
            }
            accountHeaderView.LIZIZ(baseAccountFlowFragment, LeftAreaType.UNKNOWN, RightAreaType.UNKNOWN);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.mView == null) {
            this.mView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
        }
        this.isViewValid = true;
        return this.mView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void appendCommonParams$default(BaseAccountFlowDialog baseAccountFlowDialog, C793650Uy0 c793650Uy0, HashMap map, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                map = null;
            }
            baseAccountFlowDialog.appendCommonParams(c793650Uy0, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendCommonParams");
    }

    public static /* synthetic */ void notifyResult$default(BaseAccountFlowDialog baseAccountFlowDialog, Bundle bundle, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 1;
            }
            baseAccountFlowDialog.notifyResult(bundle, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyResult");
    }

    public static /* synthetic */ void resetHelpButton$default(BaseAccountFlowDialog baseAccountFlowDialog, TextView textView, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = true;
            }
            baseAccountFlowDialog.resetHelpButton(textView, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resetHelpButton");
    }
}
