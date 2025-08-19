package com.ss.android.ugc.aweme.discover.commodity.middle;

import X.C018O;
import X.C776990UTe;
import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECSearchGuessDataRequestPresenter {
    public static final NextLiveData<C776990UTe> LIZ = new NextLiveData<>();
    public static long LIZIZ = -1;
    public static long LIZJ = -1;
    public static boolean LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ResultType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ResultType[] $VALUES;
        public static final ResultType GUESS_WORDS;

        public static EnumEntries<ResultType> getEntries() {
            return $ENTRIES;
        }

        public static ResultType[] values() {
            return (ResultType[]) $VALUES.clone();
        }

        static {
            ResultType resultType = new ResultType();
            GUESS_WORDS = resultType;
            ResultType[] resultTypeArr = {resultType};
            $VALUES = resultTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resultTypeArr);
        }

        public static ResultType valueOf(String str) {
            return (ResultType) Enum.valueOf(ResultType.class, str);
        }
    }

    public static void LIZJ() {
        LIZ.setValue(null);
        LIZLLL = false;
        LIZIZ = -1L;
        LIZJ = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02cc  */
    /* JADX WARN: Type inference failed for: r1v55, types: [T, java.lang.String] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.ss.android.ugc.aweme.search.model.SearchEnterParam r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 984
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchGuessDataRequestPresenter.LIZIZ(com.ss.android.ugc.aweme.search.model.SearchEnterParam):void");
    }

    public static void LIZ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ec_prefetch_gswords_reason", str);
        jSONObject.put("ec_prefetch_gswords_ab", C018O.LIZ ? 1 : 0);
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("ec_prefetch_gswords_enter_from", str2);
        ApmAgent.monitorEvent("ec_gs_native_request_condition", jSONObject, null, null);
    }
}
