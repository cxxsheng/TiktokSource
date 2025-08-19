package com.ss.android.ugc.aweme.network.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("network_restriction_upload_level")
/* loaded from: classes.dex */
public final class NetworkRestrictionMock {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NetworkRestrictionMock$level$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.network.experiment.NetworkRestrictionMock$level$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "network_restriction_upload_level", 31744, 0));
        }
    });
}
