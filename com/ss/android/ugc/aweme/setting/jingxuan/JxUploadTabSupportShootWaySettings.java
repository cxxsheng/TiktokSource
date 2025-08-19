package com.ss.android.ugc.aweme.setting.jingxuan;

import X.C0B9D;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@SettingsKey("jx_publish_support_shoot_way")
/* loaded from: classes9.dex */
public final class JxUploadTabSupportShootWaySettings {

    @Group(isDefault = true, value = "默认支持 direct_shoot , co_publish ")
    public static final C0B9D LIZ = new C0B9D(CollectionsKt__CollectionsKt.mutableListOf("direct_shoot", "co_publish"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(455));
}
