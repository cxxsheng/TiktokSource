package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class OfflinePBDecodeOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.OfflinePBDecodeOptAB$fetchDecodeExp$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "offline_mode_pb_decode_exp", 31744, true));
        }
    });
}
