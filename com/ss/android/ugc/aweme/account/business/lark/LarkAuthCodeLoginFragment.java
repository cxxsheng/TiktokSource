package com.ss.android.ugc.aweme.account.business.lark;

import X.C0V05;
import Y.AActionS583S0100000_19;
import Y.ACListenerS252S0200000_19;
import Y.ACListenerS546S0100000_19;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class LarkAuthCodeLoginFragment extends BaseAccountLoginFragment {
    public final Step R = Step.LARK_AUTH_CODE_LOGIN;
    public String S = "";
    public final Lazy T = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 126));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int OV() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "LarkAuthCodeLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d037d;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/lark/LarkAuthCodeLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LarkAuthCodeLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.R;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void GV() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.LARK_AUTH_CODE_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtToast.makeNeutralToast(getContext(), message, 1).show();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("login_auth_code")) == null) {
            string = "";
        }
        this.S = string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("authCode: ");
        sb.append(this.S);
        AccountLog.LIZJ("LarkAuthCodeLoginFragment", StringBuilderCache.release(sb));
        String str = this.S;
        if (str != null && str.length() != 0 && NetworkUtils.isNetworkAvailable(getContext())) {
            Dialog dialog = (Dialog) this.T.getValue();
            if (dialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialog);
            }
            NetworkHelper.LJIILL(this, new C0V05(this.S, null, 6)).doOnComplete(new AActionS583S0100000_19(this, 1)).LJIIL();
            return;
        }
        DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f1101bd).show();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (i != 2086) {
            if (i != 4014) {
                return false;
            }
            DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
            builder.setMessage(errorMsg);
            builder.setPositiveButton(R.string.__res_0x7f111e60, new ACListenerS252S0200000_19(extra, this, 3));
            builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS546S0100000_19(this, 5));
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0VHr
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            });
            builder.create().showDmtDialog().setCanceledOnTouchOutside(false);
            return true;
        }
        DmtDialog.Builder builder2 = new DmtDialog.Builder(getContext());
        builder2.setMessage(errorMsg);
        builder2.setPositiveButton(R.string.__res_0x7f110888, new ACListenerS546S0100000_19(this, 6));
        builder2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0VHs
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        });
        builder2.create().showDmtDialog().setCanceledOnTouchOutside(false);
        return true;
    }
}
