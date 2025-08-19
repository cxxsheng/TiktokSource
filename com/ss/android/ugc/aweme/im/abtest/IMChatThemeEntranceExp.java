package com.ss.android.ugc.aweme.im.abtest;

import X.C552920Lfb;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("im_chat_theme_entrance_exp")
/* loaded from: classes6.dex */
public final class IMChatThemeEntranceExp {

    @Group(isDefault = true, value = "线上")
    public static final C552920Lfb LIZ = new C552920Lfb(false, false, 1);
    public static final Lazy LIZIZ;

    public static boolean LIZ() {
        if (((C552920Lfb) LIZIZ.getValue()).LIZ() && IMChatThemeEntranceSettings.LIZ()) {
            return true;
        }
        return false;
    }

    static {
        new C552920Lfb(true, false, 1);
        new C552920Lfb(true, true, 1);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(150));
    }
}
