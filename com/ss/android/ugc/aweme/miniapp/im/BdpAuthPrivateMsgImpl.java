package com.ss.android.ugc.aweme.miniapp.im;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService;
import com.bytedance.bdp.serviceapi.hostimpl.im.BdpDouYinOpenAuthRequest;
import com.bytedance.bdp.serviceapi.hostimpl.im.IAuthPrivateMsgCallback;
import com.bytedance.bdp.serviceapi.hostimpl.im.ShowDouYinOpenAuthListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.miniapp.hostmethod.open.OpenPlatformMethodManager;
import com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.miniapp_api.listener.OpenPlatformMethodListener;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpAuthPrivateMsgImpl implements BdpAuthPrivateMsgService {
    public static final Companion Companion = new Companion(0);

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }

        public final void onFail(AsyncIpcHandler asyncIpcHandler, int i, String errMsg) {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            Bundle bundle = new Bundle();
            bundle.putString("result", "fail");
            bundle.putInt("authErrCode", i);
            bundle.putString("authErrMsg", errMsg);
            if (asyncIpcHandler != null) {
                asyncIpcHandler.callback(bundle);
            }
        }

        public final void onSuccess(AsyncIpcHandler asyncIpcHandler, String grantScopes, String authCode, boolean z) {
            Intrinsics.checkNotNullParameter(grantScopes, "grantScopes");
            Intrinsics.checkNotNullParameter(authCode, "authCode");
            Bundle bundle = new Bundle();
            bundle.putString("result", "success");
            bundle.putString("authCode", authCode);
            bundle.putString("grantPermissions", grantScopes);
            bundle.putBoolean("with_privacy_agreement", z);
            if (asyncIpcHandler != null) {
                asyncIpcHandler.callback(bundle);
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService
    public final void showDouYinOpenAuthHalf(Activity activity, BdpDouYinOpenAuthRequest request, final ShowDouYinOpenAuthListener showDouYinOpenAuthListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(request, "request");
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 14);
        intent.putExtra("open_auth_request", GsonProtectorUtils.toJson(new Gson(), request));
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.im.BdpAuthPrivateMsgImpl.showDouYinOpenAuthHalf.1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                if (bundle != null) {
                    String string = bundle.getString("result");
                    String str = "";
                    if (string != null) {
                        int iHashCode = string.hashCode();
                        if (iHashCode != -1867169789) {
                            if (iHashCode == 3135262 && string.equals("fail")) {
                                int i = bundle.getInt("authErrCode");
                                String string2 = bundle.getString("authErrMsg");
                                ShowDouYinOpenAuthListener showDouYinOpenAuthListener2 = showDouYinOpenAuthListener;
                                if (showDouYinOpenAuthListener2 != null) {
                                    if (string2 != null) {
                                        str = string2;
                                    }
                                    showDouYinOpenAuthListener2.onFail(i, str);
                                    return;
                                }
                                return;
                            }
                        } else if (string.equals("success")) {
                            String string3 = bundle.getString("authCode");
                            String string4 = bundle.getString("grantPermissions");
                            boolean z = bundle.getBoolean("with_privacy_agreement");
                            ShowDouYinOpenAuthListener showDouYinOpenAuthListener3 = showDouYinOpenAuthListener;
                            if (showDouYinOpenAuthListener3 == null) {
                                return;
                            }
                            if (string4 == null) {
                                string4 = "";
                            }
                            if (string3 != null) {
                                str = string3;
                            }
                            showDouYinOpenAuthListener3.onSuccess(string4, str, z);
                            return;
                        }
                    }
                    ShowDouYinOpenAuthListener showDouYinOpenAuthListener4 = showDouYinOpenAuthListener;
                    if (showDouYinOpenAuthListener4 == null) {
                        return;
                    }
                    showDouYinOpenAuthListener4.onFail(-1, "");
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10010);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService
    public final void joinGroup(Activity activity, String str, boolean z, String schema) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 20);
        intent.putExtra("isHalfPage", z);
        intent.putExtra("micro_app_id", str);
        if (!z) {
            intent.addFlags(268435456);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(schema);
            sb.append("&finish_activity=1");
            schema = StringBuilderCache.release(sb);
        }
        intent.putExtra("schema", schema);
        BdpPool.runOnMain(new ALambdaS560S0200000_35(activity, intent, 55));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService
    public final void authPrivateMsg(Activity activity, String str, String str2, HashMap<String, String> map, String str3, String str4, String str5, final IAuthPrivateMsgCallback iAuthPrivateMsgCallback) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((str != null && str.length() == 0) || (str2 != null && str2.length() == 0)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("openErrCode", 20002);
            jSONObject.putOpt("openErrMsg", "params error");
            if (iAuthPrivateMsgCallback != null) {
                iAuthPrivateMsgCallback.onResult(false, 20002, "params error", jSONObject);
                return;
            }
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("clientKey", str);
        jSONObject2.putOpt("openId", str2);
        jSONObject2.putOpt("imExtra", str3);
        jSONObject2.putOpt(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str4);
        jSONObject2.putOpt("query", str5);
        JSONObject jSONObject3 = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject3.putOpt(entry.getKey(), entry.getValue());
            }
        }
        jSONObject2.put("mob", jSONObject3);
        OpenPlatformMethodManager.LIZ(OpenPlatformMethodManager.INSTANCE, activity, jSONObject2, new OpenPlatformMethodListener() { // from class: com.ss.android.ugc.aweme.miniapp.im.BdpAuthPrivateMsgImpl.authPrivateMsg.2
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OpenPlatformMethodListener
            public final void onResult(boolean z, int i, String str6, JSONObject jSONObject4) throws JSONException {
                String str7;
                if (jSONObject4 == null) {
                    jSONObject4 = new JSONObject();
                }
                jSONObject4.putOpt("openErrCode", Integer.valueOf(i));
                if (str6 == null) {
                    str7 = "";
                } else {
                    str7 = str6;
                }
                jSONObject4.putOpt("openErrMsg", str7);
                IAuthPrivateMsgCallback iAuthPrivateMsgCallback2 = iAuthPrivateMsgCallback;
                if (iAuthPrivateMsgCallback2 != null) {
                    iAuthPrivateMsgCallback2.onResult(z, i, str6, jSONObject4);
                }
            }
        });
    }
}
