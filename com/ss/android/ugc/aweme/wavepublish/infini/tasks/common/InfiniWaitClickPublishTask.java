package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C0T5N;
import X.C751810TUi;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniWaitClickPublishTask extends AbstractC753930Tb2 {
    public final C751810TUi a = new C751810TUi("InfiniWaitClickPublishTask");

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        this.a.LIZIZ("run");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0T5N) {
                if (next != null) {
                    ((C0T5N) next).LIZIZ(new ALambdaS292S0300000_18(this, args, nodeCallback, 77));
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
    }
}
