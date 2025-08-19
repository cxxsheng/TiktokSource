package com.ss.android.ugc.aweme.setting.performance;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@SettingsKey("studio_create_friends_daily_publish_use_new")
/* loaded from: classes11.dex */
public final class CreationEditQuickPublishNew {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(364));

    public static boolean LIZ() {
        if (LIZIZ() && CreationEditQuickPublishShootWayExp.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
