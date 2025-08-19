package com.ss.android.ugc.aweme.rewarded_ad.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("enable_pangolin_ad_sdk")
/* loaded from: classes40.dex */
public final class EnablePangolinAdSdk {
    public static final EnablePangolinAdSdk INSTANCE = new EnablePangolinAdSdk();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(851));

    public final boolean get() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
