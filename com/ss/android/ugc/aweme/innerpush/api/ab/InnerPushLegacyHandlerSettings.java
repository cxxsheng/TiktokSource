package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("and_legal_inner_push")
/* loaded from: classes21.dex */
public final class InnerPushLegacyHandlerSettings {
    public static final InnerPushLegacyHandlerSettings INSTANCE = new InnerPushLegacyHandlerSettings();

    @Group(isDefault = true, value = "默认Handler")
    public static final String[] DEFAULT = new String[0];
    public static final Lazy handlers$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(958));

    public final String[] getDEFAULT() {
        return DEFAULT;
    }

    private final String[] getHandlers() {
        return (String[]) handlers$delegate.getValue();
    }

    @JvmStatic
    public static final boolean isValid(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InnerPushLegacyHandlerSettings innerPushLegacyHandlerSettings = INSTANCE;
        if (innerPushLegacyHandlerSettings.getHandlers().length == 0) {
            return true;
        }
        return ArraysKt___ArraysKt.contains(innerPushLegacyHandlerSettings.getHandlers(), key);
    }
}
