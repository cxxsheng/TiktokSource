package com.ss.android.ugc.aweme.commerce.sdk.mall.service;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.login.ILoginIntentHandleService;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class LoginIntentHandleService implements ILoginIntentHandleService {
    public static volatile LoginIntentHandleService LIZ;

    public static LoginIntentHandleService LIZIZ() {
        if (LIZ == null) {
            synchronized (LoginIntentHandleService.class) {
                if (LIZ == null) {
                    LIZ = new LoginIntentHandleService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.login.ILoginIntentHandleService
    public final void LIZ(Intent intent) {
        Bundle extras;
        String str;
        if (ABManager.getInstance().getIntValue(true, "homepage_mall_switch_account_listener_ab", 31744, 0) == 0 && (extras = intent.getExtras()) != null && extras.containsKey("schema")) {
            Object obj = extras.get("schema");
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "";
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "mall/xtab", false, 2, (Object) null)) {
                intent.removeExtra("enter_from");
                intent.removeExtra("schema");
                intent.removeExtra("routerParams");
                intent.removeExtra("key_enter_method");
                intent.removeExtra("recovery_target");
                intent.removeExtra("recovery_target_params");
                intent.removeExtra("small_window_room_path");
            }
        }
    }
}
