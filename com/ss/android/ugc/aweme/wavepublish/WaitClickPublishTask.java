package com.ss.android.ugc.aweme.wavepublish;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C0T5N;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class WaitClickPublishTask extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0T5N) {
                if (next != null) {
                    ((C0T5N) next).LIZIZ(new ALambdaS543S0200000_18(nodeCallback, args, 100));
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
    }
}
