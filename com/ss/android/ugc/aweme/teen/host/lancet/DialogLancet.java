package com.ss.android.ugc.aweme.teen.host.lancet;

import X.C1495505mY;
import android.app.Dialog;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.service.eyeprotection.EyeProtectionManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class DialogLancet {
    public static void addEyeProtectionMaskView(Dialog dialog, DialogType dialogType) {
        Lazy<EyeProtectionManager> lazy = EyeProtectionManager.LIZLLL;
        if (C1495505mY.LIZ().LIZJ) {
            EyeProtectionManager eyeProtectionManagerLIZ = C1495505mY.LIZ();
            eyeProtectionManagerLIZ.getClass();
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            Window window = dialog.getWindow();
            if (window != null) {
                Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getTag();
                if (tag != null && tag.equals("ignore_eye_protection")) {
                    return;
                }
                EyeProtectionManager.LIZJ(eyeProtectionManagerLIZ, window, dialogType, false, 4);
            }
        }
    }
}
