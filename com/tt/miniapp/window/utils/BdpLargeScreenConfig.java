package com.tt.miniapp.window.utils;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class BdpLargeScreenConfig {
    public static final BdpLargeScreenConfig INSTANCE = new BdpLargeScreenConfig();
    public static final Lazy largeScreenConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(306));
    public static final Lazy largeScreenConfigFollowHost$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(151));
    public static final Lazy largeScreenConfigAd$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(150));
    public static final Lazy largeScreenConfigForeground$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(152));
    public static final Lazy largeScreenConfigListenerConfigChange$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(153));
    public static final Lazy largeScreenResizableTimeOut$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(154));

    public final JSONObject getLargeScreenConfig() {
        return (JSONObject) largeScreenConfig$delegate.getValue();
    }

    public final boolean getLargeScreenConfigAd() {
        return ((Boolean) largeScreenConfigAd$delegate.getValue()).booleanValue();
    }

    public final boolean getLargeScreenConfigFollowHost() {
        return ((Boolean) largeScreenConfigFollowHost$delegate.getValue()).booleanValue();
    }

    public final boolean getLargeScreenConfigForeground() {
        return ((Boolean) largeScreenConfigForeground$delegate.getValue()).booleanValue();
    }

    public final boolean getLargeScreenConfigListenerConfigChange() {
        return ((Boolean) largeScreenConfigListenerConfigChange$delegate.getValue()).booleanValue();
    }

    public final long getLargeScreenResizableTimeOut() {
        return ((Number) largeScreenResizableTimeOut$delegate.getValue()).longValue();
    }
}
