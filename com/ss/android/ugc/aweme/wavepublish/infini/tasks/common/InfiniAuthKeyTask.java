package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C1382910lyw;
import X.C753070TZe;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniAuthKeyTask extends AbstractC753930Tb2 {
    public static final /* synthetic */ int a = 0;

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
            if (next instanceof C753070TZe) {
                if (next != null) {
                    C1382910lyw.LJI(new ALambdaS491S0200000_18((C753070TZe) next, nodeCallback, 273), new ALambdaS902S0100000_18(nodeCallback, 937), false);
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.UploadAuthKeyConfigContainer");
    }
}
