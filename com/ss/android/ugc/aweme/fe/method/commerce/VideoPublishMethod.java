package com.ss.android.ugc.aweme.fe.method.commerce;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS17S1400000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class VideoPublishMethod extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public VideoPublishMethod(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        String strOptString;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", -1);
        if (jSONObject != null && (strOptString = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) != null) {
            boolean zIsEmpty = TextUtils.isEmpty(strOptString);
            if (!zIsEmpty) {
                jSONObject2.put(MiPushCommandMessage.KEY_REASON, "path should not be empty");
            }
            if (!zIsEmpty) {
                if (!FileUtils.LIZ(strOptString)) {
                    jSONObject2.put(MiPushCommandMessage.KEY_REASON, "filePath doesn't exists");
                } else {
                    Context actContext = getActContext();
                    if (actContext == null) {
                        return;
                    }
                    AsyncResult<R> asyncResultExecute = IExternalService.Companion.asyncSpi(null).execute(AFLambdaS365S0000000_12.get$arr$(265));
                    asyncResultExecute.onSuccess(new ALambdaS17S1400000_12(strOptString, jSONObject, actContext, jSONObject2, iReturn, 1));
                    asyncResultExecute.onFailure(new ALambdaS485S0200000_12(iReturn, jSONObject2, 109));
                    return;
                }
            }
        }
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject2);
        }
    }
}
