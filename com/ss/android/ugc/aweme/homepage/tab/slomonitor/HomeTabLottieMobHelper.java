package com.ss.android.ugc.aweme.homepage.tab.slomonitor;

import X.InterfaceC561500LtR;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieScope;
import java.util.Map;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HomeTabLottieMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LottieError implements InterfaceC561500LtR {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LottieError[] $VALUES;
        public static final LottieError CANCELED;
        public static final LottieError LOTTIE_OFFLINE;
        public static final LottieError NO_OPERATION_CONFIG;
        public static final LottieError PARAMS_INVALID;
        public static final LottieError PIZZA_VERIFY_FAILED;
        public static final LottieError PLAY_FAILED;
        public static final LottieError RETRY_TIME_UP;
        public static final LottieError SET_URL_FAILED;
        public static final LottieError SUCCESS;
        public static final LottieError TAB_ID_UNMATCHED;
        public static final LottieError TAB_POSITION_UNMATCHED;
        public static final LottieError UNKNOWN;
        public final int errorCode;
        public final String errorDesc;
        public final int statusCode;

        public static EnumEntries<LottieError> getEntries() {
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

        public static LottieError[] values() {
            return (LottieError[]) $VALUES.clone();
        }

        static {
            LottieError lottieError = new LottieError("SUCCESS", 0, 0, "");
            SUCCESS = lottieError;
            LottieError lottieError2 = new LottieError("UNKNOWN", 1, -1, "inner error: unknown");
            UNKNOWN = lottieError2;
            LottieError lottieError3 = new LottieError("SET_URL_FAILED", 2, 1, "inner error: set url failed");
            SET_URL_FAILED = lottieError3;
            LottieError lottieError4 = new LottieError("PARAMS_INVALID", 3, 2, "params invalid");
            PARAMS_INVALID = lottieError4;
            LottieError lottieError5 = new LottieError("PIZZA_VERIFY_FAILED", 4, 4, "pizza verify failed");
            PIZZA_VERIFY_FAILED = lottieError5;
            LottieError lottieError6 = new LottieError("CANCELED", 5, 5, "canceled");
            CANCELED = lottieError6;
            LottieError lottieError7 = new LottieError("NO_OPERATION_CONFIG", 6, 6, "no operation config");
            NO_OPERATION_CONFIG = lottieError7;
            LottieError lottieError8 = new LottieError("TAB_ID_UNMATCHED", 7, 7, "tab id unmatched");
            TAB_ID_UNMATCHED = lottieError8;
            LottieError lottieError9 = new LottieError("TAB_POSITION_UNMATCHED", 8, 8, "tab position unmatched");
            TAB_POSITION_UNMATCHED = lottieError9;
            LottieError lottieError10 = new LottieError("PLAY_FAILED", 9, 9, "inner error: play failed");
            PLAY_FAILED = lottieError10;
            LottieError lottieError11 = new LottieError("LOTTIE_OFFLINE", 10, 10, "lottie offline");
            LOTTIE_OFFLINE = lottieError11;
            LottieError lottieError12 = new LottieError("RETRY_TIME_UP", 11, 11, "retry time up");
            RETRY_TIME_UP = lottieError12;
            LottieError[] lottieErrorArr = {lottieError, lottieError2, lottieError3, lottieError4, lottieError5, lottieError6, lottieError7, lottieError8, lottieError9, lottieError10, lottieError11, lottieError12};
            $VALUES = lottieErrorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lottieErrorArr);
        }

        public static LottieError valueOf(String str) {
            return (LottieError) Enum.valueOf(LottieError.class, str);
        }

        public LottieError(String str, int i, int i2, String str2) {
            int i3;
            this.errorCode = i2;
            this.errorDesc = str2;
            if (getErrorCode() == 0) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            this.statusCode = i3;
        }
    }

    public static void LIZ(String lottieId, String lottieType, String tabId, String tabPosition, LottieError result) {
        Intrinsics.checkNotNullParameter(lottieId, "lottieId");
        Intrinsics.checkNotNullParameter(lottieType, "lottieType");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabPosition, "tabPosition");
        Intrinsics.checkNotNullParameter(result, "result");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("hp_success", result.getStatusCode());
        eventMapBuilderNewBuilder.appendParam("hp_lottie_id", lottieId);
        eventMapBuilderNewBuilder.appendParam("hp_lottie_type", lottieType);
        eventMapBuilderNewBuilder.appendParam("hp_tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("hp_tab_position", tabPosition);
        eventMapBuilderNewBuilder.appendParam("hp_error_code", result.getErrorCode());
        eventMapBuilderNewBuilder.appendParam("hp_error_desc", result.getErrorDesc());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_show_tab_lottie", mapBuilder, "com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomeTabLottieMobHelper", "com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomeTabLottieMobHelper", "mobLottieShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/homepage/tab/slomonitor/HomeTabLottieMobHelper$LottieError;)V", "0");
        Lazy lazy = TabLottieScope.LIZ;
        TabLottieScope.LIZ("mobLottieShow: params = " + mapBuilder);
    }
}
