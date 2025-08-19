package com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger;

import X.AnonymousClass1523;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class NeedleTrigger extends AnonymousClass1523 {
    public static final ArrayList<Function2<Integer, Integer, Unit>> LIZJ = new ArrayList<>();

    static {
        RetrofitUtils.addInterceptor(new Interceptor() { // from class: com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.NeedleTrigger$Companion$1
            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse<?> intercept(Interceptor.Chain chain) {
                Request request;
                int iOptInt;
                if (chain != null && (request = chain.request()) != null) {
                    SsResponse<?> ssResponseProceed = chain.proceed(request);
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(ssResponseProceed.body().toString()).optJSONObject("act_common");
                        Iterator<Function2<Integer, Integer, Unit>> it = NeedleTrigger.LIZJ.iterator();
                        while (it.hasNext()) {
                            Function2<Integer, Integer, Unit> next = it.next();
                            int iOptInt2 = 0;
                            if (jSONObjectOptJSONObject != null) {
                                iOptInt = jSONObjectOptJSONObject.optInt("static_settings_version");
                            } else {
                                iOptInt = 0;
                            }
                            Integer numValueOf = Integer.valueOf(iOptInt);
                            if (jSONObjectOptJSONObject != null) {
                                iOptInt2 = jSONObjectOptJSONObject.optInt("dynamic_settings_version");
                            }
                            next.invoke(numValueOf, Integer.valueOf(iOptInt2));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.defaulttrigger.NeedleTrigger$Companion$1", "int", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return ssResponseProceed;
                }
                if (chain == null) {
                    return null;
                }
                return chain.proceed(null);
            }
        });
    }
}
