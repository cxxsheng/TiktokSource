package com.ss.android.ugc.aweme.account.business.qrcode.submit;

import X.C19906612nt;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("submit_login_qr_code_settings")
/* loaded from: classes36.dex */
public final class LoginQrCodeSubmitSettings {

    @Group(isDefault = true, value = "默认值")
    public static final C19906612nt LIZ = new C19906612nt(2048, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/passport/mobile/scan_qrcode/", "/passport/web/scan_qrcode/", "/passport/sso/scan_qrcode/"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(110));
}
