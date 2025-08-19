package com.ss.android.ugc.aweme.im.streak.settings;

import X.C1919510zwQ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("im_streak_pet_widget_upload_retry")
/* loaded from: classes33.dex */
public final class IMStreakWidgetRetrySettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C1919510zwQ LIZ = new C1919510zwQ(true, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(399));

    public static C1919510zwQ LIZ() {
        return (C1919510zwQ) LIZIZ.getValue();
    }
}
