package com.ss.android.ugc.aweme.homepage.operation.business.lottie.lottie;

import X.C561460LtN;
import X.InterfaceC561440LtL;
import X.InterfaceC561500LtR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;

/* loaded from: classes36.dex */
public final class LottieConfigChecker implements InterfaceC561440LtL {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LottieCheckResult implements InterfaceC561500LtR {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LottieCheckResult[] $VALUES;
        public static final LottieCheckResult EXIT_MIN_DURATION_INVALID;
        public static final LottieCheckResult EXIT_MODE_INVALID;
        public static final LottieCheckResult INDICATOR_COLOR_INVALID;
        public static final LottieCheckResult LOTTIES_LOST;
        public static final LottieCheckResult LOTTIE_ID_LOST;
        public static final LottieCheckResult LOTTIE_URL_EMPTY;
        public static final LottieCheckResult MARGIN_INVALID;
        public static final LottieCheckResult PLAY_CONFIG_EMPTY;
        public static final LottieCheckResult PRAMS_ERROR;
        public static final LottieCheckResult REPEAT_COUNT_INVALID;
        public static final LottieCheckResult RESOURCE_LOST;
        public static final LottieCheckResult SUCCESS;
        public static final LottieCheckResult TAB_ID_INVALID;
        public static final LottieCheckResult TAB_POSITION_INVALID;
        public static final LottieCheckResult WIDTH_INVALID;
        public final int errorCode;
        public final String errorDesc;
        public final int statusCode = 6;

        public static EnumEntries<LottieCheckResult> getEntries() {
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

        public static LottieCheckResult[] values() {
            return (LottieCheckResult[]) $VALUES.clone();
        }

        static {
            LottieCheckResult lottieCheckResult = new LottieCheckResult("SUCCESS", 0, 0, "success");
            SUCCESS = lottieCheckResult;
            LottieCheckResult lottieCheckResult2 = new LottieCheckResult("LOTTIES_LOST", 1, 1, "lotties is null");
            LOTTIES_LOST = lottieCheckResult2;
            LottieCheckResult lottieCheckResult3 = new LottieCheckResult("TAB_ID_INVALID", 2, 2, "lottie tab id is invalid");
            TAB_ID_INVALID = lottieCheckResult3;
            LottieCheckResult lottieCheckResult4 = new LottieCheckResult("TAB_POSITION_INVALID", 3, 3, "lottie tab position is invalid");
            TAB_POSITION_INVALID = lottieCheckResult4;
            LottieCheckResult lottieCheckResult5 = new LottieCheckResult("RESOURCE_LOST", 4, 4, "lottie resource is empty");
            RESOURCE_LOST = lottieCheckResult5;
            LottieCheckResult lottieCheckResult6 = new LottieCheckResult("LOTTIE_URL_EMPTY", 5, 5, "lottie url is empty");
            LOTTIE_URL_EMPTY = lottieCheckResult6;
            LottieCheckResult lottieCheckResult7 = new LottieCheckResult("INDICATOR_COLOR_INVALID", 6, 6, "lottie indicator color is invalid");
            INDICATOR_COLOR_INVALID = lottieCheckResult7;
            LottieCheckResult lottieCheckResult8 = new LottieCheckResult("WIDTH_INVALID", 7, 7, "lottie width is invalid, 0.5<=top radio<=5, 1<bottom width<=60");
            WIDTH_INVALID = lottieCheckResult8;
            LottieCheckResult lottieCheckResult9 = new LottieCheckResult("MARGIN_INVALID", 8, 8, "lottie margin is invalid, need margin>0 & marginRight + marginLeft <= width");
            MARGIN_INVALID = lottieCheckResult9;
            LottieCheckResult lottieCheckResult10 = new LottieCheckResult("PLAY_CONFIG_EMPTY", 9, 9, "lottie play config is empty");
            PLAY_CONFIG_EMPTY = lottieCheckResult10;
            LottieCheckResult lottieCheckResult11 = new LottieCheckResult("REPEAT_COUNT_INVALID", 10, 10, "lottie repeat count is invalid, need -1<=repeatCount<=100");
            REPEAT_COUNT_INVALID = lottieCheckResult11;
            LottieCheckResult lottieCheckResult12 = new LottieCheckResult("EXIT_MODE_INVALID", 11, 11, "lottie exit mode is invalid, need 0 or 1");
            EXIT_MODE_INVALID = lottieCheckResult12;
            LottieCheckResult lottieCheckResult13 = new LottieCheckResult("EXIT_MIN_DURATION_INVALID", 12, 12, "lottie exit min duration is invalid, need x>=5");
            EXIT_MIN_DURATION_INVALID = lottieCheckResult13;
            LottieCheckResult lottieCheckResult14 = new LottieCheckResult("PRAMS_ERROR", 13, 13, "lottie params error, data type error");
            PRAMS_ERROR = lottieCheckResult14;
            LottieCheckResult lottieCheckResult15 = new LottieCheckResult("LOTTIE_ID_LOST", 14, 14, "lottie id is lost");
            LOTTIE_ID_LOST = lottieCheckResult15;
            LottieCheckResult[] lottieCheckResultArr = {lottieCheckResult, lottieCheckResult2, lottieCheckResult3, lottieCheckResult4, lottieCheckResult5, lottieCheckResult6, lottieCheckResult7, lottieCheckResult8, lottieCheckResult9, lottieCheckResult10, lottieCheckResult11, lottieCheckResult12, lottieCheckResult13, lottieCheckResult14, lottieCheckResult15};
            $VALUES = lottieCheckResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lottieCheckResultArr);
        }

        public static LottieCheckResult valueOf(String str) {
            return (LottieCheckResult) Enum.valueOf(LottieCheckResult.class, str);
        }

        public LottieCheckResult(String str, int i, int i2, String str2) {
            this.errorCode = i2;
            this.errorDesc = str2;
        }
    }

    public static C561460LtN LIZIZ(LottieCheckResult lottieCheckResult) {
        return new C561460LtN(false, lottieCheckResult);
    }

    public static List LIZ(JsonArray jsonArray) {
        ArrayList arrayList;
        String asString;
        Object obj;
        Object obj2 = null;
        if (jsonArray == null) {
            arrayList = null;
        } else {
            try {
                arrayList = new ArrayList();
                int size = jsonArray.size();
                for (int i = 0; i < size; i++) {
                    JsonElement jsonElement = jsonArray.get(i);
                    if (jsonElement != null && (asString = jsonElement.getAsString()) != null) {
                        arrayList.add(asString);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ope3.bu.lot.lot.lot10", "gtabposli", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
        }
        Result.m1866constructorimpl(arrayList);
        obj = arrayList;
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (List) obj2;
    }

    @Override // X.InterfaceC561440LtL
    public final C561460LtN check(JsonObject config) {
        Object objCreateFailure;
        JsonElement jsonElement;
        String asString;
        String asString2;
        JsonArray asJsonArray;
        JsonObject asJsonObject;
        String asString3;
        String asString4;
        String asString5;
        String asString6;
        String asString7;
        int asInt;
        boolean zContains;
        boolean zContains2;
        int asInt2;
        int asInt3;
        JsonObject asJsonObject2;
        int asInt4;
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            jsonElement = config.get("lotties");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ope3.bu.lot.lot.lot10", "ch", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (jsonElement == null) {
            return LIZIZ(LottieCheckResult.LOTTIES_LOST);
        }
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonElement.getAsJsonObject().entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!(entry.getValue() instanceof JsonNull)) {
                JsonObject asJsonObject3 = ((JsonElement) entry.getValue()).getAsJsonObject();
                if (asJsonObject3.size() != 0) {
                    JsonElement jsonElement2 = asJsonObject3.get("tab_id");
                    String asString8 = null;
                    if (jsonElement2 != null && (asString = jsonElement2.getAsString()) != null && asString.length() != 0) {
                        JsonElement jsonElement3 = asJsonObject3.get("lottie_id");
                        if (jsonElement3 != null && (asString2 = jsonElement3.getAsString()) != null && asString2.length() != 0) {
                            JsonElement jsonElement4 = asJsonObject3.get("tab_position");
                            if (jsonElement4 != null) {
                                asJsonArray = jsonElement4.getAsJsonArray();
                            } else {
                                asJsonArray = null;
                            }
                            List listLIZ = LIZ(asJsonArray);
                            if (listLIZ != null && !listLIZ.isEmpty()) {
                                JsonElement jsonElement5 = asJsonObject3.get("res");
                                if (jsonElement5 != null && (asJsonObject = jsonElement5.getAsJsonObject()) != null && asJsonObject.size() != 0) {
                                    JsonElement jsonElement6 = asJsonObject.get("unselected_dark_lottie");
                                    if (jsonElement6 != null) {
                                        asString3 = jsonElement6.getAsString();
                                    } else {
                                        asString3 = null;
                                    }
                                    JsonElement jsonElement7 = asJsonObject.get("selected_dark_lottie");
                                    if (jsonElement7 != null) {
                                        asString4 = jsonElement7.getAsString();
                                    } else {
                                        asString4 = null;
                                    }
                                    JsonElement jsonElement8 = asJsonObject.get("unselected_light_lottie");
                                    if (jsonElement8 != null) {
                                        asString5 = jsonElement8.getAsString();
                                    } else {
                                        asString5 = null;
                                    }
                                    JsonElement jsonElement9 = asJsonObject.get("selected_light_lottie");
                                    if (jsonElement9 != null) {
                                        asString6 = jsonElement9.getAsString();
                                    } else {
                                        asString6 = null;
                                    }
                                    String[] strArr = {asString3, asString4, asString5, asString6};
                                    int i = 0;
                                    do {
                                        String str = strArr[i];
                                        if (str != null && str.length() != 0) {
                                            i++;
                                        } else {
                                            return LIZIZ(LottieCheckResult.LOTTIE_URL_EMPTY);
                                        }
                                    } while (i < 4);
                                    JsonElement jsonElement10 = asJsonObject.get("indicator_dark_color");
                                    if (jsonElement10 != null) {
                                        asString7 = jsonElement10.getAsString();
                                    } else {
                                        asString7 = null;
                                    }
                                    JsonElement jsonElement11 = asJsonObject.get("indicator_light_color");
                                    if (jsonElement11 != null) {
                                        asString8 = jsonElement11.getAsString();
                                    }
                                    String[] strArr2 = {asString7, asString8};
                                    int i2 = 0;
                                    do {
                                        String str2 = strArr2[i2];
                                        Regex regex = new Regex("^#[0-9a-fA-F]{6}$");
                                        if (str2 != null && str2.length() != 0 && regex.matches(str2)) {
                                            i2++;
                                        } else {
                                            return LIZIZ(LottieCheckResult.INDICATOR_COLOR_INVALID);
                                        }
                                    } while (i2 < 2);
                                    JsonElement jsonElement12 = asJsonObject.get("width");
                                    if (jsonElement12 != null) {
                                        asInt = jsonElement12.getAsInt();
                                    } else {
                                        asInt = 0;
                                    }
                                    Integer numValueOf = Integer.valueOf(asInt);
                                    if (numValueOf != null && numValueOf.intValue() > 0) {
                                        if (listLIZ.contains("top_tab")) {
                                            zContains = new IntRange(22, 220).contains(numValueOf.intValue());
                                        } else {
                                            zContains = true;
                                        }
                                        if (listLIZ.contains("bottom_tab")) {
                                            zContains2 = new IntRange(22, 60).contains(numValueOf.intValue());
                                        } else {
                                            zContains2 = true;
                                        }
                                        if (zContains && zContains2) {
                                            JsonElement jsonElement13 = asJsonObject.get("margin_right");
                                            int asInt5 = -1;
                                            if (jsonElement13 != null) {
                                                asInt2 = jsonElement13.getAsInt();
                                            } else {
                                                asInt2 = -1;
                                            }
                                            JsonElement jsonElement14 = asJsonObject.get("margin_left");
                                            if (jsonElement14 != null && (asInt3 = jsonElement14.getAsInt()) >= 0 && asInt2 >= 0 && asInt2 + asInt3 <= asInt) {
                                                JsonElement jsonElement15 = asJsonObject3.get("play_config");
                                                if (jsonElement15 != null && (asJsonObject2 = jsonElement15.getAsJsonObject()) != null) {
                                                    JsonElement jsonElement16 = asJsonObject2.get("repeat_count");
                                                    if (jsonElement16 != null && -1 <= (asInt4 = jsonElement16.getAsInt()) && asInt4 < 101) {
                                                        JsonElement jsonElement17 = asJsonObject2.get("exit_mode");
                                                        if (jsonElement17 != null) {
                                                            asInt5 = jsonElement17.getAsInt();
                                                        }
                                                        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1}).contains(Integer.valueOf(asInt5))) {
                                                            return LIZIZ(LottieCheckResult.EXIT_MODE_INVALID);
                                                        }
                                                        JsonElement jsonElement18 = asJsonObject2.get("exit_min_duration");
                                                        if (jsonElement18 == null || jsonElement18.getAsInt() < 5) {
                                                            return LIZIZ(LottieCheckResult.EXIT_MIN_DURATION_INVALID);
                                                        }
                                                    } else {
                                                        return LIZIZ(LottieCheckResult.REPEAT_COUNT_INVALID);
                                                    }
                                                } else {
                                                    return LIZIZ(LottieCheckResult.PLAY_CONFIG_EMPTY);
                                                }
                                            } else {
                                                return LIZIZ(LottieCheckResult.MARGIN_INVALID);
                                            }
                                        }
                                    }
                                    return LIZIZ(LottieCheckResult.WIDTH_INVALID);
                                }
                                return LIZIZ(LottieCheckResult.RESOURCE_LOST);
                            }
                            return LIZIZ(LottieCheckResult.TAB_POSITION_INVALID);
                        }
                        return LIZIZ(LottieCheckResult.LOTTIE_ID_LOST);
                    }
                    return LIZIZ(LottieCheckResult.TAB_ID_INVALID);
                }
                continue;
            }
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            return LIZIZ(LottieCheckResult.PRAMS_ERROR);
        }
        return new C561460LtN();
    }
}
