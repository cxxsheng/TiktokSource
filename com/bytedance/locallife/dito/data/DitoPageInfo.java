package com.bytedance.locallife.dito.data;

import X.C1912680zlP;
import X.C1913400zmZ;
import X.C1916640zrn;
import X.C965370b7U;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.utils.DitoFixMapValueTypeAdapter;
import com.bytedance.locallife.dito.utils.DitoPageInfoAdapter;
import com.bytedance.locallife.dito.utils.MapTypeAdapter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(DitoPageInfoAdapter.class)
/* loaded from: classes32.dex */
public final class DitoPageInfo implements Serializable {
    public final transient Lazy a;
    public final transient Lazy b;

    @SerializedName("biz_code")
    public final String bizCode;

    @SerializedName("compress_info")
    public final C1916640zrn compressInfo;

    @SerializedName("createdTime")
    public final String createdTime;

    @SerializedName("data")
    public Map<String, Object> data;

    @SerializedName("data_ref")
    public Integer dataRef;

    @SerializedName("debugInfo")
    public final JsonObject debugInfo;
    public C1913400zmZ disasterRecoveryConfig;

    @SerializedName("events")
    public List<DitoEvent> events;

    @SerializedName("extra_config")
    public final C965370b7U extraConfig;

    @SerializedName("globalBtmParams")
    public final Map<String, Object> globalBtmParams;

    @SerializedName("globalTrackParams")
    @JsonAdapter(DitoFixMapValueTypeAdapter.class)
    public final Map<String, Object> globalTrackParams;

    @SerializedName("global_track_params_ref")
    public Integer globalTrackParamsRef;

    @SerializedName("id")
    public final String id;

    @SerializedName("name")
    public final String name;

    @SerializedName("pageId")
    public final String pageId;

    @SerializedName("pageKey")
    public final String pageKey;
    public final Map<String, Object> qualityParams;

    @SerializedName("session_id")
    public final String sessionId;

    @SerializedName(alternate = {"sessionType"}, value = "session_type")
    public final String sessionType;

    @SerializedName("trackParams")
    @JsonAdapter(DitoFixMapValueTypeAdapter.class)
    public final Map<String, Object> trackParams;

    @SerializedName("updateTime")
    public final String updateTime;

    @SerializedName("version")
    public final String version;

    public final DitoPageInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, C965370b7U c965370b7U, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3, Map<String, Object> map4, List<DitoEvent> list, String str10, JsonObject jsonObject, C1916640zrn c1916640zrn, Integer num, Integer num2) {
        return new DitoPageInfo(str, str2, str3, str4, str5, str6, str7, str8, str9, c965370b7U, map, map2, map3, map4, list, str10, jsonObject, c1916640zrn, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoPageInfo)) {
            return false;
        }
        DitoPageInfo ditoPageInfo = (DitoPageInfo) obj;
        return Intrinsics.areEqual(this.id, ditoPageInfo.id) && Intrinsics.areEqual(this.pageId, ditoPageInfo.pageId) && Intrinsics.areEqual(this.pageKey, ditoPageInfo.pageKey) && Intrinsics.areEqual(this.version, ditoPageInfo.version) && Intrinsics.areEqual(this.createdTime, ditoPageInfo.createdTime) && Intrinsics.areEqual(this.name, ditoPageInfo.name) && Intrinsics.areEqual(this.updateTime, ditoPageInfo.updateTime) && Intrinsics.areEqual(this.sessionId, ditoPageInfo.sessionId) && Intrinsics.areEqual(this.sessionType, ditoPageInfo.sessionType) && Intrinsics.areEqual(this.extraConfig, ditoPageInfo.extraConfig) && Intrinsics.areEqual(this.trackParams, ditoPageInfo.trackParams) && Intrinsics.areEqual(this.globalTrackParams, ditoPageInfo.globalTrackParams) && Intrinsics.areEqual(this.globalBtmParams, ditoPageInfo.globalBtmParams) && Intrinsics.areEqual(this.data, ditoPageInfo.data) && Intrinsics.areEqual(this.events, ditoPageInfo.events) && Intrinsics.areEqual(this.bizCode, ditoPageInfo.bizCode) && Intrinsics.areEqual(this.debugInfo, ditoPageInfo.debugInfo) && Intrinsics.areEqual(this.compressInfo, ditoPageInfo.compressInfo) && Intrinsics.areEqual(this.dataRef, ditoPageInfo.dataRef) && Intrinsics.areEqual(this.globalTrackParamsRef, ditoPageInfo.globalTrackParamsRef);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pageKey;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.version;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.createdTime;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.name;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.updateTime;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.sessionId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.sessionType;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        C965370b7U c965370b7U = this.extraConfig;
        int iHashCode10 = (iHashCode9 + (c965370b7U == null ? 0 : c965370b7U.hashCode())) * 31;
        Map<String, Object> map = this.trackParams;
        int iHashCode11 = (iHashCode10 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.globalTrackParams;
        int iHashCode12 = (iHashCode11 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.globalBtmParams;
        int iHashCode13 = (iHashCode12 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, Object> map4 = this.data;
        int iHashCode14 = (iHashCode13 + (map4 == null ? 0 : map4.hashCode())) * 31;
        List<DitoEvent> list = this.events;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        String str10 = this.bizCode;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        JsonObject jsonObject = this.debugInfo;
        int iHashCode17 = (iHashCode16 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        C1916640zrn c1916640zrn = this.compressInfo;
        int iHashCode18 = (iHashCode17 + (c1916640zrn == null ? 0 : c1916640zrn.hashCode())) * 31;
        Integer num = this.dataRef;
        int iHashCode19 = (iHashCode18 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.globalTrackParamsRef;
        return iHashCode19 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "DitoPageInfo(id=" + this.id + ", pageId=" + this.pageId + ", pageKey=" + this.pageKey + ", version=" + this.version + ", createdTime=" + this.createdTime + ", name=" + this.name + ", updateTime=" + this.updateTime + ", sessionId=" + this.sessionId + ", sessionType=" + this.sessionType + ", extraConfig=" + this.extraConfig + ", trackParams=" + this.trackParams + ", globalTrackParams=" + this.globalTrackParams + ", globalBtmParams=" + this.globalBtmParams + ", data=" + this.data + ", events=" + this.events + ", bizCode=" + this.bizCode + ", debugInfo=" + this.debugInfo + ", compressInfo=" + this.compressInfo + ", dataRef=" + this.dataRef + ", globalTrackParamsRef=" + this.globalTrackParamsRef + ')';
    }

    public final void updatePageInfo(DitoPageInfo ditoPageInfo) {
    }

    public final String getBizCode() {
        return this.bizCode;
    }

    public final C1916640zrn getCompressInfo() {
        return this.compressInfo;
    }

    public final String getCreatedTime() {
        return this.createdTime;
    }

    public final Map<String, Object> getData() {
        return this.data;
    }

    public final Integer getDataRef() {
        return this.dataRef;
    }

    public final JsonObject getDebugInfo() {
        return this.debugInfo;
    }

    public final List<DitoEvent> getEvents() {
        return this.events;
    }

    public final C965370b7U getExtraConfig() {
        return this.extraConfig;
    }

    public final Map<String, Object> getGlobalBtmParams() {
        return this.globalBtmParams;
    }

    public final Map<String, Object> getGlobalTrackParams() {
        return this.globalTrackParams;
    }

    public final Integer getGlobalTrackParamsRef() {
        return this.globalTrackParamsRef;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getPageKey() {
        return this.pageKey;
    }

    public final Map<String, Object> getQualityParams() {
        return this.qualityParams;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getSessionType() {
        return this.sessionType;
    }

    public final Map<String, Object> getTrackParams() {
        return this.trackParams;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final String getVersion() {
        return this.version;
    }

    public final Map<String, String> getGlobalTrackParamsStrMap() {
        return (Map) this.b.getValue();
    }

    public final Gson getGsonWithMapTypeAdapter() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-gsonWithMapTypeAdapter>(...)");
        return (Gson) value;
    }

    public DitoPageInfo() {
        this("", "", "", "", "", "", "", UUID.randomUUID().toString(), "", null, null, new LinkedHashMap(), new LinkedHashMap(), null, null, "", null, null, null, null);
    }

    public final C1913400zmZ getDisasterRecoveryConfig() {
        Object obj;
        C1913400zmZ c1913400zmZ = this.disasterRecoveryConfig;
        if (c1913400zmZ != null) {
            return c1913400zmZ;
        }
        Map<String, Object> map = this.data;
        C1913400zmZ c1913400zmZ2 = null;
        if (map != null) {
            obj = map.get("disasterRecoveryConfig");
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && obj != null) {
            Dito dito = Dito.LIZ;
            Gson gsonLIZJ = C1912680zlP.LIZJ();
            c1913400zmZ2 = (C1913400zmZ) GsonProtectorUtils.fromJson(gsonLIZJ, GsonProtectorUtils.toJson(gsonLIZJ, obj), C1913400zmZ.class);
        }
        this.disasterRecoveryConfig = c1913400zmZ2;
        return c1913400zmZ2;
    }

    public final void setData(Map<String, Object> map) {
        this.data = map;
    }

    public final void setDataRef(Integer num) {
        this.dataRef = num;
    }

    public final void setDisasterRecoveryConfig(C1913400zmZ c1913400zmZ) {
        this.disasterRecoveryConfig = c1913400zmZ;
    }

    public final void setEvents(List<DitoEvent> list) {
        this.events = list;
    }

    public final void setGlobalTrackParamsRef(Integer num) {
        this.globalTrackParamsRef = num;
    }

    public DitoPageInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, C965370b7U c965370b7U, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3, Map<String, Object> map4, List<DitoEvent> list, String str10, JsonObject jsonObject, C1916640zrn c1916640zrn, Integer num, Integer num2) {
        this.id = str;
        this.pageId = str2;
        this.pageKey = str3;
        this.version = str4;
        this.createdTime = str5;
        this.name = str6;
        this.updateTime = str7;
        this.sessionId = str8;
        this.sessionType = str9;
        this.extraConfig = c965370b7U;
        this.trackParams = map;
        this.globalTrackParams = map2;
        this.globalBtmParams = map3;
        this.data = map4;
        this.events = list;
        this.bizCode = str10;
        this.debugInfo = jsonObject;
        this.compressInfo = c1916640zrn;
        this.dataRef = num;
        this.globalTrackParamsRef = num2;
        this.a = LazyKt__LazyJVMKt.lazy((DitoPageInfo$gsonWithMapTypeAdapter$2) new Function0<Gson>() { // from class: com.bytedance.locallife.dito.data.DitoPageInfo$gsonWithMapTypeAdapter$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Gson invoke() {
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.registerTypeAdapter(new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Sy
                }.getType(), new MapTypeAdapter());
                return gsonBuilder.create();
            }
        });
        this.qualityParams = new LinkedHashMap();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 177));
    }
}
