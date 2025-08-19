package com.ss.android.ugc.aweme.account.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("account_sdk_intercept_error_code_white_list")
/* loaded from: classes13.dex */
public final class AccountSDKInterceptErrorCodeWhiteListSettings {

    @Group(isDefault = true, value = "线上对照")
    public static final int[] LIZ = {2046, 2139, 2148, 4023, 2063, 1468, 2140, 2188};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(293));
}
