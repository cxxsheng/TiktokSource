package com.ss.android.ugc.aweme.update.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

@ABKey("update_dialog_can_show_tab_list")
/* loaded from: classes35.dex */
public final class UpdateDialogCanShowTabListExp {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS337S0000000_39.get$arr$(779));
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS337S0000000_39.get$arr$(780));
    }

    public static boolean LIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        List list = (List) LIZ.getValue();
        if (list == null || list.isEmpty()) {
            return true;
        }
        return list.contains(tabId);
    }
}
