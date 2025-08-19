package com.bytedance.ies.im.core.core;

import X.C1103850eiq;
import X.C1745310vPS;
import X.C20437814rN;
import X.C20437914rO;
import X.C20440214rl;
import X.InterfaceC20440314rm;
import X.InterfaceC20452714tm;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes37.dex */
public final class TokenManager extends TransmitHandler implements InterfaceC20452714tm {
    public static final TokenManager r;
    public static volatile int s;

    /* renamed from: t, reason: collision with root package name */
    public static volatile boolean f7594t;
    public static volatile boolean u;
    public static volatile boolean v;
    public static final Lazy w;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public TokenManager() {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    static {
        TokenManager tokenManager = new TokenManager();
        QmiHandler.setName2(tokenManager, "TokenManager_<clinit>_INSTANCE");
        r = tokenManager;
        u = true;
        w = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(42));
    }

    public final void LJIIJ() {
        if (v) {
            return;
        }
        v = true;
        C20437814rN.LIZLLL();
        C20437914rO.LIZ.LIZJ("TokenManager", "init");
        u = true;
        LJII();
    }

    public final void LJIIIIZZ() {
        String strLIZIZ = C1103850eiq.LIZIZ();
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensure: ");
        sb.append(v);
        sb.append(", ");
        sb.append(u);
        sb.append(", ");
        sb.append(strLIZIZ);
        sb.append(' ');
        sb.append(C20437814rN.LIZ().LIZJ());
        c20437914rO.LIZJ("TokenManager", StringBuilderCache.release(sb));
        if (!v) {
            LJIIJ();
        }
        if (strLIZIZ.length() == 0) {
            LJII();
        }
    }

    public final String LJIIIZ() {
        String str = "";
        if (!C20437814rN.LIZ().LJ()) {
            C20437814rN.LIZLLL();
            C20437914rO.LIZ.LIZJ("TokenManager", "getToken not login");
            return "";
        }
        String strLIZIZ = C1103850eiq.LIZIZ();
        String strLIZJ = C20437814rN.LIZ().LIZJ();
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getToken: ");
        sb.append(strLIZIZ);
        sb.append(", ");
        sb.append(str);
        c20437914rO.LIZJ("TokenManager", StringBuilderCache.release(sb));
        if (strLIZIZ.length() <= 0) {
            return str;
        }
        return strLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.bytedance.ies.im.core.core.TokenManager$doFetchTask$3] */
    public final void LJII() {
        C20437814rN.LIZ().getClass();
        if (C20437814rN.LIZ().LJI()) {
            return;
        }
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doFetchTask start: ");
        sb.append(f7594t);
        sb.append(", ");
        sb.append(C20437814rN.LIZ().LJ());
        c20437914rO.LIZJ("TokenManager", StringBuilderCache.release(sb));
        if (f7594t) {
            return;
        }
        if (!C20437814rN.LIZ().LJ()) {
            s = 0;
            QmiHandler.removeMessages2(this, 1);
            LJIILIIL("");
        } else {
            f7594t = true;
            C20437814rN.LJ();
            NetworkDependImpl.LIZ.LIZIZ(u, new C1745310vPS(AFLambdaS399S0000000_41.get$arr$(11), AFLambdaS399S0000000_41.get$arr$(12)), new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.ies.im.core.core.TokenManager$doFetchTask$3
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            });
        }
    }

    public final void LJI(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        QmiHandler.removeMessages2(this, 1);
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMessage: ");
        sb.append(s);
        c20437914rO.LIZJ("TokenManager", StringBuilderCache.release(sb));
        if (msg.what == 1) {
            LJII();
        }
    }

    public final void LJIIL(long j) {
        s++;
        long j2 = s * j;
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("retryTokenTask isFetching: ");
        sb.append(f7594t);
        sb.append(", retryTimes: ");
        sb.append(s);
        sb.append(", delay:");
        sb.append(j2);
        c20437914rO.LIZJ("TokenManager", StringBuilderCache.release(sb));
        if (f7594t || s > 10) {
            return;
        }
        QmiHandler.removeMessages2(this, 1);
        sendEmptyMessageDelayed(1, j2);
    }

    public final void LJIILIIL(String str) {
        String strLIZIZ = C1103850eiq.LIZIZ();
        C1103850eiq.LIZ().storeString("token", str);
        if (!Intrinsics.areEqual(strLIZIZ, str)) {
            Iterator it = ((CopyOnWriteArraySet) w.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC20440314rm) it.next()).LIZ(strLIZIZ, str);
            }
        }
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLocalToken: ");
        sb.append(strLIZIZ);
        sb.append(", ");
        sb.append(str);
        c20437914rO.LIZJ("TokenManager", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC20452714tm
    public final void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAccountChange: ");
        sb.append(type);
        sb.append(", ");
        if (c20440214rl != null) {
            str = c20440214rl.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c20437914rO.LIZJ("TokenManager", StringBuilderCache.release(sb));
        LJIILIIL("");
        if (type == AccountChangeType.LOGIN || type == AccountChangeType.SWITCH) {
            u = true;
            LJII();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    public final void LJIIJJI(AccountChangeType type, AccountChangeType realType, C20440214rl c20440214rl) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(realType, "realType");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (type == AccountChangeType.SWITCH) {
            objectRef.element = C1103850eiq.LIZIZ();
        }
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.14rX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C20433614qh.LJIJI().LLIIIL(objectRef.element);
            }
        });
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAccountChange checkSwitch type: ");
        sb.append(type);
        sb.append(",realType:");
        sb.append(realType);
        sb.append(" preToken:");
        sb.append((String) objectRef.element);
        c20437914rO.LIZJ("TokenManager", StringBuilderCache.release(sb));
        onAccountChange(realType, c20440214rl);
    }
}
