package com.bytedance.android.shopping.store.hybrid;

import X.C0NSC;
import X.C598150NRi;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabConfig;
import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabDTO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class StoreTabConfig implements Serializable {
    public static final C0NSC Companion = new Object() { // from class: X.0NSC
    };
    public final Integer containerType;
    public final boolean defaultSelected;
    public boolean durationReported;
    public final ECStoreDynamicTabDTO dynamicTabVO;
    public Map<String, String> externalMetaInfo;
    public boolean isFetchDynamicTabInitialData;
    public String monitorId;
    public final int tabId;
    public final String tabName;
    public final int tabType;

    public final Integer getContainerType() {
        return this.containerType;
    }

    public final boolean getDefaultSelected() {
        return this.defaultSelected;
    }

    public final boolean getDurationReported() {
        return this.durationReported;
    }

    public final ECStoreDynamicTabDTO getDynamicTabVO() {
        return this.dynamicTabVO;
    }

    public final Map<String, String> getExternalMetaInfo() {
        return this.externalMetaInfo;
    }

    public final String getMonitorId() {
        return this.monitorId;
    }

    public final int getTabId() {
        return this.tabId;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final int getTabType() {
        return this.tabType;
    }

    public final boolean isFetchDynamicTabInitialData() {
        return this.isFetchDynamicTabInitialData;
    }

    public final boolean isDynamicTabConfig() {
        return C598150NRi.LIZ(this.containerType, this.dynamicTabVO);
    }

    public final void setDurationReported(boolean z) {
        this.durationReported = z;
    }

    public final void setExternalMetaInfo(Map<String, String> map) {
        this.externalMetaInfo = map;
    }

    public final void setFetchDynamicTabInitialData(boolean z) {
        this.isFetchDynamicTabInitialData = z;
    }

    public final void setMonitorId(String str) {
        this.monitorId = str;
    }

    public final Map<String, String> getApiExtraParamsWith(Map<String, String> dictionary) {
        String apiExtraParams;
        ECStoreDynamicTabConfig config;
        Intrinsics.checkNotNullParameter(dictionary, "dictionary");
        ECStoreDynamicTabDTO eCStoreDynamicTabDTO = this.dynamicTabVO;
        if (eCStoreDynamicTabDTO != null && (config = eCStoreDynamicTabDTO.getConfig()) != null) {
            apiExtraParams = config.getApiExtraParams();
        } else {
            apiExtraParams = null;
        }
        return LIZ(apiExtraParams, dictionary);
    }

    public final Map<String, String> getEventExtraParamsWith(Map<String, String> dictionary) {
        String eventExtraParams;
        ECStoreDynamicTabConfig config;
        Intrinsics.checkNotNullParameter(dictionary, "dictionary");
        ECStoreDynamicTabDTO eCStoreDynamicTabDTO = this.dynamicTabVO;
        if (eCStoreDynamicTabDTO != null && (config = eCStoreDynamicTabDTO.getConfig()) != null) {
            eventExtraParams = config.getEventExtraParams();
        } else {
            eventExtraParams = null;
        }
        return LIZ(eventExtraParams, dictionary);
    }

    public static Map LIZ(String str, Map map) {
        boolean z;
        Object objCreateFailure;
        JsonUtil jsonUtil;
        JsonObject jsonObject;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        Object obj = null;
        if (z || Intrinsics.areEqual(str, "{}")) {
            return null;
        }
        try {
            jsonUtil = JsonUtil.INSTANCE;
            jsonObject = (JsonObject) jsonUtil.fromJson(str, JsonObject.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hy.sto29", "fil1jandcon1tmaornu", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (jsonObject == null) {
            return null;
        }
        LIZIZ(map, jsonObject);
        objCreateFailure = jsonUtil.convert2MapOrNull(jsonObject);
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Map) obj;
    }

    public static void LIZIZ(Map map, JsonObject jsonObject) {
        Regex regex = new Regex("^\\$(\\S)+\\$$");
        Iterator it = new HashSet(jsonObject.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
                if (jsonPrimitive.isString()) {
                    String asString = jsonPrimitive.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                    if (regex.matches(asString)) {
                        String asString2 = jsonPrimitive.getAsString();
                        Object obj = map.get(asString2.subSequence(1, asString2.length() - 1));
                        String str2 = (String) obj;
                        if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
                            obj = null;
                        }
                        String str3 = (String) obj;
                        if (str3 == null) {
                            str3 = "";
                        }
                        jsonObject.addProperty(str, str3);
                    }
                }
            }
            if (jsonElement instanceof JsonObject) {
                LIZIZ(map, (JsonObject) jsonElement);
            }
        }
    }

    public StoreTabConfig(int i, int i2, String tabName, boolean z, Integer num, ECStoreDynamicTabDTO eCStoreDynamicTabDTO, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.tabId = i;
        this.tabType = i2;
        this.tabName = tabName;
        this.defaultSelected = z;
        this.containerType = num;
        this.dynamicTabVO = eCStoreDynamicTabDTO;
        this.externalMetaInfo = map;
    }
}
