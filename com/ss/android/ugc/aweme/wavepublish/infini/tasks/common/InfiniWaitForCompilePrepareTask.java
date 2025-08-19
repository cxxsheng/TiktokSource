package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T40;
import X.C0T42;
import X.C679860Qer;
import X.C744950T3y;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS53S0500000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniWaitForCompilePrepareTask extends AbstractC753930Tb2 {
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
            if (next instanceof C744950T3y) {
                if (next != null) {
                    CreationData creationData = ((C744950T3y) next).LIZ;
                    InfiniPackData infiniPackData = creationData.getEditorData().getPackData().get(0);
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C0T40) {
                            if (next2 != null) {
                                C0T40 c0t40 = (C0T40) next2;
                                Iterator<T> it3 = args.LIZ.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    if (next3 instanceof C679860Qer) {
                                        if (next3 != null) {
                                            C679860Qer c679860Qer = (C679860Qer) next3;
                                            final ALambdaS53S0500000_18 aLambdaS53S0500000_18 = new ALambdaS53S0500000_18(c0t40, creationData, infiniPackData, args, nodeCallback, 4);
                                            if (c679860Qer.LIZ) {
                                                aLambdaS53S0500000_18.invoke();
                                                return;
                                            }
                                            ((ArrayList) c679860Qer.LIZIZ).add(new Runnable() { // from class: X.0Jbe
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    aLambdaS53S0500000_18.invoke();
                                                }
                                            });
                                            return;
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CompilePrepareWaiter");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.infini.strategy.InfiniSingleVideoPublishNetInfo");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
    }
}
