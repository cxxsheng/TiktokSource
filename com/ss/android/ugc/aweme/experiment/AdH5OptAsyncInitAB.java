package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ad_h5_opt_async_init")
/* loaded from: classes.dex */
public final class AdH5OptAsyncInitAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdH5OptAsyncInitAB$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.AdH5OptAsyncInitAB$isEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_h5_opt_async_init", 31744, false));
        }
    });
}
