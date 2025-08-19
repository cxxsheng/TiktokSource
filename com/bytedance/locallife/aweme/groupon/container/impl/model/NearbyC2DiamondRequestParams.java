package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C021S;
import X.C021T;
import X.C975850bOO;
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
public final class NearbyC2DiamondRequestParams {
    public static final C975850bOO Companion = new C975850bOO();

    @SerializedName("diamond_trans_info")
    public String diamondTransInfo = "";

    @JvmStatic
    public static final NearbyC2DiamondRequestParams build(Function1<? super NearbyC2DiamondRequestParams, Unit> function1) {
        Companion.getClass();
        return C975850bOO.LIZ(function1);
    }

    public final String getDiamondTransInfo() {
        return this.diamondTransInfo;
    }

    public final Map<String, Object> toFieldMap() {
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C021T.LIZIZ(), this);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
            return C021S.LJIIJ(jSONObjectAnyToJSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.mo.nea162", "tfiema", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public final void setDiamondTransInfo(String str) {
        this.diamondTransInfo = str;
    }
}
