package com.ss.android.ugc.aweme.openplatform_ofg_impl.p031native.service;

import X.C1522940pcn;
import X.C1522950pco;
import X.C1522960pcp;
import X.C1522970pcq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.IOpenForGoodNativeService;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class OpenForGoodNativeServiceImpl implements IOpenForGoodNativeService {
    public static volatile OpenForGoodNativeServiceImpl LIZIZ;

    public static OpenForGoodNativeServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (OpenForGoodNativeServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new OpenForGoodNativeServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.IOpenForGoodNativeService
    public final void LIZ(OfgToken token, String scope) throws JSONException, OfgException {
        String appId;
        boolean z;
        String[] strArrLIZ;
        String appId2 = "";
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(scope, "scope");
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1522960pcp c1522960pcp = C1522950pco.LIZ;
        C1522960pcp c1522960pcp2 = (C1522960pcp) settingsManager.getValueSafely("open_for_good_native_interceptor_config", C1522960pcp.class, c1522960pcp);
        if (c1522960pcp2 != null) {
            c1522960pcp = c1522960pcp2;
        }
        if (c1522960pcp.LIZIZ()) {
            try {
                if (token.isValid()) {
                    C1522970pcq[] c1522970pcqArrLIZ = c1522960pcp.LIZ();
                    if (c1522970pcqArrLIZ != null) {
                        int length = c1522970pcqArrLIZ.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                break;
                            }
                            C1522970pcq c1522970pcq = c1522970pcqArrLIZ[i];
                            if (Intrinsics.areEqual(c1522970pcq.LIZJ(), scope)) {
                                String[] strArrLIZIZ = c1522970pcq.LIZIZ();
                                if (strArrLIZIZ == null || !ArraysKt___ArraysKt.contains(strArrLIZIZ, token.getClientKey().name())) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (!z) {
                                    if ((token instanceof OfgAppIdToken) && (strArrLIZ = c1522970pcq.LIZ()) != null && ArraysKt___ArraysKt.contains(strArrLIZ, ((OfgAppIdToken) token).getAppId())) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("open platform authorize failed: appId ");
                                        sb.append(((OfgAppIdToken) token).getAppId());
                                        sb.append(" is in blackList with scope ");
                                        sb.append(scope);
                                        throw new OfgException(StringBuilderCache.release(sb));
                                    }
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("open platform authorize failed: clientKey ");
                                    sb2.append(token.getClientKey());
                                    sb2.append(" is in blackList with scope ");
                                    sb2.append(scope);
                                    throw new OfgException(StringBuilderCache.release(sb2));
                                }
                            } else {
                                i++;
                            }
                        }
                    }
                    String strName = token.getClientKey().name();
                    if (token instanceof OfgAppIdToken) {
                        appId2 = ((OfgAppIdToken) token).getAppId();
                    }
                    C1522940pcn.LIZJ(scope, strName, appId2, true);
                    return;
                }
                throw new OfgException("open platform authorize failed: token is invalid");
            } catch (OfgException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope5.nat23.se.ope131", "oppla1aut5", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                String clientKey = token.getClientKey().name();
                boolean z2 = token instanceof OfgAppIdToken;
                if (!z2) {
                    appId = "";
                } else {
                    appId = ((OfgAppIdToken) token).getAppId();
                }
                Intrinsics.checkNotNullParameter(clientKey, "clientKey");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("scope", scope);
                    jSONObject.put("clientKey", clientKey);
                    if (appId == null) {
                        appId = "";
                    }
                    jSONObject.put("appId", appId);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ope5.ut.EventHelper", "sendNativeInvokeErrorEvent", "org/json/JSONException", ProfileManager.VERSION);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("openplatform_ofg_native_invoke_err", jSONObject, "com.ss.android.ugc.aweme.openplatform_ofg_impl.utils.EventHelper", "com.ss.android.ugc.aweme.openplatform_ofg_impl.utils.EventHelper", "sendNativeInvokeErrorEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                String strName2 = token.getClientKey().name();
                if (z2) {
                    appId2 = ((OfgAppIdToken) token).getAppId();
                }
                C1522940pcn.LIZJ(scope, strName2, appId2, false);
                throw e;
            }
        }
    }
}
