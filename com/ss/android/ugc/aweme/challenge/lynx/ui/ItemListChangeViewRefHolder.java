package com.ss.android.ugc.aweme.challenge.lynx.ui;

import X.InterfaceC1333340kgz;
import X.InterfaceC1351310l9y;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ItemListChangeViewRefHolder implements InterfaceC1351310l9y {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(73));

    @Override // X.InterfaceC1351310l9y
    public final boolean LIZ() {
        return !((CopyOnWriteArrayList) LIZ.getValue()).isEmpty();
    }

    @Override // X.InterfaceC1351310l9y
    public final void LIZIZ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Iterator it = ((CopyOnWriteArrayList) LIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC1333340kgz) it.next()).LIZIZ(aweme, enterFrom);
        }
    }
}
