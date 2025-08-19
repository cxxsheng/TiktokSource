package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C562990Lvq;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_ai_config")
/* loaded from: classes6.dex */
public final class ImAiConfigSetting {

    @Group(isDefault = true)
    public static final C562990Lvq LIZ = new C562990Lvq(null, null, null, 5, 25, 30, 25, 25);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(297));

    public static C562990Lvq LIZ() {
        C562990Lvq c562990Lvq = (C562990Lvq) LIZIZ.getValue();
        if (c562990Lvq == null) {
            return LIZ;
        }
        return c562990Lvq;
    }
}
