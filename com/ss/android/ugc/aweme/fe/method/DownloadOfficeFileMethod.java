package com.ss.android.ugc.aweme.fe.method;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class DownloadOfficeFileMethod extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public DownloadOfficeFileMethod(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        Activity activity;
        if (jSONObject == null || iReturn == null) {
            return;
        }
        Context actContext = getActContext();
        if ((actContext instanceof Activity) && (activity = (Activity) actContext) != null) {
            IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
            String strOptString = jSONObject.optString("download_url");
            if (strOptString == null) {
                strOptString = "";
            }
            iEnterpriseServiceLJJJJLL.LJJJ(activity, strOptString, jSONObject.optString("directory"), jSONObject.optString("sub_directory"), jSONObject.optString("download_loading_title"), jSONObject.optJSONObject("download_params"), jSONObject.optBoolean("no_toast", false), jSONObject.optBoolean("no_process", false), new ALambdaS932S0100000_48(iReturn, 108), new ALambdaS869S0100000_38(iReturn, 231), jSONObject.optString("download_host"));
        }
    }
}
