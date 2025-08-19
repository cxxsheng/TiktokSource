package com.ss.android.ugc.aweme.homepage.operation.business.lottie.skin;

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
public final class TabBarSkinConfigChecker implements InterfaceC561440LtL {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TabBarSkinCheckResult implements InterfaceC561500LtR {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TabBarSkinCheckResult[] $VALUES;
        public static final TabBarSkinCheckResult BACKGROUND_DRA_PATH_EMPTY;
        public static final TabBarSkinCheckResult BACKGROUND_LIGHT_PATH_EMPTY;
        public static final TabBarSkinCheckResult CONFIG_EMPTY;
        public static final TabBarSkinCheckResult CONFIG_INVALID;
        public static final TabBarSkinCheckResult EFFECT_EMPTY;
        public static final TabBarSkinCheckResult EFFECT_INVALID;
        public static final TabBarSkinCheckResult END_TIME_INVALID;
        public static final TabBarSkinCheckResult GECKO_CHANNEL_EMPTY;
        public static final TabBarSkinCheckResult LEFT_DARK_PATH_EMPTY;
        public static final TabBarSkinCheckResult LEFT_LIGHT_PATH_EMPTY;
        public static final TabBarSkinCheckResult PARSE_MODEL_ERROR;
        public static final TabBarSkinCheckResult RESOURCE_EMPTY;
        public static final TabBarSkinCheckResult RIGHT_DARK_PATH_EMPTY;
        public static final TabBarSkinCheckResult RIGHT_LIGHT_PATH_EMPTY;
        public static final TabBarSkinCheckResult SUCCESS;
        public static final TabBarSkinCheckResult TABS_EMPTY_OR_INVALID;
        public final int errorCode;
        public final String errorDesc;
        public final int statusCode = 6;

        public static EnumEntries<TabBarSkinCheckResult> getEntries() {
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

        public static TabBarSkinCheckResult[] values() {
            return (TabBarSkinCheckResult[]) $VALUES.clone();
        }

        static {
            TabBarSkinCheckResult tabBarSkinCheckResult = new TabBarSkinCheckResult("SUCCESS", 0, 0, "success");
            SUCCESS = tabBarSkinCheckResult;
            TabBarSkinCheckResult tabBarSkinCheckResult2 = new TabBarSkinCheckResult("CONFIG_EMPTY", 1, 1, "config is empty");
            CONFIG_EMPTY = tabBarSkinCheckResult2;
            TabBarSkinCheckResult tabBarSkinCheckResult3 = new TabBarSkinCheckResult("CONFIG_INVALID", 2, 2, "config is invalid");
            CONFIG_INVALID = tabBarSkinCheckResult3;
            TabBarSkinCheckResult tabBarSkinCheckResult4 = new TabBarSkinCheckResult("PARSE_MODEL_ERROR", 3, 3, "parse model error");
            PARSE_MODEL_ERROR = tabBarSkinCheckResult4;
            TabBarSkinCheckResult tabBarSkinCheckResult5 = new TabBarSkinCheckResult("END_TIME_INVALID", 4, 41, "end time is invalid");
            END_TIME_INVALID = tabBarSkinCheckResult5;
            TabBarSkinCheckResult tabBarSkinCheckResult6 = new TabBarSkinCheckResult("EFFECT_EMPTY", 5, 42, "effect or model effect is empty");
            EFFECT_EMPTY = tabBarSkinCheckResult6;
            TabBarSkinCheckResult tabBarSkinCheckResult7 = new TabBarSkinCheckResult("EFFECT_INVALID", 6, 43, "effect is invalid");
            EFFECT_INVALID = tabBarSkinCheckResult7;
            TabBarSkinCheckResult tabBarSkinCheckResult8 = new TabBarSkinCheckResult("RESOURCE_EMPTY", 7, 44, "resource is empty");
            RESOURCE_EMPTY = tabBarSkinCheckResult8;
            TabBarSkinCheckResult tabBarSkinCheckResult9 = new TabBarSkinCheckResult("TABS_EMPTY_OR_INVALID", 8, 45, "tabs is empty or invalid");
            TABS_EMPTY_OR_INVALID = tabBarSkinCheckResult9;
            TabBarSkinCheckResult tabBarSkinCheckResult10 = new TabBarSkinCheckResult("GECKO_CHANNEL_EMPTY", 9, 401, "gecko channel is empty");
            GECKO_CHANNEL_EMPTY = tabBarSkinCheckResult10;
            TabBarSkinCheckResult tabBarSkinCheckResult11 = new TabBarSkinCheckResult("LEFT_LIGHT_PATH_EMPTY", 10, 402, "left light path is empty");
            LEFT_LIGHT_PATH_EMPTY = tabBarSkinCheckResult11;
            TabBarSkinCheckResult tabBarSkinCheckResult12 = new TabBarSkinCheckResult("LEFT_DARK_PATH_EMPTY", 11, 403, "left dark path is empty");
            LEFT_DARK_PATH_EMPTY = tabBarSkinCheckResult12;
            TabBarSkinCheckResult tabBarSkinCheckResult13 = new TabBarSkinCheckResult("RIGHT_LIGHT_PATH_EMPTY", 12, 404, "right light path is empty");
            RIGHT_LIGHT_PATH_EMPTY = tabBarSkinCheckResult13;
            TabBarSkinCheckResult tabBarSkinCheckResult14 = new TabBarSkinCheckResult("RIGHT_DARK_PATH_EMPTY", 13, 405, "right dark path is empty");
            RIGHT_DARK_PATH_EMPTY = tabBarSkinCheckResult14;
            TabBarSkinCheckResult tabBarSkinCheckResult15 = new TabBarSkinCheckResult("BACKGROUND_LIGHT_PATH_EMPTY", 14, 406, "background dark path is empty");
            BACKGROUND_LIGHT_PATH_EMPTY = tabBarSkinCheckResult15;
            TabBarSkinCheckResult tabBarSkinCheckResult16 = new TabBarSkinCheckResult("BACKGROUND_DRA_PATH_EMPTY", 15, 407, "background light path is empty");
            BACKGROUND_DRA_PATH_EMPTY = tabBarSkinCheckResult16;
            TabBarSkinCheckResult[] tabBarSkinCheckResultArr = {tabBarSkinCheckResult, tabBarSkinCheckResult2, tabBarSkinCheckResult3, tabBarSkinCheckResult4, tabBarSkinCheckResult5, tabBarSkinCheckResult6, tabBarSkinCheckResult7, tabBarSkinCheckResult8, tabBarSkinCheckResult9, tabBarSkinCheckResult10, tabBarSkinCheckResult11, tabBarSkinCheckResult12, tabBarSkinCheckResult13, tabBarSkinCheckResult14, tabBarSkinCheckResult15, tabBarSkinCheckResult16};
            $VALUES = tabBarSkinCheckResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tabBarSkinCheckResultArr);
        }

        public static TabBarSkinCheckResult valueOf(String str) {
            return (TabBarSkinCheckResult) Enum.valueOf(TabBarSkinCheckResult.class, str);
        }

        public TabBarSkinCheckResult(String str, int i, int i2, String str2) {
            this.errorCode = i2;
            this.errorDesc = str2;
        }
    }

    public static C561460LtN LIZLLL(TabBarSkinCheckResult tabBarSkinCheckResult) {
        return new C561460LtN(false, tabBarSkinCheckResult);
    }

    public final C561460LtN LIZJ(JsonElement jsonElement) {
        String asString;
        if (jsonElement == null) {
            return new C561460LtN();
        }
        if (!jsonElement.isJsonObject()) {
            return LIZLLL(TabBarSkinCheckResult.CONFIG_INVALID);
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        JsonPrimitive asJsonPrimitive = asJsonObject.getAsJsonPrimitive("end_time");
        if (asJsonPrimitive != null && asJsonPrimitive.getAsLong() >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            JsonPrimitive asJsonPrimitive2 = asJsonObject.getAsJsonPrimitive("model_effect");
            if (asJsonPrimitive2 != null && (asString = asJsonPrimitive2.getAsString()) != null && asString.length() != 0) {
                if (!CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"global", "home", "recommend"}).contains(asString)) {
                    return LIZLLL(TabBarSkinCheckResult.EFFECT_INVALID);
                }
                C561460LtN c561460LtNLIZIZ = LIZIZ(asJsonObject.get("resources"));
                if (!c561460LtNLIZIZ.LIZ) {
                    return c561460LtNLIZIZ;
                }
                return new C561460LtN();
            }
            return LIZLLL(TabBarSkinCheckResult.EFFECT_EMPTY);
        }
        return LIZLLL(TabBarSkinCheckResult.END_TIME_INVALID);
    }

    @Override // X.InterfaceC561440LtL
    public final C561460LtN check(JsonObject config) {
        Object objCreateFailure;
        C561460LtN c561460LtNLIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            c561460LtNLIZ = LIZ(config.get("normal_mode"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ope3.bu.lot.ski.tab34", "ch", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!c561460LtNLIZ.LIZ) {
            return c561460LtNLIZ;
        }
        C561460LtN c561460LtNLIZJ = LIZJ(config.get("teen_mode"));
        if (!c561460LtNLIZJ.LIZ) {
            return c561460LtNLIZJ;
        }
        C561460LtN c561460LtNLIZJ2 = LIZJ(config.get("basic_mode"));
        if (!c561460LtNLIZJ2.LIZ) {
            return c561460LtNLIZJ2;
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            return LIZLLL(TabBarSkinCheckResult.PARSE_MODEL_ERROR);
        }
        return new C561460LtN();
    }

    public static C561460LtN LIZIZ(JsonElement jsonElement) {
        String asString;
        String asString2;
        String asString3;
        String asString4;
        String asString5;
        String asString6;
        String asString7;
        if (jsonElement != null && jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            JsonPrimitive asJsonPrimitive = asJsonObject.getAsJsonPrimitive("gecko_channel");
            if (asJsonPrimitive != null && (asString = asJsonPrimitive.getAsString()) != null && asString.length() != 0) {
                JsonPrimitive asJsonPrimitive2 = asJsonObject.getAsJsonPrimitive("left_light_path");
                if (asJsonPrimitive2 != null && (asString2 = asJsonPrimitive2.getAsString()) != null && asString2.length() != 0) {
                    JsonPrimitive asJsonPrimitive3 = asJsonObject.getAsJsonPrimitive("left_dark_path");
                    if (asJsonPrimitive3 != null && (asString3 = asJsonPrimitive3.getAsString()) != null && asString3.length() != 0) {
                        JsonPrimitive asJsonPrimitive4 = asJsonObject.getAsJsonPrimitive("right_light_path");
                        if (asJsonPrimitive4 != null && (asString4 = asJsonPrimitive4.getAsString()) != null && asString4.length() != 0) {
                            JsonPrimitive asJsonPrimitive5 = asJsonObject.getAsJsonPrimitive("right_dark_path");
                            if (asJsonPrimitive5 != null && (asString5 = asJsonPrimitive5.getAsString()) != null && asString5.length() != 0) {
                                JsonPrimitive asJsonPrimitive6 = asJsonObject.getAsJsonPrimitive("background_light_path");
                                if (asJsonPrimitive6 != null && (asString6 = asJsonPrimitive6.getAsString()) != null && asString6.length() != 0) {
                                    JsonPrimitive asJsonPrimitive7 = asJsonObject.getAsJsonPrimitive("background_dark_path");
                                    if (asJsonPrimitive7 != null && (asString7 = asJsonPrimitive7.getAsString()) != null && asString7.length() != 0) {
                                        return new C561460LtN();
                                    }
                                    return LIZLLL(TabBarSkinCheckResult.BACKGROUND_DRA_PATH_EMPTY);
                                }
                                return LIZLLL(TabBarSkinCheckResult.BACKGROUND_LIGHT_PATH_EMPTY);
                            }
                            return LIZLLL(TabBarSkinCheckResult.RIGHT_DARK_PATH_EMPTY);
                        }
                        return LIZLLL(TabBarSkinCheckResult.RIGHT_LIGHT_PATH_EMPTY);
                    }
                    return LIZLLL(TabBarSkinCheckResult.LEFT_DARK_PATH_EMPTY);
                }
                return LIZLLL(TabBarSkinCheckResult.LEFT_LIGHT_PATH_EMPTY);
            }
            return LIZLLL(TabBarSkinCheckResult.GECKO_CHANNEL_EMPTY);
        }
        return LIZLLL(TabBarSkinCheckResult.RESOURCE_EMPTY);
    }

    public final C561460LtN LIZ(JsonElement jsonElement) {
        String asString;
        JsonObject asJsonObject;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        if (jsonElement == null) {
            return new C561460LtN();
        }
        if (!jsonElement.isJsonObject()) {
            return LIZLLL(TabBarSkinCheckResult.CONFIG_INVALID);
        }
        JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
        JsonPrimitive asJsonPrimitive = asJsonObject2.getAsJsonPrimitive("end_time");
        if (asJsonPrimitive != null && asJsonPrimitive.getAsLong() >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            JsonPrimitive asJsonPrimitive2 = asJsonObject2.getAsJsonPrimitive("effect");
            if (asJsonPrimitive2 != null && (asString = asJsonPrimitive2.getAsString()) != null && asString.length() != 0) {
                if (!CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"global", "tabs"}).contains(asString)) {
                    return LIZLLL(TabBarSkinCheckResult.EFFECT_INVALID);
                }
                if (Intrinsics.areEqual(asString, "tabs")) {
                    JsonElement jsonElement2 = asJsonObject2.get("tabs");
                    if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && asJsonObject.size() > 0 && (setEntrySet = asJsonObject.entrySet()) != null) {
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            if (!(((Map.Entry) it.next()).getValue() instanceof JsonObject)) {
                                return LIZLLL(TabBarSkinCheckResult.TABS_EMPTY_OR_INVALID);
                            }
                        }
                    } else {
                        return LIZLLL(TabBarSkinCheckResult.TABS_EMPTY_OR_INVALID);
                    }
                }
                C561460LtN c561460LtNLIZIZ = LIZIZ(asJsonObject2.get("resources"));
                if (!c561460LtNLIZIZ.LIZ) {
                    return c561460LtNLIZIZ;
                }
                return new C561460LtN();
            }
            return LIZLLL(TabBarSkinCheckResult.EFFECT_EMPTY);
        }
        return LIZLLL(TabBarSkinCheckResult.END_TIME_INVALID);
    }
}
