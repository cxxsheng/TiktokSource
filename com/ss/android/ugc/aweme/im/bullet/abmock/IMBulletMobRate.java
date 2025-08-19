package com.ss.android.ugc.aweme.im.bullet.abmock;

import X.C1990807kF;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_msg_bind_track_sample_rate")
/* loaded from: classes29.dex */
public final class IMBulletMobRate {

    @Group(isDefault = true, value = "默认")
    public static final C1990807kF LIZ = new C1990807kF(0.01d, 0.001d, 0.01d);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(289));
}
