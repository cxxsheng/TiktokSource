package com.ss.android.ugc.aweme.experiment;

import X.C1252150ia2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.ranges.IntRange;

/* loaded from: classes5.dex */
public final class NoDidFeedServerOptAB {
    public static final List<Integer> LIZ = CollectionsKt___CollectionsKt.toList(new IntRange(8261308, 8261311));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(BuildConfig.VERSION_CODE));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean LIZ() {
        C1252150ia2.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        if (!C1252150ia2.LIZ) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
