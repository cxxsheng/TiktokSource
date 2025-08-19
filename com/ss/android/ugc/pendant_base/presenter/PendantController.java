package com.ss.android.ugc.pendant_base.presenter;

import X.InterfaceC1132070fSM;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantController implements InterfaceC1132070fSM {
    public static final PendantController a = new PendantController();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(613));

    public final boolean LIZLLL() {
        Lazy lazy = b;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((IGoldBoosterService) value).widgetEnable()) {
            Object value2 = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            if (((IGoldBoosterService) value2).isLuckyCatEnable()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
