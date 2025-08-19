package com.ss.android.ugc.aweme.setting.performance;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

@ABKey("publish_privacy_params_opt")
/* loaded from: classes40.dex */
public final class PublishPrivacyParamsOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(874));

    public static boolean LIZ(String str) {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            String[] strArr = PublishPrivacyParamsOptShootWayBlackList.LIZ;
            if (str == null || Intrinsics.areEqual(str, "") || !ArraysKt___ArraysKt.contains((String[]) PublishPrivacyParamsOptShootWayBlackList.LIZIZ.getValue(), str)) {
                return true;
            }
        }
        return false;
    }
}
