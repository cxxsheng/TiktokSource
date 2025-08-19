package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("record_preview_size_by_bytebench")
/* loaded from: classes9.dex */
public final class RecordVideoSizeByBytebench {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(350));

    @JvmStatic
    public static final boolean LIZ() {
        if (RecordComponentsPerfExperiment.LIZ()) {
            return ((Boolean) LIZ.getValue()).booleanValue();
        }
        return ABManager.getInstance().getBooleanValue(true, "record_preview_size_by_bytebench", 31744, false);
    }
}
