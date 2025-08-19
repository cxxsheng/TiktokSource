package com.ss.android.ugc.aweme.payment.experiment;

import X.C792102wO;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("feed_entertainment_btn_setting")
/* loaded from: classes12.dex */
public final class FeedEntertainmentBtnSetting {

    @Group(isDefault = true, value = "开关配置")
    public static final C792102wO LIZ = new C792102wO();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(748));

    public static C792102wO LIZ() {
        return (C792102wO) LIZIZ.getValue();
    }
}
