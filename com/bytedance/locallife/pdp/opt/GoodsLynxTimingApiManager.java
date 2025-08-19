package com.bytedance.locallife.pdp.opt;

import X.C16UN;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GoodsLynxTimingApiManager {
    public static final /* synthetic */ int LIZ = 0;

    public enum FLAG {
        COMMON,
        PRELOAD,
        DEFAULT_VIEW_RENDER
    }

    public static void LIZ(Map data, FLAG flag) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(flag, "flag");
        int i = C16UN.LIZ[flag.ordinal()];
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
