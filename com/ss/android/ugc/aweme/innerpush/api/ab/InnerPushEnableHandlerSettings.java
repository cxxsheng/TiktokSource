package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("inner_push_enable_handler_exempt")
/* loaded from: classes44.dex */
public final class InnerPushEnableHandlerSettings {

    @Group(isDefault = true, value = "默认不管控")
    public static final int DEFAULT = 0;
    public static final InnerPushEnableHandlerSettings INSTANCE = new InnerPushEnableHandlerSettings();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(352));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
