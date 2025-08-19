package com.ss.android.ugc.aweme.account.web.jsbridge;

import X.C808270VgU;
import X.C808310VgY;
import X.C808390Vgg;
import X.C808400Vgh;
import X.C808420Vgj;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.vcd.Vcd;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class ShowVcdAccountDialogMethod extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowVcdAccountDialogMethod(WeakReference<Context> context, IESJsBridge jsBridge) {
        super(jsBridge);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        C808390Vgg c808390VggLIZ;
        C808310VgY c808310VgY = (C808310VgY) GsonUtil.fromJson(String.valueOf(jSONObject), C808310VgY.class);
        C808420Vgj c808420Vgj = null;
        if (c808310VgY != null && (c808390VggLIZ = c808310VgY.LIZ()) != null && c808390VggLIZ.LIZ() != null && c808390VggLIZ.LJFF() != 0) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                return;
            }
            int iLJFF = c808390VggLIZ.LJFF();
            String strLIZIZ = c808310VgY.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            C808400Vgh c808400Vgh = new C808400Vgh(0, "", iLJFF, 0, null, null, null, null, null, new C808270VgU("", strLIZIZ, 0, 0, null), 0);
            C808420Vgj c808420VgjLIZ = c808390VggLIZ.LIZ();
            if (c808420VgjLIZ != null) {
                c808420Vgj = c808420VgjLIZ;
            }
            Vcd.LIZ().LJII(currentActivity, c808420Vgj, c808400Vgh, new ALambdaS903S0100000_19(iReturn, 402));
            return;
        }
        if (iReturn != null) {
            iReturn.onFailed(1, "Invalid params, cannot show popup");
        }
    }
}
