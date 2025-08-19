package com.ss.android.ugc.aweme.innerpush.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("inner_push_qr_code_click_switch")
/* loaded from: classes33.dex */
public final class InnerPushFixQrCodeSetting {
    public static final InnerPushFixQrCodeSetting INSTANCE = new InnerPushFixQrCodeSetting();

    @Group(isDefault = true, value = "默认打开")
    public static final boolean DEFAULT = true;
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(400));

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
