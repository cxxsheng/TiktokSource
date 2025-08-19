package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@SettingsKey("inner_push_anim_duration")
/* loaded from: classes35.dex */
public final class InnerPushAnimDurationSettings {

    @Group(isDefault = true, value = "默认300ms")
    public static final long DEFAULT = 300;
    public static final InnerPushAnimDurationSettings INSTANCE = new InnerPushAnimDurationSettings();
    public static final Lazy duration$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(635));

    public final long getDuration() {
        return ((Number) duration$delegate.getValue()).longValue();
    }
}
