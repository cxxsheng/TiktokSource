package com.ss.android.ugc.aweme.miniapp.hostmethod;

import android.app.Application;
import android.os.Bundle;
import com.bytedance.android.lotus.LotusService;
import com.bytedance.android.lotus.service.LotusServiceImpl;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.miniapp.utils.MiniApMapUtils;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class GetApStorageMethod extends BdpHostMethod {
    public static final Companion LIZ = new Companion(0);

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }

        public static String LIZ(String appId) {
            String string;
            Intrinsics.checkNotNullParameter(appId, "appId");
            Bundle userInfo = HostProcessBridge.getUserInfo(appId);
            if (userInfo != null && (string = userInfo.getString("userId")) != null) {
                return string;
            }
            return "";
        }
    }

    public GetApStorageMethod() {
        super("getApStorage");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams params, BdpHostMethodCallback callback) throws JSONException {
        LotusService lotusServiceLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object appContext = params.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
        BdpAppContext bdpAppContext = (BdpAppContext) appContext;
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        String strOptString = params.getParams().optString("appId", "");
        if (appId.length() != 0) {
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() != 0) {
                MiniApMapUtils miniApMapUtils = MiniApMapUtils.LIZ;
                Application applicationContext = bdpAppContext.getApplicationContext();
                miniApMapUtils.getClass();
                if (MiniApMapUtils.LIZ(applicationContext, appId, strOptString)) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(LotusService.class, false);
                    if (serviceFromMap != null) {
                        lotusServiceLIZ = (LotusService) serviceFromMap;
                    } else {
                        lotusServiceLIZ = LotusServiceImpl.LIZ();
                    }
                    Application applicationContext2 = bdpAppContext.getApplicationContext();
                    StringBuilder sb = StringBuilderCache.get();
                    LIZ.getClass();
                    sb.append(Companion.LIZ(appId));
                    sb.append('_');
                    sb.append(strOptString);
                    String strRelease = StringBuilderCache.release(sb);
                    String strOptString2 = params.getParams().optString("key", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String storageItem = lotusServiceLIZ.getStorageItem(applicationContext2, strRelease, strOptString2);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("data", storageItem);
                    callback.onResponse(buildOk(jSONObject));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mini app:");
                sb2.append(appId);
                sb2.append(" has no permission for apId:");
                sb2.append(strOptString);
                callback.onResponse(buildFail(StringBuilderCache.release(sb2)));
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("invalid params, miniAppId:");
        sb3.append(appId);
        sb3.append(", apId:");
        sb3.append(strOptString);
        callback.onResponse(buildFail(StringBuilderCache.release(sb3)));
    }
}
