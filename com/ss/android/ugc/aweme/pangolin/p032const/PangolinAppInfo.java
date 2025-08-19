package com.ss.android.ugc.aweme.pangolin.p032const;

import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Pair;

/* loaded from: classes.dex */
public final class PangolinAppInfo {
    public static final PangolinAppInfo INSTANCE = new PangolinAppInfo();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, kotlin.Pair] */
    public final Pair<String, String> get() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new Pair("5408088", "抖音-Android");
        }
        return (Pair) callScope.getCallResult().value;
    }
}
