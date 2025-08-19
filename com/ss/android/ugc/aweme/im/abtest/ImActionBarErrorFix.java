package com.ss.android.ugc.aweme.im.abtest;

import X.C1718130uhc;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_action_bar_line_error_show_fix")
/* loaded from: classes29.dex */
public final class ImActionBarErrorFix {

    @Group(isDefault = true, value = "默认配置")
    public static final C1718130uhc LIZ = new C1718130uhc(false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(218));

    public static boolean LIZ() {
        return ((C1718130uhc) LIZIZ.getValue()).LIZ();
    }
}
