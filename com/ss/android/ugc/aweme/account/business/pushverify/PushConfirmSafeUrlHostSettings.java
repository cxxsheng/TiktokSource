package com.ss.android.ugc.aweme.account.business.pushverify;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("account_push_confirm_safe_url_host")
/* loaded from: classes40.dex */
public final class PushConfirmSafeUrlHostSettings {

    @Group(isDefault = true, value = "默认列表")
    public static final String[] LIZ = {".snssdk.com", ".amemv.com"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(139));
}
