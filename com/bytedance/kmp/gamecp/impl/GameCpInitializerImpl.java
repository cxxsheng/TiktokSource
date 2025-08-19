package com.bytedance.kmp.gamecp.impl;

import X.C09RQ;
import X.C1759206nz;
import X.C21073817Sb;
import X.C21234017wV;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.kmp.gamecp.base.GameCpGlobalScope;

/* loaded from: classes39.dex */
public final class GameCpInitializerImpl {
    public static final GameCpInitializerImpl INSTANCE = new GameCpInitializerImpl();

    public final void ensureInitialized() {
    }

    static {
        C21073817Sb.LIZ("modelx");
        C09RQ.LJ.LIZIZ();
        C21073817Sb.LIZ("scope-modules");
        C1759206nz c1759206nz = C1759206nz.LIZIZ;
        c1759206nz.getClass();
        ScopeManager.LIZ.registerModule(c1759206nz);
        C21234017wV.LIZ(GameCpGlobalScope.Companion);
        C21073817Sb.LIZ("settings");
    }
}
