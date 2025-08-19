package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C0FEA;
import X.C566890M5c;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_image_size_limit")
/* loaded from: classes6.dex */
public final class ImGifLimitSetting {

    @Group(isDefault = true)
    public static final C566890M5c LIZ = new C566890M5c(C0FEA.LIZ(R.string.__res_0x7f114289), true, 3145728, 15728640);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS310S0000000_13.get$arr$(300));

    public static C566890M5c LIZ() {
        return (C566890M5c) LIZIZ.getValue();
    }
}
