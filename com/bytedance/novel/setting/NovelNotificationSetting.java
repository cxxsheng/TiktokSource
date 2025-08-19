package com.bytedance.novel.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@SettingsKey("novel_notification_settings")
/* loaded from: classes42.dex */
public final class NovelNotificationSetting {
    public static final NovelNotificationSetting LIZ = new NovelNotificationSetting();

    @Group(isDefault = true, value = "default")
    public static final NovelNotificationConfig LIZIZ = new NovelNotificationConfig(false);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(45));
}
