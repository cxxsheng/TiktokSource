package com.ss.android.ugc.aweme.contact.experiment;

import X.C781170Uds;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("contact_authorization_config")
/* loaded from: classes13.dex */
public final class ContactAuthorizationConfigSetting {

    @Group(isDefault = true, value = "通讯录冷启静默上传相关配置")
    public static final C781170Uds LIZ = new C781170Uds("授权通讯录后，将为你推荐通讯录中的朋友，或向他们推荐你。你可以在隐私设置中更改授权。", "授权通讯录后，将为你推荐通讯录中的朋友，或向他们推荐你。你可以在隐私设置中更改授权。", "仅展示已授权用户，你可以在隐私设置中更改授权。", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 6}), false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(434));
}
