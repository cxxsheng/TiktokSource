package com.ss.android.ugc.aweme.miniluna.vip;

import X.C2193791Amk;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@SettingsKey("mini_luna_commerce_config")
/* loaded from: classes42.dex */
public final class MiniLunaCommerceConfig {

    @Group(isDefault = true, value = "默认值")
    public static final C2193791Amk LIZ = new C2193791Amk();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(392));

    @JvmStatic
    public static final C2193791Amk LIZ() {
        return (C2193791Amk) LIZIZ.getValue();
    }
}
