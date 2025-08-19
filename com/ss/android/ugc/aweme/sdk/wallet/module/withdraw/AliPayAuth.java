package com.ss.android.ugc.aweme.sdk.wallet.module.withdraw;

import X.InterfaceC19857112fu;
import android.app.Activity;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.alipay.sdk.app.AuthTask;
import com.ss.android.ugc.aweme.sdk.wallet.module.withdraw.AliPayAuth;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AliPayAuth implements IAuth {
    private int checkAuthResult(String str) {
        return AliPayApiImpl.checkBindResult(1, 0, str).status_code;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ JSONObject lambda$auth$0(Activity activity, String str) throws JSONException {
        int iCheckAuthResult = checkAuthResult(new AuthTask(activity).auth(str, true));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("auth_result", iCheckAuthResult);
        return jSONObject;
    }

    public static /* synthetic */ Void lambda$auth$1(InterfaceC19857112fu interfaceC19857112fu, Task task) {
        if (task.isCompleted()) {
            interfaceC19857112fu.onSuccess((JSONObject) task.getResult());
            return null;
        }
        interfaceC19857112fu.onFail(task.getError());
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sdk.wallet.module.withdraw.IAuth
    public void auth(Context context, final String str, final InterfaceC19857112fu interfaceC19857112fu) {
        final Activity activity;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            Task.callInBackground(new Callable() { // from class: X.12g1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.lambda$auth$0(activity, str);
                }
            }).continueWith(new Continuation() { // from class: X.12g0
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    return AliPayAuth.lambda$auth$1(interfaceC19857112fu, task);
                }
            });
        } else {
            interfaceC19857112fu.onFail(new Exception("context is null"));
        }
    }
}
