package com.ss.android.ugc.aweme.im.abtest;

import X.C1866220yYT;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_fully_relaese_left_side_bar_entrance")
/* loaded from: classes31.dex */
public final class IMFullyReleaseSlideBarEntranceSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C1866220yYT LIZ = new C1866220yYT(Boolean.TRUE, Boolean.FALSE, Boolean.FALSE);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(279));

    @JvmStatic
    public static final boolean LIZ() {
        return Intrinsics.areEqual(((C1866220yYT) LIZIZ.getValue()).LIZJ(), Boolean.TRUE);
    }
}
