package com.ss.android.ugc.aweme.publish;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

@ABKey("publish_fail_auth_key_invalid_error_code_setting")
/* loaded from: classes11.dex */
public final class PublishFailAuthKeyInvalidErrorCodeSetting {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(331));

    public static boolean LIZ(String errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (errorCode.length() == 0) {
            return false;
        }
        return ((HashSet) LIZIZ.getValue()).contains(errorCode);
    }
}
