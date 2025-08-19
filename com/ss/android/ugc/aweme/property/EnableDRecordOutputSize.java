package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tools_vq_record_bytebench_d_record_output_size")
/* loaded from: classes.dex */
public final class EnableDRecordOutputSize {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EnableDRecordOutputSize$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.property.EnableDRecordOutputSize$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_vq_record_bytebench_d_record_output_size", 31744, true));
        }
    });
}
