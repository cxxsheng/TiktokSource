package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_greeting_text_change_punctuation_enable")
/* loaded from: classes29.dex */
public final class IMGreetIngTextChangeSetting {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(529));
        LIZ = lazy;
        boolean zBooleanValue = ((Boolean) lazy.getValue()).booleanValue();
        boolean z = true;
        if (!zBooleanValue) {
            z = false;
        }
        LIZIZ = z;
    }
}
