package com.ss.android.ugc.aweme.ad.base.trace;

import X.C1544500qBZ;
import X.InterfaceC939210aRI;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class CommonTraceDepend implements InterfaceC939210aRI {
    public static final CommonTraceDepend LIZ = new CommonTraceDepend();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(694));

    public static Keva LIZIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.InterfaceC939210aRI
    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = LIZIZ().getString(key, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.InterfaceC939210aRI
    public final Set<String> getStringSet(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Set<String> stringSet = LIZIZ().getStringSet(key, SetsKt__SetsKt.emptySet());
        Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
        return stringSet;
    }

    @Override // X.InterfaceC939210aRI
    public final void LIZ(String key, Set<String> stringSet) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(stringSet, "stringSet");
        LIZIZ().storeStringSet(key, stringSet);
    }

    @Override // X.InterfaceC939210aRI
    public final void storeString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZIZ().storeString(key, value);
    }

    @Override // X.InterfaceC939210aRI
    public final void sendAppLog(String eventName, JSONObject params) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Object objRemove = params.remove("log_extra");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        AdALogHelper.LJIIIIZZ(eventName, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        String strOptString = params.optString("creative_id");
        if (Intrinsics.areEqual(eventName, "component_trace") && (jSONObjectOptJSONObject = params.optJSONObject("component_data")) != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(itKeys.next());
                if (jSONObjectOptJSONObject2 != null) {
                    jSONObjectOptJSONObject2.remove("trace_time");
                }
            }
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Json(eventName, params);
        }
        if (Intrinsics.areEqual(eventName, "unshow")) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad_extra_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            jSONObject.put("is_ad_event", ProfileManager.VERSION);
            jSONObject.put("log_extra", objRemove);
            jSONObject.put("tag", "draw_ad");
            jSONObject.put("category", "umeng");
            jSONObject.put("value", strOptString);
            IAppLogDepend iAppLogDepend2 = C1544500qBZ.LIZIZ;
            if (iAppLogDepend2 != null) {
                iAppLogDepend2.onEventV3Json(eventName, jSONObject);
            }
        }
    }
}
