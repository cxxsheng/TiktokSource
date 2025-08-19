package com.ss.android.ugc.aweme.wavepublish.infini.experiments;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("infini_publish_time_opt_watermark")
/* loaded from: classes11.dex */
public final class InfiniPublishTimeOptWatermark {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(800));
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        boolean z;
        boolean z2 = false;
        if (LIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (LIZ() == 2) {
            z2 = true;
        }
        LIZJ = z2;
    }

    public static boolean LIZIZ(Long l) {
        if (l == null) {
            if (LIZ() == 1 || LIZ() == 2) {
                return true;
            }
            return false;
        }
        if ((LIZ() == 1 || LIZ() == 2) && l.longValue() < ((Number) InfiniPublishTimeOptMaxVideoDuration.LIZ.getValue()).longValue()) {
            return true;
        }
        return false;
    }
}
