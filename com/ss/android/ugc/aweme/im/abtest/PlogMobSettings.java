package com.ss.android.ugc.aweme.im.abtest;

import X.C403910Flq;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("im_plog_mob_rate_settings")
/* loaded from: classes2.dex */
public final class PlogMobSettings {

    @Group(isDefault = true, value = "默认采样率")
    public static final C403910Flq LIZ = new C403910Flq(0.01d, 0.01d);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(248));
}
