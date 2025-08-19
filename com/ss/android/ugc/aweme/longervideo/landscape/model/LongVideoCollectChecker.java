package com.ss.android.ugc.aweme.longervideo.landscape.model;

import X.C1695730u7U;
import X.C414090G5k;
import X.InterfaceC1340110kru;
import X.InterfaceC1340670kso;
import android.content.Context;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS36S0500000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LongVideoCollectChecker implements InterfaceC1340670kso<C414090G5k> {
    @Override // X.InterfaceC1340670kso
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final void LIZ(InterfaceC1340110kru client, C414090G5k collectData, Function0<Unit> allow, Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit> notAllow) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(allow, "allow");
        Intrinsics.checkNotNullParameter(notAllow, "notAllow");
        if (!AccountProxyService.userService().isLogin()) {
            notAllow.invoke(-1, new ALambdaS36S0500000_28(client, (InterfaceC1340110kru) this, (LongVideoCollectChecker) collectData, (C414090G5k) allow, (Function0<Unit>) notAllow, (Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit>) 2));
        } else if (!C1695730u7U.LIZIZ(collectData.LIZ)) {
            notAllow.invoke(-2, AFLambdaS386S0000000_28.get$arr$(76));
        } else {
            allow.invoke();
        }
    }
}
