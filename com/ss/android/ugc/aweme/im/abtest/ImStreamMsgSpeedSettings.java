package com.ss.android.ugc.aweme.im.abtest;

import X.C1746760vRn;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_stream_msg_speed_setting")
/* loaded from: classes29.dex */
public final class ImStreamMsgSpeedSettings {

    @Group(isDefault = true, value = "默认")
    public static final C1746760vRn LIZ = new C1746760vRn(100L, 30L, 120L, 500L);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(262));
}
