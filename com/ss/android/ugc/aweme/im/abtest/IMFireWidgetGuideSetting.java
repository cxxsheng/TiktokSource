package com.ss.android.ugc.aweme.im.abtest;

import X.C555340LjV;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_fire_widget_settings")
/* loaded from: classes6.dex */
public final class IMFireWidgetGuideSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C555340LjV LIZ = new C555340LjV(2, 3, 30, 2, 3, 30, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(157));

    public static C555340LjV LIZ() {
        return (C555340LjV) LIZIZ.getValue();
    }
}
