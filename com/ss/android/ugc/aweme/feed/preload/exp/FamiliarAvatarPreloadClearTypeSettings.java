package com.ss.android.ugc.aweme.feed.preload.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("familiar_avatar_preload_clear_type_settings")
/* loaded from: classes40.dex */
public final class FamiliarAvatarPreloadClearTypeSettings {

    @Group(isDefault = true, value = "默认值")
    public static final String[] LIZ = {"dedup", "relation_change", "account_switch"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(542));
}
