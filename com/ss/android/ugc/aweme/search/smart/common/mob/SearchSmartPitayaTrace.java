package com.ss.android.ugc.aweme.search.smart.common.mob;

import X.C1212880hYh;
import X.C1213000hYt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.smart.common.utils.SearchSmartTools;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.EnableTraceCardListSettings;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchSmartPitayaTrace {
    public final C1213000hYt LIZ;
    public String LIZIZ;
    public Integer LIZJ;
    public String LIZLLL;
    public long LJ;
    public boolean LJFF;
    public String LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public long LJIJJ;
    public long LJIJJLI;
    public long LJIL;
    public long LJJ;
    public final Map<String, String> LJJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ErrorCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ErrorCode[] $VALUES;
        public static final ErrorCode BUSINESS_FORBIDDEN_REPLACE;
        public static final ErrorCode CACHE_DATA_ERROR;
        public static final ErrorCode FAKE_RERANK;
        public static final ErrorCode FREQUENCY_INVALID;
        public static final ErrorCode INPUT_TRANSLATION_FAILED;
        public static final ErrorCode NOT_LOGIN_INVALID;
        public static final ErrorCode PACKAGE_NOT_FOUND;
        public static final ErrorCode PITAYA_ERROR;
        public static final ErrorCode REQUEST_CANCEL;
        public static final ErrorCode REQUEST_FAILED;
        public static final ErrorCode REQUEST_NO_DIFF;
        public static final ErrorCode RERANK_FAILED;
        public static final ErrorCode RESULT_DATA_EMPTY;
        public static final ErrorCode RESULT_FAILED;
        public static final ErrorCode VISIBLE_CHANGED;
        public final int errorId;

        public static EnumEntries<ErrorCode> getEntries() {
            return $ENTRIES;
        }

        public final int getErrorId() {
            return this.errorId;
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) $VALUES.clone();
        }

        static {
            ErrorCode errorCode = new ErrorCode("PACKAGE_NOT_FOUND", 0, 101);
            PACKAGE_NOT_FOUND = errorCode;
            ErrorCode errorCode2 = new ErrorCode("PITAYA_ERROR", 1, 102);
            PITAYA_ERROR = errorCode2;
            ErrorCode errorCode3 = new ErrorCode("FREQUENCY_INVALID", 2, 103);
            FREQUENCY_INVALID = errorCode3;
            ErrorCode errorCode4 = new ErrorCode("INPUT_TRANSLATION_FAILED", 3, 104);
            INPUT_TRANSLATION_FAILED = errorCode4;
            ErrorCode errorCode5 = new ErrorCode("REQUEST_FAILED", 4, 105);
            REQUEST_FAILED = errorCode5;
            ErrorCode errorCode6 = new ErrorCode("RESULT_DATA_EMPTY", 5, 112);
            RESULT_DATA_EMPTY = errorCode6;
            ErrorCode errorCode7 = new ErrorCode("RESULT_FAILED", 6, 113);
            RESULT_FAILED = errorCode7;
            ErrorCode errorCode8 = new ErrorCode("REQUEST_CANCEL", 7, 114);
            REQUEST_CANCEL = errorCode8;
            ErrorCode errorCode9 = new ErrorCode("NOT_LOGIN_INVALID", 8, 117);
            NOT_LOGIN_INVALID = errorCode9;
            ErrorCode errorCode10 = new ErrorCode("REQUEST_NO_DIFF", 9, 106);
            REQUEST_NO_DIFF = errorCode10;
            ErrorCode errorCode11 = new ErrorCode("BUSINESS_FORBIDDEN_REPLACE", 10, 107);
            BUSINESS_FORBIDDEN_REPLACE = errorCode11;
            ErrorCode errorCode12 = new ErrorCode("RERANK_FAILED", 11, 108);
            RERANK_FAILED = errorCode12;
            ErrorCode errorCode13 = new ErrorCode("FAKE_RERANK", 12, 115);
            FAKE_RERANK = errorCode13;
            ErrorCode errorCode14 = new ErrorCode("CACHE_DATA_ERROR", 13, 110);
            CACHE_DATA_ERROR = errorCode14;
            ErrorCode errorCode15 = new ErrorCode("VISIBLE_CHANGED", 14, 111);
            VISIBLE_CHANGED = errorCode15;
            ErrorCode[] errorCodeArr = {errorCode, errorCode2, errorCode3, errorCode4, errorCode5, errorCode6, errorCode7, errorCode8, errorCode9, errorCode10, errorCode11, errorCode12, errorCode13, errorCode14, errorCode15};
            $VALUES = errorCodeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(errorCodeArr);
        }

        public static ErrorCode valueOf(String str) {
            return (ErrorCode) Enum.valueOf(ErrorCode.class, str);
        }

        public ErrorCode(String str, int i, int i2) {
            this.errorId = i2;
        }
    }

    public final void LJFF() throws JSONException {
        String str;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("business_name", this.LIZ.LIZ);
            jSONObject.put("pitaya_trace_id", this.LIZ.LJ);
            jSONObject.put("status", this.LIZIZ);
            jSONObject.put("trigger_source", this.LIZ.LIZIZ);
            C1212880hYh c1212880hYh = this.LIZ.LIZLLL;
            String str3 = null;
            if (c1212880hYh != null) {
                str = c1212880hYh.LIZIZ;
            } else {
                str = null;
            }
            jSONObject.put("search_source", str);
            C1212880hYh c1212880hYh2 = this.LIZ.LIZLLL;
            if (c1212880hYh2 != null) {
                str2 = c1212880hYh2.LIZJ;
            } else {
                str2 = null;
            }
            jSONObject.put("channel", str2);
            jSONObject.put(Scene.SCENE_SERVICE, this.LIZ.LJFF);
            C1212880hYh c1212880hYh3 = this.LIZ.LIZLLL;
            if (c1212880hYh3 != null) {
                str3 = c1212880hYh3.LIZLLL;
            }
            jSONObject.put("search_id", str3);
            jSONObject.put("error_code", this.LIZJ);
            jSONObject.put("error_msg", this.LIZLLL);
            jSONObject.put("has_input_params_miss", this.LJFF);
            jSONObject.put("input_params_miss_list", this.LJI);
            jSONObject.put("duration_total", RangesKt___RangesKt.coerceAtLeast(jCurrentTimeMillis - this.LJ, -1L));
            jSONObject.put("get_pitaya_package_duration", RangesKt___RangesKt.coerceAtLeast(this.LJIIIIZZ - this.LJII, -1L));
            jSONObject.put("pitaya_precheck_duration", RangesKt___RangesKt.coerceAtLeast(this.LJIIJ - this.LJIIIZ, -1L));
            jSONObject.put("input_translation_duration", RangesKt___RangesKt.coerceAtLeast(this.LJIIL - this.LJIIJJI, -1L));
            jSONObject.put("request_pitaya_duration", RangesKt___RangesKt.coerceAtLeast(this.LJIILJJIL - this.LJIILIIL, -1L));
            jSONObject.put("result_duration", RangesKt___RangesKt.coerceAtLeast(this.LJIILLIIL - this.LJIILL, -1L));
            if (Intrinsics.areEqual(this.LIZ.LIZ, "general_search_common_rerank")) {
                LIZIZ(jSONObject);
            }
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_smart_chain_trace", jSONObject, "com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace", "com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace", "post", "()V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sma.com.mob.sea174", "po", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public SearchSmartPitayaTrace(C1213000hYt searchSmartContext) {
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        this.LIZ = searchSmartContext;
        this.LIZIZ = "try_to_run_chain";
        this.LJJI = new LinkedHashMap();
    }

    public final void LIZJ(boolean z) {
        String str;
        this.LJIIJ = System.currentTimeMillis();
        if (z) {
            str = "valid_run_chain";
        } else {
            str = "invalid_run_chain";
        }
        this.LIZIZ = str;
        SearchSmartTools.LIZIZ(str, true, false);
    }

    public final void LIZLLL(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LJIIIIZZ = System.currentTimeMillis();
        this.LIZIZ = status;
        SearchSmartTools.LIZIZ(status, true, false);
    }

    public final void LJ(boolean z) {
        String str;
        this.LJIJ = System.currentTimeMillis();
        if (z) {
            str = "request_diff";
        } else {
            str = "request_no_diff";
        }
        this.LIZIZ = str;
        SearchSmartTools.LIZIZ(str, true, false);
    }

    public final void LIZIZ(JSONObject jSONObject) throws JSONException {
        Object objOpt;
        Object objOpt2;
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = this.LIZ.LJIIJ;
            Object objOpt3 = null;
            if (jSONObject3 != null && (jSONObjectOptJSONObject = jSONObject3.optJSONObject("first_candidate_doc")) != null) {
                objOpt = jSONObjectOptJSONObject.opt("rank");
            } else {
                objOpt = null;
            }
            jSONObject2.put("trigger_rank", objOpt);
            if (((Boolean) EnableTraceCardListSettings.LIZ.getValue()).booleanValue()) {
                JSONObject jSONObject4 = this.LIZ.LJIIIZ;
                if (jSONObject4 != null) {
                    objOpt2 = jSONObject4.opt("candidate_doc_list");
                } else {
                    objOpt2 = null;
                }
                JSONObject jSONObject5 = this.LIZ.LJIIJ;
                if (jSONObject5 != null) {
                    objOpt3 = jSONObject5.opt("rerank_result");
                }
                jSONObject2.put("origin_item_list", objOpt2);
                jSONObject2.put("return_item_list", objOpt3);
            }
            this.LIZ.getClass();
            jSONObject2.put("dynamic_search", false);
            for (Map.Entry entry : ((LinkedHashMap) this.LJJI).entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
            jSONObject.put("extra_params", jSONObject2);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("pitaya_result_check_duration", RangesKt___RangesKt.coerceAtLeast(this.LJIJ - this.LJIIZILJ, -1L));
            jSONObject6.put("business_logic_check_duration", RangesKt___RangesKt.coerceAtLeast(this.LJIJJ - this.LJIJI, -1L));
            jSONObject6.put("rerank_logic_run_duration", RangesKt___RangesKt.coerceAtLeast(this.LJIL - this.LJIJJLI, -1L));
            jSONObject6.put("cache_data_duration", RangesKt___RangesKt.coerceAtLeast(this.LJJ - this.LJIIZILJ, -1L));
            jSONObject.put("duration", jSONObject6);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sma.com.mob.sea174", "aprerp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJJI.put(key, value);
    }
}
