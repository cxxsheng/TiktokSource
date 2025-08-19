package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader;

import X.C1744820vOf;
import X.C1865490yXI;
import X.C20437814rN;
import X.C20437914rO;
import X.C558620Lon;
import X.C558860LpB;
import X.C568800MCl;
import X.InterfaceC1865560yXP;
import android.os.Message;
import com.bytedance.ies.im.core.api.net.NetworkState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.RetryUploadItemCenter;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImRetryUploadItemExperiment;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class RetryUploadItemCenter extends TransmitHandler implements InterfaceC1865560yXP {
    public static final RetryUploadItemCenter r;
    public static long s;

    /* renamed from: t, reason: collision with root package name */
    public static final Lazy f10544t;
    public static volatile C1744820vOf u;

    public RetryUploadItemCenter() {
        super(C558860LpB.LIZ());
    }

    public static CopyOnWriteArrayList LJI() {
        return (CopyOnWriteArrayList) f10544t.getValue();
    }

    @JvmStatic
    public static final boolean LJII() {
        if (((Number) ImRetryUploadItemExperiment.LIZ.getValue()).intValue() > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJIIJ() {
        if (!LJII()) {
            return;
        }
        RetryUploadItemCenter retryUploadItemCenter = r;
        retryUploadItemCenter.getClass();
        LJI().clear();
        u = null;
        s = 2000L;
        QmiHandler.removeMessages2(retryUploadItemCenter, 10);
    }

    static {
        RetryUploadItemCenter retryUploadItemCenter = new RetryUploadItemCenter();
        QmiHandler.setName2(retryUploadItemCenter, "RetryUploadItemCenter_<clinit>_INSTANCE");
        RetryUploadItemCenter retryUploadItemCenter2 = retryUploadItemCenter;
        r = retryUploadItemCenter2;
        retryUploadItemCenter2.getClass();
        s = 2000L;
        f10544t = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(436));
        C20437814rN.LJ();
        NetworkDependImpl.LIZ.LIZ(retryUploadItemCenter2);
    }

    public final void LJIILIIL() {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        c20437914rO.LIZJ("RetryUploadItemCenter ", "retryNext");
        if (LJII() && C568800MCl.LJ()) {
            synchronized (this) {
                if (u == null) {
                    r.getClass();
                    if (!LJI().isEmpty()) {
                        boolean z = false;
                        u = (C1744820vOf) LJI().get(0);
                        C1744820vOf c1744820vOf = u;
                        if (c1744820vOf != null) {
                            if (((Number) ImRetryUploadItemExperiment.LIZ.getValue()).intValue() > 0 && System.currentTimeMillis() - c1744820vOf.e > ((Number) r2.getValue()).intValue()) {
                                z = true;
                            }
                        }
                        if (u != null && !z) {
                            C1744820vOf c1744820vOf2 = u;
                            if (c1744820vOf2 != null) {
                                c1744820vOf2.d = true;
                            }
                            C1744820vOf c1744820vOf3 = u;
                            if (c1744820vOf3 != null) {
                                c1744820vOf3.run();
                                return;
                            }
                            return;
                        }
                        C20437814rN.LIZLLL();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("retryingUploadItem is null or timeout, retryingUploadItem:");
                        sb.append(u);
                        sb.append(", isRetryTimeout:");
                        sb.append(z);
                        c20437914rO.LIZJ("RetryUploadItemCenter ", StringBuilderCache.release(sb));
                        synchronized (this) {
                            LJI().remove(u);
                            u = null;
                        }
                        LJIILIIL();
                        return;
                    }
                }
                C20437814rN.LIZLLL();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("retrying now:");
                sb2.append(u);
                sb2.append(" or no need to retry");
                c20437914rO.LIZJ("RetryUploadItemCenter ", StringBuilderCache.release(sb2));
            }
        }
    }

    @JvmStatic
    public static final void LJIIIZ(C1744820vOf c1744820vOf) {
        if (LJII() && c1744820vOf != null) {
            RetryUploadItemCenter retryUploadItemCenter = r;
            synchronized (retryUploadItemCenter) {
                if (Intrinsics.areEqual(c1744820vOf, u)) {
                    u = null;
                }
                s = 2000L;
                LJI().remove(c1744820vOf);
                if (c1744820vOf.d && (!LJI().isEmpty())) {
                    QmiHandler.removeMessages2(retryUploadItemCenter, 10);
                    retryUploadItemCenter.sendEmptyMessage(10);
                }
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            QmiHandler.removeMessages2(this, 10);
            C20437814rN.LIZLLL();
            C20437914rO.LIZ.LIZJ("RetryUploadItemCenter ", "handleMessage");
            ImTask.callInBackground("RetryUploadItemCenter_handleMessage", new Callable() { // from class: X.0vPp
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    RetryUploadItemCenter.r.LJIILIIL();
                    return Unit.INSTANCE;
                }
            });
        } finally {
            StackCarrier.restore();
        }
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(C1744820vOf c1744820vOf) {
        if (LJII() && c1744820vOf != null) {
            RetryUploadItemCenter retryUploadItemCenter = r;
            synchronized (retryUploadItemCenter) {
                if (Intrinsics.areEqual(c1744820vOf, u)) {
                    u = null;
                }
                if (c1744820vOf.d) {
                    s *= 3;
                    C20437814rN.LIZLLL();
                    C20437914rO c20437914rO = C20437914rO.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("nextBeatPeriodWs:");
                    sb.append(s);
                    c20437914rO.LIZJ("RetryUploadItemCenter ", StringBuilderCache.release(sb));
                } else if (!LJI().contains(c1744820vOf)) {
                    LJI().add(c1744820vOf);
                    C20437814rN.LIZLLL();
                    C20437914rO c20437914rO2 = C20437914rO.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("queue size:");
                    sb2.append(LJI().size());
                    c20437914rO2.LIZJ("RetryUploadItemCenter ", StringBuilderCache.release(sb2));
                }
                if (!QmiHandler.hasMessages2(retryUploadItemCenter, 10)) {
                    retryUploadItemCenter.sendEmptyMessageDelayed(10, s);
                }
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1865560yXP
    public final void LIZLLL(C1865490yXI stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        if (!LJI().isEmpty() && C568800MCl.LJ()) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNetworkStateChanged: ");
            sb.append(stateInfo);
            c20437914rO.LIZJ("RetryUploadItemCenter ", StringBuilderCache.release(sb));
            if (stateInfo.LIZ == NetworkState.CONNECTED) {
                synchronized (this) {
                    C20437814rN.LIZLLL();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onNetworkStateChanged, retryingUploadItem:");
                    sb2.append(u);
                    sb2.append(", nextBeatPeriodWs:");
                    sb2.append(s);
                    c20437914rO.LIZJ("RetryUploadItemCenter ", StringBuilderCache.release(sb2));
                    long j = s;
                    RetryUploadItemCenter retryUploadItemCenter = r;
                    retryUploadItemCenter.getClass();
                    if (j > 2000) {
                        s = 2000L;
                        QmiHandler.removeMessages2(retryUploadItemCenter, 10);
                    }
                    if ((!LJI().isEmpty()) && !QmiHandler.hasMessages2(retryUploadItemCenter, 10)) {
                        retryUploadItemCenter.sendEmptyMessageDelayed(10, s);
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final boolean LJIIJJI(C1744820vOf c1744820vOf, C558620Lon c558620Lon) {
        Long l;
        if (!LJII() || c1744820vOf == null || c558620Lon == null || (l = c558620Lon.LIZIZ) == null || l.longValue() != -2) {
            return false;
        }
        LJIIIIZZ(c1744820vOf);
        return true;
    }

    @JvmStatic
    public static final boolean LJIIL(C1744820vOf c1744820vOf, C558620Lon c558620Lon) {
        String str;
        if (!LJII() || c1744820vOf == null || c558620Lon == null) {
            return false;
        }
        Long l = c558620Lon.LIZIZ;
        if ((l == null || l.longValue() != -2) && ((str = c558620Lon.LIZJ) == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "abort upload for offline", false, 2, (Object) null))) {
            return false;
        }
        LJIIIIZZ(c1744820vOf);
        return true;
    }
}
