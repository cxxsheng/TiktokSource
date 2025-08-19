package com.ss.android.ugc.aweme.trade.goods.opt;

import X.C16UO;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GoodsLynxTimingApiManager {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FLAG {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FLAG[] $VALUES;
        public static final FLAG COMMON;
        public static final FLAG DEFAULT_VIEW_RENDER;
        public static final FLAG PRELOAD;

        public static EnumEntries<FLAG> getEntries() {
            return $ENTRIES;
        }

        public static FLAG[] values() {
            return (FLAG[]) $VALUES.clone();
        }

        static {
            FLAG flag = new FLAG("COMMON", 0);
            COMMON = flag;
            FLAG flag2 = new FLAG("PRELOAD", 1);
            PRELOAD = flag2;
            FLAG flag3 = new FLAG("DEFAULT_VIEW_RENDER", 2);
            DEFAULT_VIEW_RENDER = flag3;
            FLAG[] flagArr = {flag, flag2, flag3};
            $VALUES = flagArr;
            $ENTRIES = EnumEntriesKt.enumEntries(flagArr);
        }

        public static FLAG valueOf(String str) {
            return (FLAG) Enum.valueOf(FLAG.class, str);
        }

        public FLAG(String str, int i) {
        }
    }

    public static void LIZ(Map data, FLAG flag) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(flag, "flag");
        int i = C16UO.LIZ[flag.ordinal()];
        if (i != 1) {
            if (i != 2) {
                data.put("__lynx_timing_flag", "__lynx_timing_actual_fmp");
                return;
            } else {
                data.put("__lynx_timing_flag", "__lynx_default_view_render_actual_fmp");
                return;
            }
        }
        data.put("__lynx_timing_flag", "__lynx_preload_actual_fmp");
    }
}
