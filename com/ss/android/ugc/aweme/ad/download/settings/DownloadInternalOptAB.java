package com.ss.android.ugc.aweme.ad.download.settings;

import X.C2319031FjG;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("download_internal_opt_ab")
/* loaded from: classes.dex */
public final class DownloadInternalOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DownloadInternalOptAB$sValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ad.download.settings.DownloadInternalOptAB$sValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 1;
            if (!C2319031FjG.LJ()) {
                intValue = ABManager.getInstance().getIntValue(true, "download_internal_opt_ab", 31744, 0);
            }
            return Integer.valueOf(intValue);
        }
    });
}
