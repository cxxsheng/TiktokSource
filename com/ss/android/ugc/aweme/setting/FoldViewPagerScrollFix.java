package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("fold_viewpager_scroll_fix")
/* loaded from: classes33.dex */
public final class FoldViewPagerScrollFix {

    @Group(isDefault = true, value = "默认值")
    public static final int DEFAULT = 0;
    public static final FoldViewPagerScrollFix INSTANCE = new FoldViewPagerScrollFix();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(662));

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
