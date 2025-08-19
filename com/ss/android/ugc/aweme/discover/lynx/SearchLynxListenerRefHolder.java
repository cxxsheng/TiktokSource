package com.ss.android.ugc.aweme.discover.lynx;

import X.InterfaceC1220510hl0;
import X.InterfaceC892860Ytd;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchLynxListenerRefHolder implements InterfaceC1220510hl0 {
    public static final SearchLynxListenerRefHolder LIZ = new SearchLynxListenerRefHolder();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(219));

    public static void LIZIZ(InterfaceC892860Ytd listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) LIZIZ.getValue()).add(listener);
    }

    public static void LIZJ(InterfaceC892860Ytd listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) LIZIZ.getValue()).remove(listener);
    }

    @Override // X.InterfaceC1220510hl0
    public final void LIZ(Aweme aweme, String enterFrom, String reactId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(reactId, "reactId");
        if (aweme == null) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC892860Ytd) it.next()).LJIIL(aweme, enterFrom, reactId);
        }
    }
}
