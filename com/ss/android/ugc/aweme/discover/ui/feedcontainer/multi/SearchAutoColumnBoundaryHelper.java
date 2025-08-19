package com.ss.android.ugc.aweme.discover.ui.feedcontainer.multi;

import X.C8360038h;
import X.C896400YzL;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes12.dex */
public final class SearchAutoColumnBoundaryHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(175));

    public static C896400YzL LIZ(int i) {
        Iterator it = ((ArrayList) LIZ.getValue()).iterator();
        C896400YzL c896400YzL = null;
        while (it.hasNext()) {
            C8360038h c8360038h = (C8360038h) it.next();
            if (i >= c8360038h.LIZ) {
                c896400YzL = c8360038h.LIZIZ;
            }
        }
        return c896400YzL;
    }
}
