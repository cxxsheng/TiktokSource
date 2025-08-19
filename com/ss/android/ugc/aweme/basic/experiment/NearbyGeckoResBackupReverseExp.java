package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("nearby_gecko_cdn_backup_reverse_exp")
/* loaded from: classes.dex */
public final class NearbyGeckoResBackupReverseExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NearbyGeckoResBackupReverseExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.basic.experiment.NearbyGeckoResBackupReverseExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = ABManager.getInstance().getIntValue(true, "nearby_gecko_cdn_backup_reverse_exp", 31744, 0);
            CrashlyticsWrapper.log("NearbyGeckoResBackupReverseExp", "exp : " + intValue);
            return Integer.valueOf(intValue);
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 0) {
            return true;
        }
        return false;
    }
}
