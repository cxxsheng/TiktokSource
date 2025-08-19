package com.ss.android.ugc.aweme.miniapp.hostmethod;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService;
import com.bytedance.bdp.serviceapi.hostimpl.im.BdpDouYinOpenAuthRequest;
import com.bytedance.bdp.serviceapi.hostimpl.im.ShowDouYinOpenAuthListener;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShowOpenAuthHalfMethod extends BdpHostMethod {
    public ShowOpenAuthHalfMethod() {
        super("showDouyinOpenAuthHalf");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams params, final BdpHostMethodCallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strOptString = params.getParams().optString("clientKey");
        String strOptString2 = params.getParams().optString("scopes");
        final String strOptString3 = params.getParams().optString("state");
        String strOptString4 = params.getParams().optString("optionalScope0");
        String strOptString5 = params.getParams().optString("optionalScope1");
        String strOptString6 = params.getParams().optString("verifyScope");
        String strOptString7 = params.getParams().optString("commentId");
        Intrinsics.checkNotNull(strOptString);
        Intrinsics.checkNotNull(strOptString2);
        BdpDouYinOpenAuthRequest bdpDouYinOpenAuthRequest = new BdpDouYinOpenAuthRequest(strOptString, strOptString3, strOptString2, strOptString4, strOptString5, strOptString6, strOptString7, false, null);
        BdpAuthPrivateMsgService bdpAuthPrivateMsgService = (BdpAuthPrivateMsgService) BdpManager.getInst().getService(BdpAuthPrivateMsgService.class);
        Activity activity = params.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        bdpAuthPrivateMsgService.showDouYinOpenAuthHalf(activity, bdpDouYinOpenAuthRequest, new ShowDouYinOpenAuthListener() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.ShowOpenAuthHalfMethod.callAsync.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.im.ShowDouYinOpenAuthListener
            public final void onFail(int i, String errorMsg) throws JSONException {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("authErrCode", i);
                jSONObject.put("authErrMsg", errorMsg);
                if (ExtensionsKt.isNotNullOrEmpty(strOptString3)) {
                    jSONObject.put("state", strOptString3);
                }
                callback.onResponse(BdpHostMethodResult.Builder.createFail(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.im.ShowDouYinOpenAuthListener
            public final void onSuccess(String grantedPermissions, String authCode, boolean z) throws JSONException {
                Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
                Intrinsics.checkNotNullParameter(authCode, "authCode");
                BdpHostMethodCallback bdpHostMethodCallback = callback;
                BdpHostMethodResult.Builder builderCreateOk = BdpHostMethodResult.Builder.createOk();
                builderCreateOk.appendResponseData("authCode", authCode);
                builderCreateOk.appendResponseData("grantPermissions", grantedPermissions);
                bdpHostMethodCallback.onResponse(builderCreateOk.build());
            }
        });
    }
}
