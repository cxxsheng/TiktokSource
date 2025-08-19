package com.ss.android.ugc.aweme.closefriends.notes;

import X.C8284035j;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("enable_unread_color_ring_show_remind_bubble")
/* loaded from: classes31.dex */
public final class EnableBubbleExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(248));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && C8284035j.LIZ()) {
            return true;
        }
        return false;
    }
}
