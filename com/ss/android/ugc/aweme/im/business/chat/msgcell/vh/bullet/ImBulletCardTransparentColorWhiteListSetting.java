package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet;

import X.C967800bBP;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_bullet_card_transparent_color_white_list")
/* loaded from: classes17.dex */
public final class ImBulletCardTransparentColorWhiteListSetting {
    public static final ImBulletCardTransparentColorWhiteListSetting LIZ = new ImBulletCardTransparentColorWhiteListSetting();

    @Group(isDefault = true, value = "开启")
    public static final C967800bBP[] LIZIZ = {new C967800bBP("msg_quick_reply/template.js", "im_commerce_card_normal_v2", null)};
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(672));

    public static boolean LIZ(String str, String str2, String str3, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        for (C967800bBP c967800bBP : (C967800bBP[]) LIZJ.getValue()) {
            if (Intrinsics.areEqual(c967800bBP.LIZ(), str) && Intrinsics.areEqual(c967800bBP.LIZJ(), str2)) {
                if (c967800bBP.LIZIZ() == null) {
                    return true;
                }
                return Intrinsics.areEqual(c967800bBP.LIZIZ(), str3);
            }
        }
        return false;
    }
}
