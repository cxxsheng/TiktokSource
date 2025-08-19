package com.ss.android.ugc.aweme.im.abtest;

import X.C575240MaV;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_bubble_decorate_btn_config")
/* loaded from: classes6.dex */
public final class IMMsgBubbleDressUpSetting {

    @Group(isDefault = true, value = "开启")
    public static final C575240MaV LIZ = new C575240MaV(3, 86400, null, 86400, 3);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(161));

    public static C575240MaV LIZ() {
        return (C575240MaV) LIZIZ.getValue();
    }
}
