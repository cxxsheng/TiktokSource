package com.ss.android.ugc.aweme.im.abtest;

import X.C0ATE;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_commodity_share_url")
/* loaded from: classes29.dex */
public final class OpenCommodityShareUrlSettings {

    @Group(isDefault = true, value = "默认开启")
    public static final C0ATE LIZ = new C0ATE("https%3A%2F%2Falliance.jinritemai.com%2Fpages%2Ffan-group%3F", "&hide_nav_bar=1&should_full_screen=1&loading_bgcolor=161823&status_font_dark=0&status_bar_color=161823");

    public static C0ATE LIZ() {
        return (C0ATE) LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS332S0000000_34.get$arr$(271)).getValue();
    }
}
