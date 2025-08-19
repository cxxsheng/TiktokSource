package com.ss.android.ugc.aweme.im.abtest;

import X.C552690LfE;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("im_widget_continues_chat_config")
/* loaded from: classes6.dex */
public final class ABIMWidgetContinuesChat {

    @Group(isDefault = true, value = "线上样式")
    public static final C552690LfE LIZ = new C552690LfE(0, 0);
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    static {
        boolean z;
        boolean z2 = false;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(144));
        LIZIZ = lazy;
        if (((C552690LfE) lazy.getValue()).LIZIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZJ = z;
        if (((C552690LfE) lazy.getValue()).LIZ() == 1) {
            z2 = true;
        }
        LIZLLL = z2;
        lazy.getValue().getClass();
    }
}
