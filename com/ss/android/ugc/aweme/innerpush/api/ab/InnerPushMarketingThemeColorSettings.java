package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("marketing_inner_push_theme_color")
/* loaded from: classes44.dex */
public final class InnerPushMarketingThemeColorSettings {
    public static final InnerPushMarketingThemeColorSettings INSTANCE = new InnerPushMarketingThemeColorSettings();

    @Group(isDefault = true, value = "默认主题色")
    public static final String[] DEFAULT = {"#FF3344"};
    public static final Lazy colors$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(356));

    public final String[] getDEFAULT() {
        return DEFAULT;
    }

    public final String[] getColors() {
        return (String[]) colors$delegate.getValue();
    }
}
