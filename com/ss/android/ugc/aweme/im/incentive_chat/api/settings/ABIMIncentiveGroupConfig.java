package com.ss.android.ugc.aweme.im.incentive_chat.api.settings;

import X.C1748650vUq;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_group_incentive_config")
/* loaded from: classes29.dex */
public final class ABIMIncentiveGroupConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final C1748650vUq LIZ = new C1748650vUq(0, null, null, null, 0, 31, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(474));

    public static C1748650vUq LIZ() {
        return (C1748650vUq) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        if (LIZ().LIZJ() == 1) {
            return true;
        }
        return false;
    }
}
