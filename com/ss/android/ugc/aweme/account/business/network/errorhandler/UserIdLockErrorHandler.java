package com.ss.android.ugc.aweme.account.business.network.errorhandler;

import X.C0V73;
import X.C800210VKm;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class UserIdLockErrorHandler extends C0V73 {
    public final String LIZIZ;
    public final JSONObject LIZJ;

    @Override // X.C0V73
    public final boolean LIZ() {
        Context context = this.LIZ.getContext();
        if (context != null) {
            C800210VKm c800210VKm = C800210VKm.LIZ;
            String str = this.LIZIZ;
            JSONObject jSONObject = this.LIZJ;
            ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(this, 186);
            c800210VKm.getClass();
            C800210VKm.LIZIZ(context, str, jSONObject, aLambdaS850S0100000_19);
        }
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity != null) {
            Intent intent = new Intent();
            intent.putExtra("error_code", 2003);
            intent.putExtra(MiPushMessage.KEY_DESC, this.LIZIZ);
            activity.setResult(0, intent);
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserIdLockErrorHandler(BaseAccountFlowFragment fragment, String errorMsg, JSONObject jSONObject) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZIZ = errorMsg;
        this.LIZJ = jSONObject;
    }
}
