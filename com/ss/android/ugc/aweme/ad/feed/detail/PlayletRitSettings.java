package com.ss.android.ugc.aweme.ad.feed.detail;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("playlet_rit_info")
/* loaded from: classes17.dex */
public final class PlayletRitSettings {
    public static final int LIZ;
    public static final int LIZIZ;

    @Group(isDefault = true)
    public static final PlayletRit LIZJ;
    public static final Lazy LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Integer] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 40132;
        }
        LIZ = ((Number) callScope.getCallResult().value).intValue();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = 40131;
        }
        LIZIZ = ((Number) callScope2.getCallResult().value).intValue();
        LIZJ = new PlayletRit();
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(142));
    }
}
