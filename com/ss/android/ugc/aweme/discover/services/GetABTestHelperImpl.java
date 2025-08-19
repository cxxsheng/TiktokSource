package com.ss.android.ugc.aweme.discover.services;

import X.C1191430h06;
import X.C237300p6;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.ui.GetABTestHelper;
import com.ss.android.ugc.aweme.main.service.IGetABTestHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class GetABTestHelperImpl implements IGetABTestHelper {
    public static GetABTestHelperImpl LIZ() {
        return new GetABTestHelperImpl();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IGetABTestHelper
    public final JSONObject getPickedAbTests() {
        return GetABTestHelper.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IGetABTestHelper
    public final void pickAndStoreAbTests(JsonObject rawJson) {
        JSONObject jSONObject;
        String string;
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        if (C237300p6.LIZ) {
            GetABTestHelper.LIZ.LIZLLL(rawJson);
        } else {
            synchronized (GetABTestHelper.LIZ) {
                JsonElement jsonElement = rawJson.get("data");
                if (jsonElement != null && (string = jsonElement.toString()) != null) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = null;
                }
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject != null) {
                    for (String str : GetABTestHelper.LIZ()) {
                        Object objOpt = jSONObject.opt(str);
                        if (objOpt != null) {
                            jSONObject2.put(str, objOpt);
                        }
                    }
                }
                GetABTestHelper.LIZLLL = jSONObject2;
                Object value = GetABTestHelper.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((Keva) value).storeString("hybrid_abtest", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
        }
        C1191430h06.LIZIZ.initSettings(rawJson);
    }
}
