package com.ss.android.ugc.aweme.im.streak.fake.config;

import X.C963170b3w;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_consecutive_chat_fake_params")
/* loaded from: classes17.dex */
public final class ConsecutiveChatFakeParams {

    @Group(isDefault = true, value = "默认配置")
    public static final C963170b3w LIZ = new C963170b3w(0.0f, 0, 0, 0, false, 0, 0, 0, 255, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(715));

    public static C963170b3w LIZ() {
        return (C963170b3w) LIZIZ.getValue();
    }
}
