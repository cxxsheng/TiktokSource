package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("imsdk_write_msg_fail_opt")
/* loaded from: classes29.dex */
public final class WriteMsgFailOpt {

    @Group(isDefault = true, value = "线上")
    public static final LocalMsgAddOptConfig LIZ = new LocalMsgAddOptConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(607));
}
