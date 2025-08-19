package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1747160vSR;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_live_subscription_group_text")
/* loaded from: classes17.dex */
public final class ImGroupAutoRemoveExpiredVipTextSetting {

    @Group(isDefault = true, value = "默认文案")
    public static final C1747160vSR LIZ = new C1747160vSR();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(689));

    public static C1747160vSR LIZ() {
        return (C1747160vSR) LIZIZ.getValue();
    }
}
