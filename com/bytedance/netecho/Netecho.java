package com.bytedance.netecho;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.netecho.result.DnsResolveResult;
import com.bytedance.netecho.result.IcmpDetectResult;
import com.bytedance.netecho.result.IcmpPacketResult;
import com.bytedance.netecho.result.TcpDetectResult;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes17.dex */
public final class Netecho {
    public static final Netecho INSTANCE = new Netecho();
    public static final String TAG = "Netecho";
    public static final String LIB_NAME = "netecho";
    public static final int STAGE_ATON = 1;
    public static final int STAGE_SOCKET = 2;
    public static final int STAGE_SET_OPT = 3;
    public static final int STAGE_SEND = 4;
    public static final int STAGE_RECV = 5;
    public static final int STAGE_FINISH = 6;

    @JvmStatic
    public static final native IcmpDetectResult nativeDetectIcmp(String str, long j, int i);

    @JvmStatic
    public static final native IcmpDetectResult nativeDetectIcmpV6(String str, int i, long j, int i2);

    @JvmStatic
    public static final native TcpDetectResult nativeDetectTcp(String str, int i, long j);

    @JvmStatic
    public static final native TcpDetectResult nativeDetectTcpV6(String str, int i, long j);

    static {
        NetechoConfig.INSTANCE.getLoadLibrary().invoke("netecho");
    }

    @JvmStatic
    public static final IcmpPacketResult[] createIcmpPacketResultsArray(int i) {
        IcmpPacketResult[] icmpPacketResultArr = new IcmpPacketResult[i];
        for (int i2 = 0; i2 < i; i2++) {
            icmpPacketResultArr[i2] = null;
        }
        return icmpPacketResultArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.concurrent.CountDownLatch] */
    public final DnsResolveResult resolveDns(final String str, long j) throws InterruptedException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        boolean z = true;
        objectRef.element = new CountDownLatch(1);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = null;
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = null;
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.bytedance.netecho.Netecho.resolveDns.1
            public CallbackRunnable _d_p;

            /* renamed from: com_bytedance_netecho_Netecho$resolveDns$1_-542223861_java_net_InetAddress_getHostAddress, reason: not valid java name */
            public static String m606x79e0573f(InetAddress inetAddress) {
                if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                    return inetAddress.getHostAddress();
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                    return inetAddress.getHostAddress();
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                extraInfo.setHashTokenValue(-542223861);
                extraInfo.psm = 1;
                Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return (String) resultPreInvoke.getReturnValue();
                }
                String hostAddress = inetAddress.getHostAddress();
                heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
                return hostAddress;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Ref.ObjectRef objectRef4 = objectRef2;
                    InetAddress byName = InetAddress.getByName(str);
                    Intrinsics.checkExpressionValueIsNotNull(byName, "InetAddress.getByName(hostName)");
                    objectRef4.element = m606x79e0573f(byName);
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.b.netecho.Netecho$resolveDns$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    do {
                        Ref.ObjectRef objectRef5 = objectRef3;
                        new StringBuilder();
                        objectRef5.element = O.C(th.getClass().getSimpleName(), Constants.COLON_SEPARATOR, th.getMessage());
                        th = th.getCause();
                    } while (th != null);
                }
                ((CountDownLatch) objectRef.element).countDown();
            }
        }));
        ((CountDownLatch) objectRef.element).await(j, TimeUnit.MILLISECONDS);
        T t2 = objectRef2.element;
        if (t2 == 0) {
            z = false;
        }
        return new DnsResolveResult(z, (String) t2, (String) objectRef3.element);
    }

    @JvmStatic
    public static final TcpDetectResult createTcpDetectResult(boolean z, int i, int i2) {
        return new TcpDetectResult(z, i, i2);
    }

    public final IcmpDetectResult detectIcmp(String str, long j, int i) {
        return nativeDetectIcmp(str, j, i);
    }

    public final TcpDetectResult detectTcp(String str, int i, long j) {
        return nativeDetectTcp(str, i, j);
    }

    public final TcpDetectResult detectTcpV6(String str, int i, long j) {
        return nativeDetectTcpV6(str, i, j);
    }

    @JvmStatic
    public static final IcmpDetectResult createIcmpDetectResult(boolean z, IcmpPacketResult[] icmpPacketResultArr, int i, int i2) {
        return new IcmpDetectResult(z, icmpPacketResultArr, i, i2);
    }

    public final IcmpDetectResult detectIcmpV6(String str, int i, long j, int i2) {
        return nativeDetectIcmpV6(str, i, j, i2);
    }

    @JvmStatic
    public static final void addIcmpPacketResultToArray(IcmpPacketResult[] icmpPacketResultArr, int i, boolean z, int i2, float f, int i3) {
        icmpPacketResultArr[i] = new IcmpPacketResult(z, i2, f, i3);
    }
}
