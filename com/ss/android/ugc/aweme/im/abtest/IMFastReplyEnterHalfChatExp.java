package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomExternalServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_fastreply_enter_halfchat")
/* loaded from: classes29.dex */
public final class IMFastReplyEnterHalfChatExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(187));

    public static boolean LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return false;
                }
            } else if (((Number) LIZ.getValue()).intValue() != 1) {
                return false;
            }
            if (!ChatRoomExternalServiceImpl.LIZIZ().LJIILLIIL()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
