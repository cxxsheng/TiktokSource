package com.ss.android.ugc.aweme.im.abtest;

import X.C425601eN;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_bubble_resource_manager_config")
/* loaded from: classes.dex */
public final class IMBubbleResourceManagerConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final C425601eN LIZ = new C425601eN(null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IMBubbleResourceManagerConfig$value$2) new Function0<C425601eN>() { // from class: com.ss.android.ugc.aweme.im.abtest.IMBubbleResourceManagerConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C425601eN invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C425601eN c425601eN = IMBubbleResourceManagerConfig.LIZ;
            C425601eN c425601eN2 = (C425601eN) settingsManager.getValueSafely("im_bubble_resource_manager_config", C425601eN.class, c425601eN);
            if (c425601eN2 != null) {
                return c425601eN2;
            }
            return c425601eN;
        }
    });
}
