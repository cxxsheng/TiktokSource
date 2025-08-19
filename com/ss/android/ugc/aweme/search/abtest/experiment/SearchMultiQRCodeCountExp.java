package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_vision_multi_qrcode_max_count")
/* loaded from: classes.dex */
public final class SearchMultiQRCodeCountExp {
    public static Integer LIZ;

    static {
        new SearchMultiQRCodeCountExp();
    }

    @JvmStatic
    public static final int get() {
        if (LIZ == null) {
            LIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_vision_multi_qrcode_max_count", 31744, -1));
        }
        Integer num = LIZ;
        Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
        return num.intValue();
    }
}
