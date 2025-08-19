package com.ss.android.ugc.aweme.homepage.touch.ab;

import X.C01PL;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("ad_intercept_homepage_bubble_config")
/* loaded from: classes.dex */
public final class AdInterceptHomepageBubbleConfig {

    @Group(isDefault = true, value = "默认取值")
    public static final C01PL LIZ = new C01PL(false, null, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<C01PL>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.AdInterceptHomepageBubbleConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01PL invoke() {
            ABManager aBManager = ABManager.getInstance();
            C01PL c01pl = AdInterceptHomepageBubbleConfig.LIZ;
            C01PL c01pl2 = (C01PL) aBManager.getValueSafely(true, "ad_intercept_homepage_bubble_config", 31744, C01PL.class, c01pl);
            if (c01pl2 != null) {
                return c01pl2;
            }
            return c01pl;
        }
    });
}
