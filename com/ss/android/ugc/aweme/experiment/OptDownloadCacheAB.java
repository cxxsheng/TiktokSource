package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("opt_download_cache_ab")
/* loaded from: classes.dex */
public final class OptDownloadCacheAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((OptDownloadCacheAB$sValue$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.experiment.OptDownloadCacheAB$sValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(ABManager.getInstance().getLongValue(true, "opt_download_cache_ab", 31744, -1L));
        }
    });
}
