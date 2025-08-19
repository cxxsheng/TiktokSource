package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C15HQ;
import X.C1740710vI2;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@SettingsKey("im_close_friend_push_guide_setting")
/* loaded from: classes38.dex */
public final class CloseFriendPushDialogExitSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C15HQ LIZ = new C15HQ(3, 30, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11487a), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114876), C1740710vI2.LIZJ().getString(R.string.__res_0x7f1146ff), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114701));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(144));

    public static C15HQ LIZ() {
        return (C15HQ) LIZIZ.getValue();
    }
}
