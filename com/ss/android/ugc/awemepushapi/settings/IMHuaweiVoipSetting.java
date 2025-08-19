package com.ss.android.ugc.awemepushapi.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

@SettingsKey("im_enable_voip_setting")
/* loaded from: classes3.dex */
public final class IMHuaweiVoipSetting {
    public static final Lazy LIZ;

    public static final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    static {
        new IMHuaweiVoipSetting();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(280));
    }
}
