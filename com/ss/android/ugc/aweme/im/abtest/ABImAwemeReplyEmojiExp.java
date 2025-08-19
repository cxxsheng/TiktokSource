package com.ss.android.ugc.aweme.im.abtest;

import X.C1708770uSW;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_card_below_quick_emoticon_reply")
/* loaded from: classes29.dex */
public final class ABImAwemeReplyEmojiExp {

    @Group(isDefault = true, value = "线上逻辑")
    public static final C1708770uSW LIZ = new C1708770uSW(0, 0, 0, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(131));

    public static C1708770uSW LIZ() {
        return (C1708770uSW) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        if (LIZ().LIZ() == 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LIZ().LIZLLL() != 0) {
            return true;
        }
        return false;
    }
}
