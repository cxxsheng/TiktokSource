package com.ss.android.ugc.aweme.im.share.api.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_share_panel_component_refactor_v2")
/* loaded from: classes31.dex */
public final class IMSharePanelComponentRefactorV2Exp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(770));

    public static boolean LIZ(int i) {
        if (((1 << i) & ((Number) LIZ.getValue()).intValue()) != 0) {
            return true;
        }
        return false;
    }
}
