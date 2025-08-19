package com.ss.android.ugc.aweme.im.streak.settings;

import X.C20548115Lw;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@SettingsKey("im_streak_pet_widget_settings")
/* loaded from: classes38.dex */
public final class IMStreakPetWidgetSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C20548115Lw LIZ = new C20548115Lw(1, 2, 3, 30, 5000, true, PageSessionHandleDelay.DEFAULT);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(195));

    public static C20548115Lw LIZ() {
        return (C20548115Lw) LIZIZ.getValue();
    }
}
