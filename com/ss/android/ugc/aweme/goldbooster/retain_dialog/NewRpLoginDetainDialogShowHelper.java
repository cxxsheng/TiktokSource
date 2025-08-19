package com.ss.android.ugc.aweme.goldbooster.retain_dialog;

import X.C296760BdP;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NewRpLoginDetainDialogShowHelper {
    public static final NewRpLoginDetainDialogShowHelper LIZ = new NewRpLoginDetainDialogShowHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(129));

    public static void LIZ(boolean z) {
        C296760BdP c296760BdP = new C296760BdP(new Pair("login_page", Boolean.TRUE), new Pair("login_tostay_big_redpacket", Boolean.valueOf(z)));
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((IIncentiveCoreEventService) value).notifyEventChange(c296760BdP);
    }
}
