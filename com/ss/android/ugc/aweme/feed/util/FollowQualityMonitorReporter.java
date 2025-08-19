package com.ss.android.ugc.aweme.feed.util;

import X.C20220613xR;
import X.C20223313xs;
import X.C2178201A6l;
import X.C440190H7u;
import X.InterfaceC20219813xJ;
import Y.ACallableS427S0100000_40;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.util.ErrorType;
import com.ss.android.ugc.aweme.follow.monitor.FollowMonitorException;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowQualityMonitorReporter implements InterfaceC20219813xJ {
    public static final C20220613xR LIZJ = new InterfaceC20219813xJ() { // from class: X.13xR
        @Override // X.InterfaceC20219813xJ
        public final void LIZ(int i) {
        }

        @Override // X.InterfaceC20219813xJ
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC20219813xJ
        public final void LIZJ() {
        }

        @Override // X.InterfaceC20219813xJ
        public final void LIZLLL(FollowMonitorException followMonitorException) {
        }

        @Override // X.InterfaceC20219813xJ
        public final void LJ() {
        }

        @Override // X.InterfaceC20219813xJ
        public final void LJFF(ErrorType errorType) {
            Intrinsics.checkNotNullParameter(errorType, "errorType");
        }

        @Override // X.InterfaceC20219813xJ
        public final void LJI(String str, boolean z) {
        }

        @Override // X.InterfaceC20219813xJ
        public final void LJII() {
        }

        @Override // X.InterfaceC20219813xJ
        public final void setRequestId(String requestId) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
        }
    };
    public static final Map<Integer, InterfaceC20219813xJ> LIZLLL = new HashMap();
    public final int LIZ;
    public final C20223313xs LIZIZ;

    @Override // X.InterfaceC20219813xJ
    public final void LJ() {
        C20223313xs c20223313xs = this.LIZIZ;
        c20223313xs.LIZIZ = 1;
        c20223313xs.LIZIZ(ErrorType.SUCCESS);
        LJIIIZ();
    }

    public final void LJIIIIZZ() {
        ((HashMap) LIZLLL).remove(Integer.valueOf(this.LIZ));
    }

    @Override // X.InterfaceC20219813xJ
    public final void LIZIZ() {
        C20223313xs c20223313xs = this.LIZIZ;
        c20223313xs.LIZIZ = 1;
        c20223313xs.LIZIZ(ErrorType.SUCCESS);
        C20223313xs c20223313xs2 = this.LIZIZ;
        c20223313xs2.getClass();
        c20223313xs2.LJI = "recUserCard";
        LJIIIZ();
    }

    @Override // X.InterfaceC20219813xJ
    public final void LIZJ() {
        C20223313xs c20223313xs = this.LIZIZ;
        c20223313xs.LIZIZ = 1;
        c20223313xs.LIZIZ(ErrorType.SUCCESS);
        C20223313xs c20223313xs2 = this.LIZIZ;
        c20223313xs2.getClass();
        c20223313xs2.LJI = "emptyUI";
        LJIIIZ();
    }

    @Override // X.InterfaceC20219813xJ
    public final void LJII() {
        C20223313xs c20223313xs = this.LIZIZ;
        c20223313xs.LIZIZ = 0;
        c20223313xs.LIZIZ(ErrorType.SHOW_FAILED_UI);
        this.LIZIZ.LIZLLL = -1;
        LJIIIZ();
    }

    public final void LJIIIZ() {
        this.LIZIZ.LJ = NetworkUtils.isNetworkAvailable(C440190H7u.LIZ) ? 1 : 0;
        try {
            try {
                Task.call(new ACallableS427S0100000_40(this, 9), MobClickHelper.getExecutorService());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.uti.fol32", "r", "java/lang/Exception", ProfileManager.VERSION);
            }
        } finally {
            LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC20219813xJ
    public final void LIZ(int i) {
        this.LIZIZ.LIZLLL = i;
    }

    public FollowQualityMonitorReporter(int i) {
        this.LIZ = i;
        C20223313xs c20223313xs = new C20223313xs(0);
        this.LIZIZ = c20223313xs;
        c20223313xs.LIZ = i;
    }

    @Override // X.InterfaceC20219813xJ
    public final void setRequestId(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        C20223313xs c20223313xs = this.LIZIZ;
        c20223313xs.getClass();
        c20223313xs.LJII = requestId;
    }

    @Override // X.InterfaceC20219813xJ
    public final void LJFF(ErrorType errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        C20223313xs c20223313xs = this.LIZIZ;
        c20223313xs.LIZIZ = 0;
        c20223313xs.getClass();
        c20223313xs.LIZJ = errorType;
        LJIIIZ();
    }

    @Override // X.InterfaceC20219813xJ
    public final void LIZLLL(FollowMonitorException followMonitorException) {
        Exception origin;
        ErrorType errorType;
        if (followMonitorException != null) {
            origin = followMonitorException.getOrigin();
        } else {
            origin = null;
        }
        int iLIZ = C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), origin);
        int i = this.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    errorType = ErrorType.SHOW_FAILED_UI;
                } else {
                    errorType = ErrorType.LOAD_MORE_FAILED;
                }
            } else {
                errorType = ErrorType.REFRESH_FAILED;
            }
        } else {
            errorType = ErrorType.SHOW_FAILED_UI;
        }
        C20223313xs c20223313xs = this.LIZIZ;
        c20223313xs.LIZIZ = 0;
        c20223313xs.LIZIZ(errorType);
        this.LIZIZ.LIZLLL = iLIZ;
        LJIIIZ();
    }

    @Override // X.InterfaceC20219813xJ
    public final void LJI(String str, boolean z) {
        int i;
        ErrorType errorType;
        C20223313xs c20223313xs = this.LIZIZ;
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        c20223313xs.LIZIZ = i;
        if (z) {
            errorType = ErrorType.SUCCESS;
        } else {
            errorType = ErrorType.PLAY_FAILED;
        }
        c20223313xs.LIZIZ(errorType);
        C20223313xs c20223313xs2 = this.LIZIZ;
        if (str == null) {
            str = "";
        }
        c20223313xs2.getClass();
        c20223313xs2.LJFF = str;
        LJIIIZ();
    }
}
