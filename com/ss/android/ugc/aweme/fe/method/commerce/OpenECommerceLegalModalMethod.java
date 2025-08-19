package com.ss.android.ugc.aweme.fe.method.commerce;

import X.C1027220cjF;
import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class OpenECommerceLegalModalMethod extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        Activity activity;
        if (jSONObject == null || (activity = ViewUtils.getActivity(getActContext())) == null) {
            return;
        }
        C1027220cjF.LIZIZ().checkLawHint(activity, jSONObject.optLong("promotion_source", -1L), new ALambdaS939S0100000_2(iReturn, 34));
    }
}
