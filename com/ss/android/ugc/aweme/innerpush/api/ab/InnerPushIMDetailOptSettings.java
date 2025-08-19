package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_inner_push_show_detail_opt")
/* loaded from: classes37.dex */
public final class InnerPushIMDetailOptSettings {

    @Group(isDefault = true, value = "优化隐私问题")
    public static final int DEFAULT = 1;
    public static final InnerPushIMDetailOptSettings INSTANCE = new InnerPushIMDetailOptSettings();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(443));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
