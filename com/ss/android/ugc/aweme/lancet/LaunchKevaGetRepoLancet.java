package com.ss.android.ugc.aweme.lancet;

import X.C1249440iVf;
import X.C1259950imc;
import X.C997103oM;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaProxyImpl;
import com.ss.android.ugc.aweme.legoImp.task.LoadKevaRepoTask;
import java.util.concurrent.ConcurrentHashMap;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes21.dex */
public class LaunchKevaGetRepoLancet {
    public static volatile boolean isApplicationFinished = false;
    public static volatile int sLoaded = -1;

    public static boolean isHook() {
        return LoadKevaRepoTask.a;
    }

    public void doLoadRepo(boolean z) {
        if (sLoaded == -1 && "ab_repo_cold_boot".equals(This.getField("mName"))) {
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LIZLLL("read_cold_boot_repo_duration", true);
            Origin.callVoid();
            c1259950imc.LJI("read_cold_boot_repo_duration", true);
            sLoaded = 1;
            return;
        }
        Origin.callVoid();
    }

    public static Keva getRepo(String str) {
        if (isHook()) {
            return getKevaProxy(str, 0);
        }
        if (!isApplicationFinished && C1249440iVf.LIZJ() && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync(str, 0);
        }
        return (Keva) Origin.call();
    }

    public static KevaProxyImpl getKevaProxy(String str, int i) {
        ConcurrentHashMap<String, KevaProxyImpl> concurrentHashMap = LoadKevaRepoTask.b;
        KevaProxyImpl kevaProxyImpl = concurrentHashMap.get(str);
        if (kevaProxyImpl == null) {
            KevaProxyImpl kevaProxyImpl2 = new KevaProxyImpl(str, i);
            concurrentHashMap.put(str, kevaProxyImpl2);
            return kevaProxyImpl2;
        }
        return kevaProxyImpl;
    }

    public static Keva getRepoSync(String str, int i) {
        if (isHook()) {
            return getKevaProxy(str, i);
        }
        return (Keva) Origin.call();
    }

    public static Keva getRepo(String str, int i) {
        if (isHook()) {
            return getKevaProxy(str, i);
        }
        if (!isApplicationFinished && C1249440iVf.LIZJ() && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync(str, i);
        }
        return (Keva) Origin.call();
    }
}
