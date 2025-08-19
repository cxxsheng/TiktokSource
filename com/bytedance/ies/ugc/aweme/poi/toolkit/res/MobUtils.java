package com.bytedance.ies.ugc.aweme.poi.toolkit.res;

import X.C1002310c54;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MobUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FailCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FailCode[] $VALUES;
        public static final FailCode INIT;

        public static EnumEntries<FailCode> getEntries() {
            return $ENTRIES;
        }

        public static FailCode[] values() {
            return (FailCode[]) $VALUES.clone();
        }

        static {
            FailCode failCode = new FailCode();
            INIT = failCode;
            FailCode[] failCodeArr = {failCode};
            $VALUES = failCodeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(failCodeArr);
        }

        public static FailCode valueOf(String str) {
            return (FailCode) Enum.valueOf(FailCode.class, str);
        }
    }

    public static void LIZ(FailCode failCode, String str) {
        Intrinsics.checkNotNullParameter(failCode, "failCode");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("code", String.valueOf(failCode.ordinal()));
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("msg", str);
        C1002310c54.LIZJ("poi_local_res_load_error", MapsKt__MapsKt.hashMapOf(pairArr));
    }
}
