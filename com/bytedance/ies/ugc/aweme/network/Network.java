package com.bytedance.ies.ugc.aweme.network;

import X.C1A5J;
import X.C20213713wK;
import X.InterfaceC2377921Hw3;
import Y.AConsumerS127S0100000_40;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.TTNetThreadConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.network.NetworkConfigBuilder;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;

/* loaded from: classes36.dex */
public final class Network {
    public static volatile boolean LIZJ;
    public static volatile C20213713wK LIZLLL;
    public static volatile NetworkConfigBuilder LJ;
    public static boolean LJFF;
    public static final Network LIZ = new Network();
    public static final Object LIZIZ = new Object();
    public static final List<String> LJI = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"MI PAD 2", "YT3-X90L", "YT3-X90F", "GT-810"});
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(69));

    @JvmStatic
    public static final C20213713wK LIZ() {
        C20213713wK c20213713wK;
        if (LIZLLL != null) {
            return LIZLLL;
        }
        if (LJ != null) {
            synchronized (LIZ) {
                if (LIZLLL == null) {
                    NetworkConfigBuilder networkConfigBuilder = LJ;
                    if (networkConfigBuilder != null) {
                        networkConfigBuilder.LIZIZ.invoke(networkConfigBuilder);
                        c20213713wK = new C20213713wK(networkConfigBuilder);
                    } else {
                        c20213713wK = null;
                    }
                    LIZLLL = c20213713wK;
                }
            }
            LJ = null;
        }
        return LIZLLL;
    }

    public static void LJ() {
        if (LIZJ) {
            return;
        }
        Object obj = LIZIZ;
        synchronized (obj) {
            if (!LIZJ) {
                try {
                    obj.wait();
                    LIZJ = true;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.n.net52", "waitTTNetInit", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    public static String LIZIZ(String str) {
        if (str == "NULL") {
            return "";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1738527187) {
            if (iHashCode != -1084699301) {
                if (iHashCode != 1977733145 || !str.equals("INIT_THREAD")) {
                    return "";
                }
                return String.valueOf(TTNetThreadConfig.ThreadType.INIT_THREAD.ordinal());
            }
            if (!str.equals("NETWORK_THREAD")) {
                return "";
            }
            return String.valueOf(TTNetThreadConfig.ThreadType.NETWORK_THREAD.ordinal());
        }
        if (!str.equals("FILE_THREAD")) {
            return "";
        }
        return String.valueOf(TTNetThreadConfig.ThreadType.FILE_THREAD.ordinal());
    }

    public static void LIZLLL(int i, int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        TTNetThreadConfig tTNetThreadConfig = new TTNetThreadConfig();
        tTNetThreadConfig.LIZ = TTNetThreadConfig.ThreadType.NETWORK_THREAD;
        tTNetThreadConfig.LIZIZ = i;
        TTNetThreadConfig tTNetThreadConfig2 = new TTNetThreadConfig();
        tTNetThreadConfig2.LIZ = TTNetThreadConfig.ThreadType.FILE_THREAD;
        tTNetThreadConfig2.LIZIZ = i2;
        TTNetThreadConfig tTNetThreadConfig3 = new TTNetThreadConfig();
        tTNetThreadConfig3.LIZ = TTNetThreadConfig.ThreadType.INIT_THREAD;
        tTNetThreadConfig3.LIZIZ = i3;
        arrayList.add(tTNetThreadConfig);
        arrayList.add(tTNetThreadConfig2);
        arrayList.add(tTNetThreadConfig3);
        TTNetInit.setTTNetThreadConfigInfoManager(new C1A5J(arrayList, new InterfaceC2377921Hw3() { // from class: X.13Ez
            @Override // X.InterfaceC2377921Hw3
            public final void LIZ() {
            }

            @Override // X.InterfaceC2377921Hw3
            public final void bindBigCore() {
            }

            @Override // X.InterfaceC2377921Hw3
            public final void resetCoreBind() {
            }
        }));
    }

    public static void LIZJ(int i, int i2, int i3) {
        if (i != -100) {
            ((ThreadConfigSetApi) LJII.getValue()).setThreadConfigDynamic(ProfileManager.VERSION, LIZIZ(TTNetThreadConfig.ThreadType.NETWORK_THREAD.toString()), String.valueOf(i)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(14), 9), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(210), 9));
        }
        if (i2 != -100) {
            ((ThreadConfigSetApi) LJII.getValue()).setThreadConfigDynamic(ProfileManager.VERSION, LIZIZ(TTNetThreadConfig.ThreadType.FILE_THREAD.toString()), String.valueOf(i2)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(15), 9), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(211), 9));
        }
        if (i3 != -100) {
            ((ThreadConfigSetApi) LJII.getValue()).setThreadConfigDynamic(ProfileManager.VERSION, LIZIZ(TTNetThreadConfig.ThreadType.INIT_THREAD.toString()), String.valueOf(i3)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(16), 9), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(212), 9));
        }
    }
}
