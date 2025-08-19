package com.ss.android.ugc.aweme.property;

import X.C1396470mKo;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@SettingsKey("moment_mini_bottom_button_color")
/* loaded from: classes24.dex */
public final class MomentStylePublisherBottomButtonColor {

    @Group(isDefault = true, value = "默认值")
    public static final C1396470mKo LIZ = new C1396470mKo("#B2444444", "#FFFFFF", "#B2444444", "#FFFFFF");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(472));

    public static C1396470mKo LIZ() {
        return (C1396470mKo) LIZIZ.getValue();
    }
}
