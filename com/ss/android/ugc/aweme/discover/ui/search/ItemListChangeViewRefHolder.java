package com.ss.android.ugc.aweme.discover.ui.search;

import X.InterfaceC1351310l9y;
import X.InterfaceC892990Ytq;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ItemListChangeViewRefHolder implements InterfaceC1351310l9y {
    public static final ItemListChangeViewRefHolder LIZ = new ItemListChangeViewRefHolder();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(346));

    @Override // X.InterfaceC1351310l9y
    public final boolean LIZ() {
        return !((CopyOnWriteArrayList) LIZIZ.getValue()).isEmpty();
    }

    public final void LIZJ(InterfaceC892990Ytq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) LIZIZ.getValue()).add(listener);
    }

    public final void LIZLLL(InterfaceC892990Ytq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) LIZIZ.getValue()).remove(listener);
    }

    @Override // X.InterfaceC1351310l9y
    public final void LIZIZ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Iterator it = ((CopyOnWriteArrayList) LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC892990Ytq) it.next()).LIZIZ(aweme, enterFrom);
        }
    }
}
