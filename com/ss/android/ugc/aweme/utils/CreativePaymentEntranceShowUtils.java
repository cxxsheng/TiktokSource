package com.ss.android.ugc.aweme.utils;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CreativePaymentEntranceShowUtils {
    public static final CreativePaymentEntranceShowUtils LIZ = new CreativePaymentEntranceShowUtils();
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("PAYMENT_SETTINGS_ENTRANCE", 1);

    public static void LIZ() {
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        Keva keva = LIZIZ;
        if (!Intrinsics.areEqual(curUserId, keva.getString("USER_ID", ""))) {
            Intrinsics.checkNotNull(curUserId);
            keva.storeBoolean("ENTRANCE_SHOW", false);
            keva.storeString("USER_ID", curUserId);
        }
    }

    @JvmStatic
    public static final Boolean getEntrance() {
        LIZ.getClass();
        if (!AccountProxyService.get().userService().isLogin()) {
            return Boolean.FALSE;
        }
        LIZ();
        return Boolean.valueOf(LIZIZ.getBoolean("ENTRANCE_SHOW", false));
    }

    @JvmStatic
    public static final void setEntrance(boolean z) {
        LIZ.getClass();
        if (!AccountProxyService.get().userService().isLogin()) {
            return;
        }
        LIZ();
        LIZIZ.storeBoolean("ENTRANCE_SHOW", z);
    }
}
