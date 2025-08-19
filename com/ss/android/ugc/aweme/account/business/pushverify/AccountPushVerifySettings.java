package com.ss.android.ugc.aweme.account.business.pushverify;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("account_push_verify")
/* loaded from: classes13.dex */
public final class AccountPushVerifySettings {

    @Group(isDefault = true, value = "default")
    public static final PushConfigData LIZ = new PushConfigData("1. 抖音Pad已经给你的手机发送了推送通知\n2. 你可以直接打开抖音App或者点击推送通知进入到登录确认页面\n3. 该推送的有效期是5分钟，如超时未确认，请选择其他方式或重新确认", 5000, 300);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(245));
}
