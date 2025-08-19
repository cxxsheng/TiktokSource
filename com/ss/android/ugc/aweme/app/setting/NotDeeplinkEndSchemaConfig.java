package com.ss.android.ugc.aweme.app.setting;

import X.C1249730iW8;
import X.C1249750iWA;
import X.C1249760iWB;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@SettingsKey("not_deeplink_end_schema_config")
/* loaded from: classes21.dex */
public final class NotDeeplinkEndSchemaConfig {

    @Group(isDefault = true)
    public static final C1249730iW8[] LIZ = {new C1249730iW8(null, new C1249750iWA("polaris", "equals", true), new C1249750iWA("/proxy", "equals", true), CollectionsKt__CollectionsJVMKt.listOf(new C1249760iWB("scene_key", "resource_jblh", "not_equals", true))), new C1249730iW8(null, new C1249750iWA("router", "equals", true), new C1249750iWA("/proxy", "equals", true), null)};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(428));
}
