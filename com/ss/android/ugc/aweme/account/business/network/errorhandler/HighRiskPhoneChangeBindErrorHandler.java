package com.ss.android.ugc.aweme.account.business.network.errorhandler;

import X.C0V73;
import X.C1247404nd;
import X.C795810V3o;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountConfirmBottomDialog;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS17S3100000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class HighRiskPhoneChangeBindErrorHandler extends C0V73 {
    public final String LIZIZ;
    public final Scene LIZJ;
    public final Step LIZLLL;
    public final JSONObject LJ;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0V73
    public final boolean LIZ() {
        final BaseAccountFlowActivity baseAccountFlowActivity;
        String string;
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity instanceof BaseAccountFlowActivity) {
            baseAccountFlowActivity = (BaseAccountFlowActivity) activity;
        } else {
            baseAccountFlowActivity = null;
        }
        if (baseAccountFlowActivity == null || baseAccountFlowActivity.isFinishing()) {
            return false;
        }
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
        if (!(baseAccountFlowFragment instanceof ModifyMobileInputPhoneFragment) || !Intrinsics.areEqual(baseAccountFlowFragment, baseAccountFlowActivity.d4()) || this.LJ == null) {
            return false;
        }
        String strLIZIZ = PhoneNumberUtil.LIZIZ((PhoneNumberUtil.PhoneNumber) C795810V3o.LIZIZ(baseAccountFlowActivity).getValue());
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
        String strLIZIZ2 = PhoneNumberUtil.LIZIZ((PhoneNumberUtil.PhoneNumber) C795810V3o.LIZ(baseAccountFlowActivity).getValue());
        Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "formatNumber(...)");
        Bundle arguments = this.LIZ.getArguments();
        if (arguments == null || (string = arguments.getString("ticket")) == null) {
            string = "";
        }
        if (strLIZIZ2.length() == 0) {
            DmtToast.makeNeutralToast(baseAccountFlowActivity, this.LIZIZ).show();
            return false;
        }
        if (strLIZIZ.length() == 0 && string.length() == 0) {
            DmtToast.makeNeutralToast(baseAccountFlowActivity, this.LIZIZ).show();
            return false;
        }
        String title = this.LJ.optString(MiPushMessage.KEY_TITLE);
        String message = this.LJ.optString(MiPushMessage.KEY_DESC);
        if (title == null || title.length() == 0) {
            title = this.LIZ.getString(R.string.__res_0x7f11088d);
        }
        if (message == null || message.length() == 0) {
            message = this.LIZ.getString(R.string.__res_0x7f110855);
        }
        final C1247404nd c1247404nd = new C1247404nd(baseAccountFlowActivity);
        Intrinsics.checkNotNullParameter(title, "title");
        c1247404nd.LIZIZ = title;
        Intrinsics.checkNotNullParameter(message, "message");
        c1247404nd.LIZJ = message;
        AFLambdaS317S0000000_19 onClick = AFLambdaS317S0000000_19.get$arr$(226);
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        c1247404nd.LJ = onClick;
        c1247404nd.LJI.put(1, TuplesKt.to(Integer.valueOf(R.string.__res_0x7f110842), new ALambdaS850S0100000_19(this, 185)));
        c1247404nd.LJI.put(0, TuplesKt.to(Integer.valueOf(R.string.__res_0x7f11085e), new ALambdaS17S3100000_19(this, strLIZIZ2, string, strLIZIZ, 1)));
        c1247404nd.LJFF = new ALambdaS903S0100000_19(this, 161);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0V1g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1247404nd c1247404nd2 = c1247404nd;
                c1247404nd2.getClass();
                AccountConfirmBottomDialog accountConfirmBottomDialog = new AccountConfirmBottomDialog(c1247404nd2);
                BaseAccountFlowFragment baseAccountFlowFragmentD4 = baseAccountFlowActivity.d4();
                if ((baseAccountFlowFragmentD4 instanceof ModifyMobileInputPhoneFragment) && baseAccountFlowFragmentD4 != null) {
                    C0X1W.LIZJ(accountConfirmBottomDialog);
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    c793650Uy0.LJFF("enter_from", "change_phone");
                    c793650Uy0.LJFF("params_for_special", "uc_login");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("security_advance_alert_popup_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.network.errorhandler.HighRiskPhoneChangeBindErrorHandler", "com.ss.android.ugc.aweme.account.business.network.errorhandler.HighRiskPhoneChangeBindErrorHandler$handle$1", "run", "()V", "0");
                }
            }
        });
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HighRiskPhoneChangeBindErrorHandler(BaseAccountFlowFragment fragment, String errorMsg, Scene scene, Step step, JSONObject jSONObject) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZIZ = errorMsg;
        this.LIZJ = scene;
        this.LIZLLL = step;
        this.LJ = jSONObject;
    }
}
