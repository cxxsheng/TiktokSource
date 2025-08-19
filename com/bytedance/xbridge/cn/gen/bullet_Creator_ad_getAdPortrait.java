package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.base.IPreLoadServiceKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.portrait.api.PortraitType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rank.api.feature.IAdFeatureService;
import com.ss.android.ugc.aweme.rank.impl.feature.AdFeatureServiceImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class bullet_Creator_ad_getAdPortrait {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.13E8
            public long a;

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "ad.getAdPortrait";
            }

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = -1L;
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
                C19931012rp c19931012rp;
                String string;
                String string2;
                Map mutableMap;
                Object obj;
                String string3;
                Object objCreateFailure;
                Object obj2;
                String string4;
                String string5;
                Aweme aweme;
                String aid;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                this.a = System.currentTimeMillis();
                String strOptString = params.optString("portraitGroup");
                String strOptString2 = params.optString("portraitName");
                JSONArray jSONArrayOptJSONArray = params.optJSONArray("portraitList");
                String str = "";
                String element = params.optString("itemId", "");
                Intrinsics.checkNotNullExpressionValue(element, "element");
                if (element.length() == 0) {
                    IContextProvider provider = getContextProviderFactory().getProvider(Aweme.class);
                    if (provider != null && (aweme = (Aweme) provider.provideInstance()) != null && (aid = aweme.getAid()) != null) {
                        str = aid;
                    }
                    element = str;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("item_id", element);
                IAdFeatureService iAdFeatureServiceLJ = AdFeatureServiceImpl.LJ();
                if (iAdFeatureServiceLJ != null) {
                    iAdFeatureServiceLJ.LIZJ();
                    c19931012rp = C19931012rp.LIZ;
                } else {
                    c19931012rp = null;
                }
                Intrinsics.checkNotNull(strOptString);
                if (jSONArrayOptJSONArray != null) {
                    string = jSONArrayOptJSONArray.toString();
                } else {
                    string = null;
                }
                C19787012Nd.LIZIZ("start", strOptString, string, strOptString2, null, null, 96);
                if (c19931012rp == null) {
                    iReturn.onFailed(0, "AdPortraitService is NULL");
                    if (jSONArrayOptJSONArray != null) {
                        string5 = jSONArrayOptJSONArray.toString();
                    } else {
                        string5 = null;
                    }
                    C19787012Nd.LIZIZ("fail", strOptString, string5, strOptString2, null, "AdPortraitService is NULL", 32);
                    return;
                }
                if (strOptString.length() == 0) {
                    iReturn.onFailed(0, "portrait_group is empty, invalid params");
                    if (jSONArrayOptJSONArray != null) {
                        string4 = jSONArrayOptJSONArray.toString();
                    } else {
                        string4 = null;
                    }
                    C19787012Nd.LIZIZ("fail", strOptString, string4, strOptString2, null, "portrait_group is empty", 32);
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    try {
                        for (String str2 : IPreLoadServiceKt.toStringList(jSONArrayOptJSONArray)) {
                            C1760580vo5 c1760580vo5LIZ = c19931012rp.LIZ(PortraitType.ALL, strOptString, str2, jSONObject);
                            if (c1760580vo5LIZ != null) {
                                obj2 = c1760580vo5LIZ.LIZ;
                            } else {
                                obj2 = null;
                            }
                            jSONObject2.putOpt(str2, obj2);
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("result", jSONObject2);
                        iReturn.onSuccess(jSONObject3);
                        C19787012Nd.LIZIZ("success", strOptString, jSONArrayOptJSONArray.toString(), strOptString2, Long.valueOf(System.currentTimeMillis() - this.a), null, 64);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ra.im.fea.br.GetAdPortraitMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        String message = thM1869exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "Exception occurred";
                        }
                        iReturn.onFailed(0, message);
                        C19787012Nd.LIZIZ("fail", strOptString, jSONArrayOptJSONArray.toString(), strOptString2, null, "Exception occurred", 32);
                    }
                    Result.m1865boximpl(objCreateFailure);
                    return;
                }
                if (StringExtKt.isNotNullOrEmpty(strOptString2)) {
                    C1760580vo5 c1760580vo5LIZ2 = c19931012rp.LIZ(PortraitType.ALL, strOptString, strOptString2, jSONObject);
                    if (c1760580vo5LIZ2 != null) {
                        obj = c1760580vo5LIZ2.LIZ;
                    } else {
                        obj = null;
                    }
                    jSONObject2.putOpt(strOptString2, obj);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("result", jSONObject2);
                    iReturn.onSuccess(jSONObject4);
                    if (jSONArrayOptJSONArray != null) {
                        string3 = jSONArrayOptJSONArray.toString();
                    } else {
                        string3 = null;
                    }
                    C19787012Nd.LIZIZ("success", strOptString, string3, strOptString2, Long.valueOf(System.currentTimeMillis() - this.a), null, 64);
                    return;
                }
                ConcurrentHashMap<String, String> concurrentHashMapLIZIZ = c19931012rp.LIZIZ(strOptString);
                if (concurrentHashMapLIZIZ != null && (mutableMap = MapsKt__MapsKt.toMutableMap(concurrentHashMapLIZIZ)) != null) {
                    for (Map.Entry entry : mutableMap.entrySet()) {
                        jSONObject2.putOpt((String) entry.getKey(), entry.getValue());
                    }
                }
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("result", jSONObject2);
                iReturn.onSuccess(jSONObject5);
                if (jSONArrayOptJSONArray != null) {
                    string2 = jSONArrayOptJSONArray.toString();
                } else {
                    string2 = null;
                }
                C19787012Nd.LIZIZ("success", strOptString, string2, strOptString2, Long.valueOf(System.currentTimeMillis() - this.a), null, 64);
            }
        };
    }
}
