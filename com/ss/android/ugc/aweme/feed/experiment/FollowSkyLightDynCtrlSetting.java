package com.ss.android.ugc.aweme.feed.experiment;

import X.C2006907mq;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("skylight_dynamic_control_config")
/* loaded from: classes45.dex */
public final class FollowSkyLightDynCtrlSetting {

    @Group("天窗的默认控制参数")
    public static final C2006907mq LIZ;
    public static final Lazy LIZIZ;

    static {
        new FollowSkyLightDynCtrlSetting();
        LIZ = new C2006907mq(7, 7, 7);
        Lazy lazy = LazyKt__LazyJVMKt.lazy((FollowSkyLightDynCtrlSetting$config$2) new Function0<C2006907mq>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FollowSkyLightDynCtrlSetting$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C2006907mq invoke() {
                C2006907mq c2006907mq = FollowSkyLightDynCtrlSetting.LIZ;
                SettingsManager settingsManager = SettingsManager.getInstance();
                C2006907mq c2006907mq2 = FollowSkyLightDynCtrlSetting.LIZ;
                C2006907mq c2006907mq3 = (C2006907mq) settingsManager.getValueSafely("skylight_dynamic_control_config", C2006907mq.class, c2006907mq2);
                if (c2006907mq3 != null) {
                    return c2006907mq3;
                }
                return c2006907mq2;
            }
        });
        LIZIZ = lazy;
        lazy.getValue().getClass();
        lazy.getValue().getClass();
        lazy.getValue().getClass();
    }
}
