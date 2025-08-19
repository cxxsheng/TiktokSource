package com.ss.ugc.aweme.large_font_mode_impl.xbridge;

import X.InterfaceC20350714dK;
import android.app.Activity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService;
import com.ss.ugc.aweme.large_font_mode_impl.cache.FontUserSetting;
import com.ss.ugc.aweme.large_font_mode_impl.service.ElderModeServiceImpl;
import kotlin.jvm.internal.ALambdaS107S0110000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SetElderModeStateJsb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, boolean z2, String enterFrom, Activity activity, InterfaceC20350714dK callback) {
        int i;
        String str;
        int i2;
        String str2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!AccountProxyService.userService().isLogin()) {
            callback.LIZ(-1, 50, "user not logged in");
            return;
        }
        IElderModeService iElderModeServiceLJFF = ElderModeServiceImpl.LJFF();
        if (iElderModeServiceLJFF == null) {
            callback.LIZ(0, 0, "no valid ElderModeService");
            return;
        }
        if (FontUserSetting.LJFF == z) {
            if (z) {
                if (!z2) {
                    i2 = 10;
                } else {
                    i2 = 30;
                }
            } else {
                if (!z2) {
                    i2 = 20;
                } else {
                    i2 = 40;
                    if (z) {
                    }
                    callback.LIZ(-7, i2, str2);
                    return;
                }
                str2 = "elder mode already close";
                callback.LIZ(-7, i2, str2);
                return;
            }
            str2 = "elder mode already open";
            callback.LIZ(-7, i2, str2);
            return;
        }
        if (z2) {
            if (z) {
                if (FontUserSetting.LJ == 2) {
                    callback.LIZ(-7, 31, "elder mode already set delay open");
                    return;
                }
            } else if (FontUserSetting.LJ == 1) {
                callback.LIZ(-7, 41, "elder mode already set delay close");
                return;
            }
            if (iElderModeServiceLJFF.LIZIZ(z)) {
                if (z) {
                    i = 32;
                    str = "elder mode will delay open";
                } else {
                    i = 42;
                    str = "elder mode will delay close";
                }
                callback.LIZIZ(i, str);
                return;
            }
            callback.LIZ(0, 0, "fail to set elder mode delay");
            return;
        }
        if (activity == null && (activity = ActivityStack.getTopActivity()) == null) {
            callback.LIZ(0, 0, "no valid Activity for dialog");
        } else {
            iElderModeServiceLJFF.LIZJ(z, enterFrom, activity, new ALambdaS107S0110000_41(z, callback, 3));
        }
    }
}
