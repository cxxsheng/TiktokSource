package com.ss.android.ugc.aweme.handler;

import X.C1020330cY8;
import X.C558640Lop;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020320cY7;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class TetrisChain<PARAM, MODEL> implements InterfaceC1020340cY9<PARAM, MODEL> {
    public final List<InterfaceC1020310cY6<PARAM, MODEL>> LIZ;
    public final PARAM LIZIZ;
    public final MODEL LIZJ;
    public int LIZLLL;
    public final CoroutineDispatcher LJ;
    public final TetrisHandlerLogger LJFF;

    public TetrisChain() {
        throw null;
    }

    @Override // X.InterfaceC1020340cY9
    public final MODEL LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1020340cY9
    public final TetrisHandlerLogger logger() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1020340cY9
    public final PARAM request() {
        return this.LIZIZ;
    }

    public static void LIZJ(TetrisChain tetrisChain, String str) {
        InterfaceC1020320cY7 interfaceC1020320cY7;
        MODEL model = tetrisChain.LIZJ;
        if ((model instanceof InterfaceC1020320cY7) && (interfaceC1020320cY7 = (InterfaceC1020320cY7) model) != null && interfaceC1020320cY7.LJII()) {
            CrashlyticsWrapper.log(6, str, interfaceC1020320cY7.LIZJ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0103  */
    @Override // X.InterfaceC1020340cY9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(PARAM r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.handler.TetrisChain.LIZ(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TetrisChain(List handlers, Object obj, Object obj2, int i, TetrisHandlerLogger logger, int i2) {
        C558640Lop defaultDispatcher;
        i = (i2 & 8) != 0 ? 0 : i;
        if ((i2 & 16) != 0) {
            defaultDispatcher = C1020330cY8.LIZ.d;
        } else {
            defaultDispatcher = null;
        }
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.LIZ = handlers;
        this.LIZIZ = obj;
        this.LIZJ = obj2;
        this.LIZLLL = i;
        this.LJ = defaultDispatcher;
        this.LJFF = logger;
    }
}
