package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_custom_service")
/* loaded from: classes6.dex */
public final class ImCustomerServiceSettings {

    @Group(isDefault = true, value = "默认开启，间隔30分钟")
    public static final ImCustomerAutoReplayConfig LIZ = new ImCustomerAutoReplayConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS310S0000000_13.get$arr$(177));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(178));
}
