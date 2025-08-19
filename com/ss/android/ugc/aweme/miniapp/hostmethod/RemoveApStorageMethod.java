package com.ss.android.ugc.aweme.miniapp.hostmethod;

import android.app.Application;
import com.bytedance.android.lotus.LotusService;
import com.bytedance.android.lotus.service.LotusServiceImpl;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.miniapp.hostmethod.GetApStorageMethod;
import com.ss.android.ugc.aweme.miniapp.utils.MiniApMapUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class RemoveApStorageMethod extends BdpHostMethod {
    public RemoveApStorageMethod() {
        super("removeApStorage");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams params, BdpHostMethodCallback callback) {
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
                    GetApStorageMethod.LIZ.getClass();
                    sb.append(GetApStorageMethod.Companion.LIZ(appId));
                    sb.append('_');
                    sb.append(strOptString);
                    String strRelease = StringBuilderCache.release(sb);
                    String strOptString2 = params.getParams().optString("key", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    lotusServiceLIZ.removeStorageItem(applicationContext2, strRelease, strOptString2);
                    callback.onResponse(buildOk(new JSONObject()));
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
