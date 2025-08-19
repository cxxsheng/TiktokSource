package com.ss.android.ugc.aweme.payment.adcharge.bottomaction;

import X.C18R4;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("series_feed_ads_2btn_disable_interval")
/* loaded from: classes40.dex */
public final class SeriesFeedAds2BtnDisableIntervalSetting {

    @Group(isDefault = true, value = "配置")
    public static final C18R4 LIZ = new C18R4();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(780));

    public static C18R4 LIZ() {
        return (C18R4) LIZIZ.getValue();
    }
}
