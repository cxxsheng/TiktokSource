package com.ss.android.ugc.aweme.discover.lynx.abtest;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("reload_template_event_cache")
/* loaded from: classes15.dex */
public final class ReloadTemplateEventCache {
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "reload_template_event_cache", 31744, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(226));
}
