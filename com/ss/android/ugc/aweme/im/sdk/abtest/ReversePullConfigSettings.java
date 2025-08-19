package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1754170vdk;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_peer_exp_hit")
/* loaded from: classes29.dex */
public final class ReversePullConfigSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C1754170vdk LIZ = new C1754170vdk(1000, true, true, 86400);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(600));
}
