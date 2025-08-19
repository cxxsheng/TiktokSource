package com.bytedance.xbridge.cn.gen;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_updateGecko {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fKI
            public long a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "updateGecko";
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final void setProviderFactory(XContextProviderFactory xContextProviderFactory) {
                setContextProviderFactory(xContextProviderFactory);
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (SystemClock.elapsedRealtime() - this.a < 600000) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("errorCode", 1);
                    C639802Uv.LIZ(callback, 0, "interval", jSONObject);
                    return;
                }
                String strOptString = XCollectionsKt.optString(params, "group", "");
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = "default";
                }
                final String strOptString2 = XCollectionsKt.optString(params, "channel", "");
                boolean zOptBoolean = XCollectionsKt.optBoolean(params, "is_enable_throttle", true);
                if (GoldBoosterDowngradeImpl.LIZ() != null) {
                    String strLIZ = C1532150pre.LJ.LIZ();
                    GeckoUpdateListener geckoUpdateListener = new GeckoUpdateListener() { // from class: X.02Uu
                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onLocalNewestVersion(LocalPackageModel localPackageModel) throws JSONException {
                            super.onLocalNewestVersion(localPackageModel);
                            XBridgeMethod.Callback callback2 = callback;
                            JSONObject jSONObject2 = new JSONObject();
                            if (localPackageModel != null) {
                                jSONObject2.put("version", localPackageModel.getLatestVersion());
                                jSONObject2.put("channel", localPackageModel.getChannel());
                            }
                            C639802Uv.LIZ(callback2, 1, "already newest", jSONObject2);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) throws JSONException {
                            String message;
                            super.onCheckServerVersionFail(map, th);
                            XBridgeMethod.Callback callback2 = callback;
                            JSONObject jSONObject2 = new JSONObject();
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            jSONObject2.put("errorMsg", message);
                            C639802Uv.LIZ(callback2, 0, "check fail", jSONObject2);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
                            super.onCheckServerVersionSuccess(map, map2);
                            if (map2 == null || map2.size() == 0) {
                                C639802Uv.LIZ(callback, 1, "no_need_update", new JSONObject());
                            }
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateFailed(String resultChannel, Throwable th) throws JSONException {
                            Intrinsics.checkNotNullParameter(resultChannel, "resultChannel");
                            if (Intrinsics.areEqual(resultChannel, strOptString2)) {
                                XBridgeMethod.Callback callback2 = callback;
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("errorCode", 0);
                                jSONObject2.put("errorMsg", String.valueOf(th));
                                C639802Uv.LIZ(callback2, 0, "fail", jSONObject2);
                            }
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateSuccess(String resultChannel, long j) throws JSONException {
                            Intrinsics.checkNotNullParameter(resultChannel, "resultChannel");
                            if (Intrinsics.areEqual(resultChannel, strOptString2)) {
                                XBridgeMethod.Callback callback2 = callback;
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("version", j);
                                C639802Uv.LIZ(callback2, 1, "success", jSONObject2);
                            }
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onCheckRequestIntercept(int i, Map<String, List<Pair<String, Long>>> map, Throwable th) throws JSONException {
                            String message;
                            super.onCheckRequestIntercept(i, map, th);
                            XBridgeMethod.Callback callback2 = callback;
                            JSONObject jSONObject2 = new JSONObject();
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            jSONObject2.put("errorMsg", message);
                            C639802Uv.LIZ(callback2, 0, "request repeat", jSONObject2);
                        }
                    };
                    GeckoClient normalGeckoXClient = GeckoUtils.getNormalGeckoXClient();
                    if (TextUtils.isEmpty(strOptString2)) {
                        normalGeckoXClient.checkUpdateMulti(strOptString, geckoUpdateListener);
                    } else {
                        HashMap map = new HashMap();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new CheckRequestBodyModel.TargetChannel(strOptString2));
                        map.put(strLIZ, arrayList);
                        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                        optionCheckUpdateParams.setListener(geckoUpdateListener);
                        optionCheckUpdateParams.setEnableThrottle(zOptBoolean);
                        normalGeckoXClient.checkUpdateMulti(strOptString, map, optionCheckUpdateParams);
                    }
                    this.a = SystemClock.elapsedRealtime();
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("errorCode", 0);
                C639802Uv.LIZ(callback, 0, "fail", jSONObject2);
            }
        };
    }
}
