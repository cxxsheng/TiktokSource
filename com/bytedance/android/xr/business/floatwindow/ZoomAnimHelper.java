package com.bytedance.android.xr.business.floatwindow;

import X.C1814110xCQ;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public final class ZoomAnimHelper {
    public static final ZoomAnimHelper LIZ = new ZoomAnimHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ZoomAnimHelper$ZOOM_ANIM_SLOW$2) new Function0<Long>() { // from class: com.bytedance.android.xr.business.floatwindow.ZoomAnimHelper$ZOOM_ANIM_SLOW$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(XrConfigFetchImpl.LJJJJI().LJJIIZ());
        }
    });
    public static final float LIZJ = C1814110xCQ.LIZIZ(20);

    public static long LIZ() {
        return ((Number) LIZIZ.getValue()).longValue();
    }

    static {
        C1814110xCQ.LIZIZ(8);
    }
}
