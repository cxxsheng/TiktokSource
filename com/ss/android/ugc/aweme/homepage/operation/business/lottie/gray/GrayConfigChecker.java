package com.ss.android.ugc.aweme.homepage.operation.business.lottie.gray;

import X.C561460LtN;
import X.InterfaceC561440LtL;
import X.InterfaceC561500LtR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class GrayConfigChecker implements InterfaceC561440LtL {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GrayCheckResult implements InterfaceC561500LtR {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GrayCheckResult[] $VALUES;
        public static final GrayCheckResult CONFIG_EMPTY;
        public static final GrayCheckResult CONFIG_INVALID;
        public static final GrayCheckResult EFFECT_EMPTY;
        public static final GrayCheckResult EFFECT_INVALID;
        public static final GrayCheckResult END_TIME_INVALID;
        public static final GrayCheckResult PARSE_MODEL_ERROR;
        public static final GrayCheckResult SUCCESS;
        public static final GrayCheckResult TABS_EMPTY_OR_INVALID;
        public final int errorCode;
        public final String errorDesc;
        public final int statusCode = 6;

        public static EnumEntries<GrayCheckResult> getEntries() {
            return $ENTRIES;
        }

        @Override // X.InterfaceC561500LtR
        public int getErrorCode() {
            return this.errorCode;
        }

        @Override // X.InterfaceC561500LtR
        public String getErrorDesc() {
            return this.errorDesc;
        }

        @Override // X.InterfaceC561500LtR
        public int getStatusCode() {
            return this.statusCode;
        }

        public static GrayCheckResult[] values() {
            return (GrayCheckResult[]) $VALUES.clone();
        }

        static {
            GrayCheckResult grayCheckResult = new GrayCheckResult("SUCCESS", 0, 0, "success");
            SUCCESS = grayCheckResult;
            GrayCheckResult grayCheckResult2 = new GrayCheckResult("CONFIG_EMPTY", 1, 1, "config is empty");
            CONFIG_EMPTY = grayCheckResult2;
            GrayCheckResult grayCheckResult3 = new GrayCheckResult("CONFIG_INVALID", 2, 2, "config is invalid");
            CONFIG_INVALID = grayCheckResult3;
            GrayCheckResult grayCheckResult4 = new GrayCheckResult("PARSE_MODEL_ERROR", 3, 3, "parse model error");
            PARSE_MODEL_ERROR = grayCheckResult4;
            GrayCheckResult grayCheckResult5 = new GrayCheckResult("END_TIME_INVALID", 4, 41, "end time is invalid");
            END_TIME_INVALID = grayCheckResult5;
            GrayCheckResult grayCheckResult6 = new GrayCheckResult("EFFECT_EMPTY", 5, 42, "effect or model effect is empty");
            EFFECT_EMPTY = grayCheckResult6;
            GrayCheckResult grayCheckResult7 = new GrayCheckResult("EFFECT_INVALID", 6, 43, "effect is invalid");
            EFFECT_INVALID = grayCheckResult7;
            GrayCheckResult grayCheckResult8 = new GrayCheckResult("TABS_EMPTY_OR_INVALID", 7, 45, "tabs is empty or invalid");
            TABS_EMPTY_OR_INVALID = grayCheckResult8;
            GrayCheckResult[] grayCheckResultArr = {grayCheckResult, grayCheckResult2, grayCheckResult3, grayCheckResult4, grayCheckResult5, grayCheckResult6, grayCheckResult7, grayCheckResult8};
            $VALUES = grayCheckResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(grayCheckResultArr);
        }

        public static GrayCheckResult valueOf(String str) {
            return (GrayCheckResult) Enum.valueOf(GrayCheckResult.class, str);
        }

        public GrayCheckResult(String str, int i, int i2, String str2) {
            this.errorCode = i2;
            this.errorDesc = str2;
        }
    }

    public static C561460LtN LIZJ(GrayCheckResult grayCheckResult) {
        return new C561460LtN(false, grayCheckResult);
    }

    public final C561460LtN LIZIZ(JsonElement jsonElement) {
        String asString;
        if (jsonElement == null) {
            return new C561460LtN();
        }
        if (!jsonElement.isJsonObject()) {
            return LIZJ(GrayCheckResult.CONFIG_INVALID);
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        JsonPrimitive asJsonPrimitive = asJsonObject.getAsJsonPrimitive("end_time");
        if (asJsonPrimitive != null && asJsonPrimitive.getAsLong() >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            JsonPrimitive asJsonPrimitive2 = asJsonObject.getAsJsonPrimitive("model_effect");
            if (asJsonPrimitive2 != null && (asString = asJsonPrimitive2.getAsString()) != null && asString.length() != 0) {
                if (!CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"global", "home", "recommend"}).contains(asString)) {
                    return LIZJ(GrayCheckResult.EFFECT_INVALID);
                }
                return new C561460LtN();
            }
            return LIZJ(GrayCheckResult.EFFECT_EMPTY);
        }
        return LIZJ(GrayCheckResult.END_TIME_INVALID);
    }

    @Override // X.InterfaceC561440LtL
    public final C561460LtN check(JsonObject config) {
        Object objCreateFailure;
        C561460LtN c561460LtNLIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            c561460LtNLIZ = LIZ(config.get("normal_mode"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ope3.bu.lot.gra2.gra4", "ch", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!c561460LtNLIZ.LIZ) {
            return c561460LtNLIZ;
        }
        C561460LtN c561460LtNLIZIZ = LIZIZ(config.get("teen_mode"));
        if (!c561460LtNLIZIZ.LIZ) {
            return c561460LtNLIZIZ;
        }
        C561460LtN c561460LtNLIZIZ2 = LIZIZ(config.get("basic_mode"));
        if (!c561460LtNLIZIZ2.LIZ) {
            return c561460LtNLIZIZ2;
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            return LIZJ(GrayCheckResult.PARSE_MODEL_ERROR);
        }
        return new C561460LtN();
    }

    public final C561460LtN LIZ(JsonElement jsonElement) {
        String asString;
        JsonObject asJsonObject;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        if (jsonElement == null) {
            return new C561460LtN();
        }
        if (!jsonElement.isJsonObject()) {
            return LIZJ(GrayCheckResult.CONFIG_INVALID);
        }
        JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
        JsonPrimitive asJsonPrimitive = asJsonObject2.getAsJsonPrimitive("end_time");
        if (asJsonPrimitive != null && asJsonPrimitive.getAsLong() >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            JsonPrimitive asJsonPrimitive2 = asJsonObject2.getAsJsonPrimitive("effect");
            if (asJsonPrimitive2 != null && (asString = asJsonPrimitive2.getAsString()) != null && asString.length() != 0) {
                if (!CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"global", "tabs"}).contains(asString)) {
                    return LIZJ(GrayCheckResult.EFFECT_INVALID);
                }
                if (Intrinsics.areEqual(asString, "tabs")) {
                    JsonElement jsonElement2 = asJsonObject2.get("tabs");
                    if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && asJsonObject.size() > 0 && (setEntrySet = asJsonObject.entrySet()) != null) {
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            if (!(((Map.Entry) it.next()).getValue() instanceof JsonObject)) {
                                return LIZJ(GrayCheckResult.TABS_EMPTY_OR_INVALID);
                            }
                        }
                    } else {
                        return LIZJ(GrayCheckResult.TABS_EMPTY_OR_INVALID);
                    }
                }
                return new C561460LtN();
            }
            return LIZJ(GrayCheckResult.EFFECT_EMPTY);
        }
        return LIZJ(GrayCheckResult.END_TIME_INVALID);
    }
}
