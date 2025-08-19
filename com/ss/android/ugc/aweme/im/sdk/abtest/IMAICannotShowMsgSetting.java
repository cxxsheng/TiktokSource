package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C2034007rD;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("im_ai_cannot_show_msg_setting")
/* loaded from: classes45.dex */
public final class IMAICannotShowMsgSetting {

    @Group(isDefault = true, value = "线上对照")
    public static final C2034007rD LIZ;
    public static final Lazy LIZIZ;

    static {
        C2034007rD c2034007rD = new C2034007rD();
        c2034007rD.LIZ().put("9989", CollectionsKt__CollectionsKt.emptyList());
        LIZ = c2034007rD;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(575));
    }
}
