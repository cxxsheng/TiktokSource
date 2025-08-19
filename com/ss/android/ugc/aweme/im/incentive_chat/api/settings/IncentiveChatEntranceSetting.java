package com.ss.android.ugc.aweme.im.incentive_chat.api.settings;

import X.C1855760yHb;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_incentive_chat_settings")
/* loaded from: classes31.dex */
public final class IncentiveChatEntranceSetting {

    @Group(isDefault = true, value = "默认功能全部打开")
    public static final C1855760yHb LIZ = new C1855760yHb(Boolean.TRUE, 30, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, "回关朋友后，一起聊天开红包", Boolean.FALSE, Boolean.TRUE, true, 7);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(382));

    public static C1855760yHb LIZ() {
        return (C1855760yHb) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        return Intrinsics.areEqual(LIZ().LJFF(), Boolean.TRUE);
    }

    public static boolean LIZJ() {
        return Intrinsics.areEqual(LIZ().LJII(), Boolean.TRUE);
    }

    public static boolean LIZLLL() {
        return Intrinsics.areEqual(LIZ().LJIILJJIL(), Boolean.TRUE);
    }
}
