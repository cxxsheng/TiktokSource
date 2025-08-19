package com.ss.android.ugc.aweme.im.abtest;

import X.C1CYA;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("im_friend_widget_settings")
/* loaded from: classes44.dex */
public final class IMWidgetGuideSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C1CYA LIZ = new C1CYA();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(217));

    public static int LIZ() {
        Integer numLIZ = ((C1CYA) LIZIZ.getValue()).LIZ();
        if (numLIZ != null) {
            return numLIZ.intValue();
        }
        return 1;
    }
}
