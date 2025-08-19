package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C2070507x6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.utils.CloseFriendRelationUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_enable_skii_msg_card")
/* loaded from: classes6.dex */
public final class IMEnableCFMsgCardExp {

    @Group(isDefault = true, value = "线上")
    public static final C2070507x6 LIZ = new C2070507x6(Boolean.FALSE, "该消息类型暂无法展示");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(291));

    public static boolean LIZIZ() {
        Boolean boolLIZIZ = ((C2070507x6) LIZIZ.getValue()).LIZIZ();
        if (boolLIZIZ == null || !boolLIZIZ.booleanValue() || !CloseFriendRelationUtils.LIZIZ()) {
            return false;
        }
        return true;
    }

    public static String LIZ() {
        String strLIZ = ((C2070507x6) LIZIZ.getValue()).LIZ();
        if (strLIZ == null) {
            String string = PlatformAbility.LIZIZ.getApplication().getApplicationContext().getString(R.string.__res_0x7f113d19);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return strLIZ;
    }
}
