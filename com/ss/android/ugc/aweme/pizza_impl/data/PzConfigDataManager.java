package com.ss.android.ugc.aweme.pizza_impl.data;

import X.AbstractC1790550waQ;
import X.C0UMM;
import X.C1790350wa6;
import X.C1790380wa9;
import X.C1790460waH;
import X.C1790570waS;
import X.C459680Htb;
import X.InterfaceC547590LSw;
import Y.AConsumerS122S0100000_35;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.pizza_impl.data.PzConfigDataManager;
import com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain;
import com.ss.android.ugc.aweme.pizza_impl.domain.PzDomainsManager;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaRemoteApiDisable;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pizza_api.PzDomainName;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes30.dex */
public final class PzConfigDataManager {
    public static final ConcurrentHashMap<String, C1790350wa6> LIZ;
    public static final ConcurrentHashMap<String, Boolean> LIZIZ;
    public static final Object LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static final AtomicInteger LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static final ConcurrentHashMap<String, Boolean> LJIIIIZZ;
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<InterfaceC547590LSw>> LJIIIZ;
    public static final ConcurrentHashMap<String, Integer> LJIIJ;
    public static final CoroutineScope LJIIJJI;

    static {
        PzConfigDataManager pzConfigDataManager = new PzConfigDataManager();
        LIZ = new ConcurrentHashMap<>();
        new ConcurrentHashMap();
        LIZIZ = new ConcurrentHashMap<>();
        LIZJ = new Object();
        LJFF = new AtomicInteger();
        LJI = true;
        LJII = true;
        LJIIIIZZ = new ConcurrentHashMap<>();
        LJIIIZ = new ConcurrentHashMap<>();
        LJIIJ = new ConcurrentHashMap<>();
        LJIIJJI = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(new CoroutineName("PzConfigDataManager")).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C1790380wa9(CoroutineExceptionHandler.Key)));
        LJII = NetworkStateManager.getInstance().LIZ();
        EventBusWrapper.register(pzConfigDataManager);
        for (PzDomainName pzDomainName : PzDomainName.values()) {
            LJIIJ.put(pzDomainName.getValue(), -1);
            LJIIIZ.put(pzDomainName.getValue(), new CopyOnWriteArrayList<>());
        }
    }

    public static Map LIZIZ(String str) {
        return MapsKt__MapsJVMKt.mapOf(new Pair(Scene.SCENE_SERVICE, str));
    }

    public static boolean LIZLLL(String str) {
        if (LIZ.get(str) == null && !Intrinsics.areEqual(LIZIZ.get(str), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public static void LJI(String domainName) {
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getHomepageDebugService();
    }

    @Subscribe
    public final void onNetStateChanged(C459680Htb event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LJII && NetworkStateManager.getInstance().LIZ() && !LJI) {
            LIZ("net_changed", false);
        }
        LJII = NetworkStateManager.getInstance().LIZ();
    }

    public static void LJ(final String domainName) {
        String strLIZJ;
        LIZIZ.put(domainName, Boolean.FALSE);
        final C1790350wa6 c1790350wa6 = LIZ.get(domainName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("domain:");
        sb.append(domainName);
        sb.append(", notifyDataChanged. data hash:");
        Integer numValueOf = null;
        if (c1790350wa6 != null) {
            strLIZJ = c1790350wa6.LIZJ();
        } else {
            strLIZJ = null;
        }
        sb.append(strLIZJ);
        sb.append(" source:");
        if (c1790350wa6 != null) {
            numValueOf = Integer.valueOf(c1790350wa6.LJIIIZ);
        }
        sb.append(numValueOf);
        AbstractC1790550waQ.LIZLLL("Domain", StringBuilderCache.release(sb));
        if (c1790350wa6 != null) {
            ConcurrentHashMap<String, PzDomain> concurrentHashMap = PzDomainsManager.LIZ;
            Intrinsics.checkNotNullParameter(domainName, "domainName");
            final PzDomain pzDomain = PzDomainsManager.LIZ.get(domainName);
            if (pzDomain != null) {
                pzDomain.LIZLLL().submit(new Runnable() { // from class: X.0wa1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strLIZJ2;
                        PzDomain pzDomain2 = pzDomain;
                        C1790350wa6 c1790350wa62 = c1790350wa6;
                        pzDomain2.getClass();
                        C1790570waS c1790570waS = C1790570waS.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("domain:");
                        sb2.append(pzDomain2.LIZ);
                        sb2.append(", updateDomainData. data hash:");
                        C1790350wa6 c1790350wa63 = pzDomain2.LIZIZ;
                        Integer numValueOf2 = null;
                        if (c1790350wa63 != null) {
                            strLIZJ2 = c1790350wa63.LIZJ();
                        } else {
                            strLIZJ2 = null;
                        }
                        sb2.append(strLIZJ2);
                        sb2.append(" source:");
                        C1790350wa6 c1790350wa64 = pzDomain2.LIZIZ;
                        if (c1790350wa64 != null) {
                            numValueOf2 = Integer.valueOf(c1790350wa64.LJIIIZ);
                        }
                        sb2.append(numValueOf2);
                        c1790570waS.LIZJ("Domain", StringBuilderCache.release(sb2));
                        pzDomain2.LIZIZ = c1790350wa62;
                        ConcurrentHashMap<String, C1790350wa6> concurrentHashMap2 = PzConfigDataManager.LIZ;
                        PzConfigDataManager.LJI(pzDomain2.LIZ);
                        PzConfigDataManager.LJFF(6, domainName);
                    }
                });
            }
        }
    }

    public static void LJFF(int i, String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            for (Map.Entry<String, Integer> entry : LJIIJ.entrySet()) {
                LJIIJ.put(entry.getKey(), Integer.valueOf(i));
                BuildersKt__Builders_commonKt.launch$default(LJIIJJI, null, null, new PzConfigDataManager$notifyStateFinishedIfNeed$1(entry.getKey(), i, null), 3, null);
            }
            return;
        }
        Integer numValueOf = Integer.valueOf(i);
        ConcurrentHashMap<String, Integer> concurrentHashMap = LJIIJ;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        concurrentHashMap.put(str2, numValueOf);
        if (str == null) {
            str = "";
        }
        BuildersKt__Builders_commonKt.launch$default(LJIIJJI, null, null, new PzConfigDataManager$notifyStateFinishedIfNeed$1(str, i, null), 3, null);
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [T, io.reactivex.disposables.Disposable] */
    public static void LIZ(String scene, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (((Boolean) PizzaRemoteApiDisable.LIZ.getValue()).booleanValue()) {
            C1790570waS.LIZ.LJI("Remote", "disable fetchRemoteData.");
            return;
        }
        int iIncrementAndGet = LJFF.incrementAndGet();
        if (TextUtils.isEmpty(DeviceRegisterManager.getDeviceId())) {
            C1790570waS.LIZ.LJI("Remote", "did is empty.");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = DeviceidManager.INSTANCE.getDiviceIdChangedOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS144S1100000_19(scene, (String) objectRef, (Ref.ObjectRef<Disposable>) 25), 20));
            C1790460waH.LIZLLL.LJIIIZ(-1, LIZIZ(scene), z);
            return;
        }
        LJI = false;
        C1790570waS c1790570waS = C1790570waS.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchData scene:");
        sb.append(scene);
        sb.append(", requestId:");
        sb.append(iIncrementAndGet);
        sb.append(" isRetry:");
        sb.append(z);
        c1790570waS.LIZJ("Remote", StringBuilderCache.release(sb));
        C1790460waH.LIZLLL.LJIIIZ(0, LIZIZ(scene), z);
        LJFF(4, null);
        BuildersKt__Builders_commonKt.launch$default(LJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PzConfigDataManager$fetchRemoteData$2(iIncrementAndGet, z, scene, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.ss.android.ugc.pizza_api.PzDomainName] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.ss.android.ugc.pizza_api.PzDomainName[]] */
    public static C1790350wa6 LIZJ(String domainName, C0UMM from) {
        Integer numValueOf;
        ?? r2;
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        Intrinsics.checkNotNullParameter(from, "from");
        boolean zLIZLLL = LIZLLL(domainName);
        String strLIZJ = null;
        if (zLIZLLL) {
            ?? Values = PzDomainName.values();
            int length = Values.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    r2 = Values[i];
                    if (Intrinsics.areEqual(domainName, r2.getValue())) {
                        break;
                    }
                    i++;
                } else {
                    r2 = LIZJ;
                    break;
                }
            }
            synchronized (r2) {
                if (LIZLLL(domainName)) {
                    C1790350wa6 c1790350wa6LIZ = PzConfigDataLocalSource.LIZ(domainName, from);
                    if (c1790350wa6LIZ != null) {
                        LIZ.put(domainName, c1790350wa6LIZ);
                    }
                    LIZIZ.put(domainName, Boolean.TRUE);
                }
            }
        }
        C1790350wa6 c1790350wa6 = LIZ.get(domainName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("domain ");
        sb.append(domainName);
        sb.append(" from ");
        sb.append(from.LIZ);
        sb.append(" msg ");
        sb.append(from.LIZIZ);
        sb.append(". hasNotLoaded ");
        sb.append(zLIZLLL);
        sb.append(" source ");
        if (c1790350wa6 != null) {
            numValueOf = Integer.valueOf(c1790350wa6.LJIIIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" hash ");
        if (c1790350wa6 != null) {
            strLIZJ = c1790350wa6.LIZJ();
        }
        sb.append(strLIZJ);
        sb.append(' ');
        ALog.i("LoggerPizzaConfig", StringBuilderCache.release(sb));
        return c1790350wa6;
    }
}
