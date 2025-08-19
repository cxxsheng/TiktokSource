package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C0FEA;
import X.C567040M5r;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_video_size_limit")
/* loaded from: classes6.dex */
public final class ImVideoLimitSettings {

    @Group(isDefault = true)
    public static final C567040M5r LIZ = new C567040M5r(C0FEA.LIZ(R.string.__res_0x7f11428a), Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, 314572800, 1000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS310S0000000_13.get$arr$(309));

    public static C567040M5r LIZ() {
        return (C567040M5r) LIZIZ.getValue();
    }
}
