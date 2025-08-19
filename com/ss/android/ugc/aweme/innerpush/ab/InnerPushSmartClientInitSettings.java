package com.ss.android.ugc.aweme.innerpush.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("inner_push_smart_client_init_setting")
/* loaded from: classes17.dex */
public final class InnerPushSmartClientInitSettings {

    @Group(isDefault = true, value = "开启")
    public static final boolean ENABLE = true;
    public static final InnerPushSmartClientInitSettings INSTANCE = new InnerPushSmartClientInitSettings();
    public static final Lazy isEnabled$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(729));

    @JvmStatic
    public static /* synthetic */ void isEnabled$annotations() {
    }

    public static final boolean isEnabled() {
        return ((Boolean) isEnabled$delegate.getValue()).booleanValue();
    }
}
