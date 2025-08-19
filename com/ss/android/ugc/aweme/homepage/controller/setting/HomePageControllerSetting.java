package com.ss.android.ugc.aweme.homepage.controller.setting;

import X.C0XX1;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@SettingsKey("homepage_remote_config")
/* loaded from: classes14.dex */
public final class HomePageControllerSetting {
    public static final HomePageControllerSetting LIZ = new HomePageControllerSetting();

    @Group(isDefault = true, value = "默认数据")
    public static final C0XX1 LIZIZ = new C0XX1(0, "模式选择", null, null, null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(415));

    public static C0XX1 LIZ() {
        return (C0XX1) LIZJ.getValue();
    }
}
