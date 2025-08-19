package com.ss.android.ugc.aweme.im.abtest;

import X.C1705690uNY;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("share_merge_msg_part_3")
/* loaded from: classes29.dex */
public final class ShareMergeMsgPart3 {

    @Group(isDefault = true, value = "线上配置")
    public static final C1705690uNY LIZ = new C1705690uNY(false, false, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(283));

    public static int LIZ() {
        if (LIZIZ()) {
            return R.layout.__res_0x7f0d1abc;
        }
        return R.layout.__res_0x7f0d1abb;
    }

    public static boolean LIZIZ() {
        return ((C1705690uNY) LIZIZ.getValue()).LIZJ();
    }
}
