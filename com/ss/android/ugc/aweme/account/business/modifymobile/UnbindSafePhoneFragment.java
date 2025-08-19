package com.ss.android.ugc.aweme.account.business.modifymobile;

import X.C0V30;
import X.C0X1W;
import Y.AActionS583S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class UnbindSafePhoneFragment extends BaseAccountFlowFragment {
    public DmtLoadingDialog L;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int OV() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "UnbindSafePhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/modifymobile/UnbindSafePhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "UnbindSafePhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(context);
            dmtLoadingDialog.setCanceledOnTouchOutside(false);
            this.L = dmtLoadingDialog;
        }
        C0X1W.LIZJ(this.L);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("ticket")) == null) {
            string = "";
        }
        NetworkHelper.LJJJJ(this, Scene.VERIFY_CREDENTIAL, Step.VERIFY_CURRENT_MOBILE_CODES, string, "").doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 119), 46)).doOnComplete(new AActionS583S0100000_19(this, 8)).LJIIL();
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        DmtToast.makeNeutralToast(getContext(), errorMsg, 3000).show();
        AccountMobHelper.LJFF(getEnterFrom(), AccountMobHelper.LIZLLL(), "sms_bind", "second", "delete_origin_bind", 1, false, i, errorMsg, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0V30.LIZIZ(activity).postValue(new Bundle());
        }
        return true;
    }
}
