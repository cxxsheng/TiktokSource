package com.bytedance.locallife.aweme.groupon.bizmodule.homepage;

import X.C021S;
import X.C831740WdF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class PartlyRefreshRequestParams {

    @SerializedName("feed_update_req_list")
    public final String feedReqUpdateList;

    @SerializedName("is_saas")
    public final Integer isSaas;
    public final transient boolean isSaasUnchangeValue;

    @SerializedName("trigger_event")
    public final String triggerEvent;

    public final PartlyRefreshRequestParams copy(String str, String str2, Integer num, boolean z) {
        return new PartlyRefreshRequestParams(str, str2, num, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartlyRefreshRequestParams)) {
            return false;
        }
        PartlyRefreshRequestParams partlyRefreshRequestParams = (PartlyRefreshRequestParams) obj;
        return Intrinsics.areEqual(this.triggerEvent, partlyRefreshRequestParams.triggerEvent) && Intrinsics.areEqual(this.feedReqUpdateList, partlyRefreshRequestParams.feedReqUpdateList) && Intrinsics.areEqual(this.isSaas, partlyRefreshRequestParams.isSaas) && this.isSaasUnchangeValue == partlyRefreshRequestParams.isSaasUnchangeValue;
    }

    public int hashCode() {
        String str = this.triggerEvent;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.feedReqUpdateList;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.isSaas;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + (this.isSaasUnchangeValue ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PartlyRefreshRequestParams(triggerEvent=");
        sb.append(this.triggerEvent);
        sb.append(", feedReqUpdateList=");
        sb.append(this.feedReqUpdateList);
        sb.append(", isSaas=");
        sb.append(this.isSaas);
        sb.append(", isSaasUnchangeValue=");
        sb.append(this.isSaasUnchangeValue);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFeedReqUpdateList() {
        return this.feedReqUpdateList;
    }

    public final String getTriggerEvent() {
        return this.triggerEvent;
    }

    public final Integer isSaas() {
        return this.isSaas;
    }

    public final boolean isSaasUnchangeValue() {
        return this.isSaasUnchangeValue;
    }

    public final Map<String, Object> toFieldMap() {
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), this);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
            Map<String, Object> mapLJIIJ = C021S.LJIIJ(jSONObjectAnyToJSONObject);
            ((HashMap) mapLJIIJ).put("bff_params", new C831740WdF(this.isSaasUnchangeValue).toString());
            return mapLJIIJ;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.ho.par40", "tfiema", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public PartlyRefreshRequestParams(String str, String str2, Integer num, boolean z) {
        this.triggerEvent = str;
        this.feedReqUpdateList = str2;
        this.isSaas = num;
        this.isSaasUnchangeValue = z;
    }
}
