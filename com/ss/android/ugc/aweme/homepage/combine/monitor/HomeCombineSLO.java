package com.ss.android.ugc.aweme.homepage.combine.monitor;

import X.C561490LtQ;
import X.InterfaceC561500LtR;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HomeCombineSLO extends C561490LtQ {
    public static final HomeCombineSLO LJ = new HomeCombineSLO();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Error implements InterfaceC561500LtR {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Error[] $VALUES;
        public static final Error DATA_EMPTY;
        public static final Error JSON_EMPTY;
        public static final Error JSON_PARSE_ERROR;
        public static final Error REQUEST_EXPIRE;
        public final int errorCode;
        public final String errorDesc;
        public final int statusCode = getErrorCode() / 1000;

        public static EnumEntries<Error> getEntries() {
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

        public static Error[] values() {
            return (Error[]) $VALUES.clone();
        }

        static {
            Error error = new Error("REQUEST_EXPIRE", 0, 1, "request expire");
            REQUEST_EXPIRE = error;
            Error error2 = new Error("DATA_EMPTY", 1, 5001, "data is empty");
            DATA_EMPTY = error2;
            Error error3 = new Error("JSON_PARSE_ERROR", 2, 4001, "json parse error");
            JSON_PARSE_ERROR = error3;
            Error error4 = new Error("JSON_EMPTY", 3, 4002, "json is empty");
            JSON_EMPTY = error4;
            Error[] errorArr = {error, error2, error3, error4};
            $VALUES = errorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(errorArr);
        }

        public static Error valueOf(String str) {
            return (Error) Enum.valueOf(Error.class, str);
        }

        public Error(String str, int i, int i2, String str2) {
            this.errorCode = i2;
            this.errorDesc = str2;
        }
    }

    public HomeCombineSLO() {
        super("homepage_combine");
    }

    public static Map LJI(String reqScene, String resModule, String resLogId) {
        Intrinsics.checkNotNullParameter(reqScene, "reqScene");
        Intrinsics.checkNotNullParameter(resModule, "resModule");
        Intrinsics.checkNotNullParameter(resLogId, "resLogId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("req_scene", reqScene);
        linkedHashMap.put("res_module", resModule);
        linkedHashMap.put("res_log_id", resLogId);
        return linkedHashMap;
    }

    public static Map LJII(int i, String reqScene, List reqModules, List resModules, String resLogId) {
        Intrinsics.checkNotNullParameter(reqModules, "reqModules");
        Intrinsics.checkNotNullParameter(reqScene, "reqScene");
        Intrinsics.checkNotNullParameter(resModules, "resModules");
        Intrinsics.checkNotNullParameter(resLogId, "resLogId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = reqModules.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("req_module_");
            sb.append(str);
            linkedHashMap.put(StringBuilderCache.release(sb), 1);
        }
        linkedHashMap.put("req_scene", reqScene);
        linkedHashMap.put("req_retry_count", Integer.valueOf(i));
        Iterator it2 = resModules.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("res_module_");
            sb2.append(str2);
            linkedHashMap.put(StringBuilderCache.release(sb2), 1);
        }
        linkedHashMap.put("res_log_id", resLogId);
        return linkedHashMap;
    }
}
