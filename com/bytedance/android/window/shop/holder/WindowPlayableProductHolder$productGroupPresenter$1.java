package com.bytedance.android.window.shop.holder;

import X.C611500Nrt;
import X.C611550Nry;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECUrlBuilderV3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URLDecoder;
import java.net.URLEncoder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final /* synthetic */ class WindowPlayableProductHolder$productGroupPresenter$1 extends FunctionReferenceImpl implements Function1<String, String> {
    public WindowPlayableProductHolder$productGroupPresenter$1(Object obj) {
        super(1, obj, C611500Nrt.class, "editDetailUrlByVideoStatus", "editDetailUrlByVideoStatus(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) throws JSONException {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C611500Nrt c611500Nrt = (C611500Nrt) this.receiver;
        c611500Nrt.getClass();
        C611550Nry c611550Nry = c611500Nrt.d;
        boolean z3 = true;
        if (c611550Nry != null && !c611550Nry.f1895m) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ECUrlBuilderV3 eCUrlBuilderV3 = new ECUrlBuilderV3(p0);
            String param = eCUrlBuilderV3.getParam("chain_info");
            if (param != null && !StringsKt__StringsKt.isBlank(param)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                try {
                    JSONObject jSONObject = new JSONObject(URLDecoder.decode(param));
                    String strOptString = jSONObject.optString("header_config");
                    if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                        z3 = false;
                    }
                    if (!z3) {
                        long jV = c611500Nrt.e.A.V();
                        try {
                            JSONObject jSONObject2 = new JSONObject(strOptString);
                            jSONObject2.put("start_time", jV);
                            jSONObject.put("header_config", jSONObject2);
                            eCUrlBuilderV3.addToughParam("chain_info", URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                            return eCUrlBuilderV3.build();
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.win6", "eddeturbvista", "org/json/JSONException", ProfileManager.VERSION);
                            return "";
                        }
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.hol.win6", "eddeturbvista", "org/json/JSONException", ProfileManager.VERSION);
                    return "";
                }
            }
        }
        return p0;
    }
}
