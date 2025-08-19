package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@SettingsKey("beauty_model")
/* loaded from: classes9.dex */
public final class BeautyModel {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(277));

    @JvmStatic
    public static final int LIZ() {
        return SettingsManager.getInstance().getIntValue("beauty_model", 0);
    }
}
