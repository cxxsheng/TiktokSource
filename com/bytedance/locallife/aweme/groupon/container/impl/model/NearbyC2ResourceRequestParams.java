package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C021S;
import X.C021T;
import X.C975870bOQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyC2ResourceRequestParams {
    public static final C975870bOQ Companion = new C975870bOQ();

    @SerializedName("resource_trans_info")
    public String resourceTranceInfo = "";

    @SerializedName("request_resource_type")
    public String requestResourceType = "";

    @JvmStatic
    public static final NearbyC2ResourceRequestParams build(Function1<? super NearbyC2ResourceRequestParams, Unit> function1) {
        Companion.getClass();
        return C975870bOQ.LIZ(function1);
    }

    public final String getRequestResourceType() {
        return this.requestResourceType;
    }

    public final String getResourceTranceInfo() {
        return this.resourceTranceInfo;
    }

    public final Map<String, Object> toFieldMap() {
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C021T.LIZIZ(), this);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
            return C021S.LJIIJ(jSONObjectAnyToJSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.mo.nea100", "tfiema", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public final void setRequestResourceType(String str) {
        this.requestResourceType = str;
    }

    public final void setResourceTranceInfo(String str) {
        this.resourceTranceInfo = str;
    }
}
