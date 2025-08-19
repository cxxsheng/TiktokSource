package com.bytedance.bdp.appbase.service.shortcut.chain;

import X.C0HCX;
import X.C0HFB;
import X.C0HFE;
import X.C0HFF;
import X.C0HFG;
import X.C0HFJ;
import X.C0HFQ;
import X.C0HFR;
import X.C0HFT;
import X.C0HFX;
import X.C1804890wxY;
import android.app.Application;
import android.os.Looper;
import android.os.Message;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.bdp.appbase.service.shortcut.entity.ResultType;
import com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ProcessChainInstall extends C0HFQ {
    public static final Lazy<Long> LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(47));
    public final String LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public C0HFR LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;

    public final void LJ() {
        if (!this.LJIIIZ && this.LIZIZ.isShowGuideDialog() && !this.LJIIL) {
            this.LJIIL = true;
            BdpPool.runOnMain(new ALambdaS841S0100000_10(this, 36));
        }
    }

    public final void LJFF() {
        BdpHandler bdpHandler;
        Iterator it = ((ArrayList) this.LJII).iterator();
        while (it.hasNext()) {
            ((AbstractProcess) it.next()).LIZJ();
        }
        ((ArrayList) this.LJII).clear();
        C0HFR c0hfr = this.LJIIJ;
        if (c0hfr != null) {
            Application application = this.LIZ.getApplicationContext();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type android.app.Application");
            Intrinsics.checkNotNullParameter(application, "application");
            application.unregisterActivityLifecycleCallbacks(c0hfr);
            C0HFT c0hft = c0hfr.e;
            if (c0hft != null && (bdpHandler = c0hfr.f) != null) {
                QmiHandler.removeCallbacks2(bdpHandler, c0hft);
            }
            c0hfr.a = null;
            c0hfr.b = null;
        }
        LIZLLL(1003, 500L);
    }

    @Override // X.C0HFQ
    public final void LIZ(Message m2) {
        Intrinsics.checkNotNullParameter(m2, "m");
        switch (m2.what) {
            case 1000:
                synchronized (this) {
                    this.LJIIJJI = 1;
                }
                try {
                    if (DebugUtil.DEBUGLOG) {
                        String str = this.LJIIIIZZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("current thread:");
                        sb.append(ThreadMethodProxy.currentThread().getName());
                        BdpLogger.d(str, StringBuilderCache.release(sb));
                    }
                    C0HFB c0hfb = new C0HFB(this);
                    C0HFE c0hfe = new C0HFE(this, c0hfb);
                    C0HFG c0hfg = new C0HFG(this, c0hfe);
                    C0HFF c0hff = new C0HFF(this, c0hfg);
                    ((ArrayList) this.LJII).add(c0hff);
                    ((ArrayList) this.LJII).add(c0hfg);
                    ((ArrayList) this.LJII).add(c0hfe);
                    ((ArrayList) this.LJII).add(c0hfb);
                    c0hff.LIZLLL(null);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.cha5.pro183", "pro26int1", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e(this.LJIIIIZZ, e);
                    LIZIZ(ResultType.NATIVE_EXCEPTION, e);
                    return;
                }
            case 1001:
                if (C0HCX.LIZLLL(this.LIZ.getApplicationContext(), this.LIZIZ.getShortcutEntity()).LIZ) {
                    LIZIZ(ResultType.INSTALL_SUCCESS, null);
                    return;
                } else {
                    LIZIZ(ResultType.TIME_OUT, null);
                    LJ();
                    return;
                }
            case 1002:
                LJ();
                return;
            case 1003:
                LIZJ();
                return;
            default:
                return;
        }
    }

    @Override // X.C0HFQ
    public final void LIZIZ(ResultType res, Object obj) {
        String strRelease;
        Intrinsics.checkNotNullParameter(res, "res");
        if (DebugUtil.DEBUGLOG) {
            String str = this.LJIIIIZZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCompleted");
            sb.append(res);
            BdpLogger.d(str, StringBuilderCache.release(sb));
        }
        synchronized (this) {
            this.LJIIJJI = 3;
        }
        if (QmiHandler.hasMessages2(this.LJ, 1001)) {
            QmiHandler.removeMessages2(this.LJ, 1001);
        }
        switch (C0HFJ.LIZ[res.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                if (obj instanceof Throwable) {
                    strRelease = StackUtil.getStackInfoFromThrowable((Throwable) obj, 0, 5);
                } else if (obj instanceof String) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(':');
                    sb2.append(obj);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = "";
                }
                ResultType resultType = ResultType.USER_CANCEL;
                if (res != resultType) {
                    BdpAppContext bdpAppContext = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(res.getValue());
                    sb3.append(strRelease);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    String strLIZ = C1804890wxY.LIZ(this.LIZIZ.getRequestCaller());
                    ShortcutRequest shortcutRequest = this.LIZIZ;
                    C1804890wxY.LJIIIZ(bdpAppContext, "fail", strRelease2, strLIZ, "shortcut", shortcutRequest.LIZLLL, shortcutRequest.LJ);
                } else {
                    BdpAppContext bdpAppContext2 = this.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(res.getValue());
                    sb4.append(strRelease);
                    String strRelease3 = StringBuilderCache.release(sb4);
                    String strLIZ2 = C1804890wxY.LIZ(this.LIZIZ.getRequestCaller());
                    ShortcutRequest shortcutRequest2 = this.LIZIZ;
                    C1804890wxY.LJIIIZ(bdpAppContext2, "cancel", strRelease3, strLIZ2, "shortcut", shortcutRequest2.LIZLLL, shortcutRequest2.LJ);
                }
                if (res != resultType && res != ResultType.TIME_OUT) {
                    LJ();
                }
                C0HFX c0hfx = this.LJFF;
                if (c0hfx != null) {
                    c0hfx.LIZ(res);
                }
                LJFF();
                return;
            case 11:
            case 12:
            case 13:
                BdpAppContext bdpAppContext3 = this.LIZ;
                String value = res.getValue();
                String strLIZ3 = C1804890wxY.LIZ(this.LIZIZ.getRequestCaller());
                ShortcutRequest shortcutRequest3 = this.LIZIZ;
                C1804890wxY.LJIIIZ(bdpAppContext3, "success", value, strLIZ3, "shortcut", shortcutRequest3.LIZLLL, shortcutRequest3.LJ);
                C0HFX c0hfx2 = this.LJFF;
                if (c0hfx2 != null) {
                    c0hfx2.LIZJ(null);
                }
                LJFF();
                ToastUtils toastUtils = ToastUtils.INSTANCE;
                Application applicationContext = this.LIZ.getApplicationContext();
                String string = ResUtils.getString(R.string.bdpapp_m_added_desktop);
                Intrinsics.checkNotNullExpressionValue(string, "getString(\n             …g.bdpapp_m_added_desktop)");
                toastUtils.showToast(applicationContext, string, 0);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessChainInstall(BdpAppContext context, ShortcutRequest request, Looper looper) {
        super(context, request, looper);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.LJIIIIZZ = "ProcessChainInstall";
    }
}
