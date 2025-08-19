package com.ss.android.ugc.aweme.commercialize.utils;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ad_feed_platform_ab")
/* loaded from: classes13.dex */
public final class AdFeedContextRefactorAB {
    public static final AdFeedContextRefactorAB LIZ = new AdFeedContextRefactorAB();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AdFeedContextRefactorAB$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.utils.AdFeedContextRefactorAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_feed_platform_ab", 31744, false));
        }
    });
}
