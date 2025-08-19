package com.ss.android.ugc.aweme.im.sdk.setting;

import X.C1842180xvh;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_incentive_share_task_settings")
/* loaded from: classes31.dex */
public final class IMIncentiveShareTaskSettings {

    @Group
    public static final C1842180xvh LIZ = new C1842180xvh(true, 1, 5, 2);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(704));

    public static C1842180xvh LIZ() {
        return (C1842180xvh) LIZIZ.getValue();
    }
}
