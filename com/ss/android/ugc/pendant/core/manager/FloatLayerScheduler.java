package com.ss.android.ugc.pendant.core.manager;

import X.AnonymousClass1463;
import X.C1039703vE;
import X.C1102220egD;
import X.C1106150emY;
import X.C1127460fKv;
import X.C1127470fKw;
import X.C1127740fLN;
import X.C1128980fNN;
import X.C1129000fNP;
import X.C1129020fNR;
import X.C1129030fNS;
import X.C1129040fNT;
import X.C1129070fNW;
import X.C1129110fNa;
import X.C1129130fNc;
import X.InterfaceC1003830c7W;
import X.InterfaceC1102404Ct;
import X.InterfaceC1103330ei0;
import X.InterfaceC1126160fIp;
import X.InterfaceC1126520fJP;
import X.InterfaceC1128020fLp;
import X.InterfaceC1128070fLu;
import X.InterfaceC1128610fMm;
import X.InterfaceC1129050fNU;
import X.InterfaceC1129060fNV;
import X.InterfaceC1129260fNp;
import X.InterfaceC1129310fNu;
import X.InterfaceC1135470fXq;
import X.InterfaceC1181330gjo;
import X.InterfaceC1977607i7;
import Y.AComparatorS78S0000000_25;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.business.login.DYLoginActivity;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.pendant.core.manager.FloatLayerScheduler;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.ALambdaS85S0210000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes19.dex */
public final class FloatLayerScheduler implements InterfaceC1128020fLp, InterfaceC1126160fIp {
    public static final FloatLayerScheduler a;
    public static Application b;
    public static InterfaceC1128070fLu c;
    public static InterfaceC1126520fJP d;
    public static final ConcurrentHashMap<String, InterfaceC1129050fNU> e;
    public static final ConcurrentHashMap<String, CopyOnWriteArraySet<InterfaceC1129050fNU>> f;
    public static final CopyOnWriteArraySet<InterfaceC1129050fNU> g;
    public static final CopyOnWriteArraySet<InterfaceC1129260fNp> h;
    public static final TransmitHandler i;
    public static final C1129020fNR j;
    public static C1128980fNN k;
    public static Integer l;

    /* renamed from: m, reason: collision with root package name */
    public static Integer f14056m;
    public static boolean n;
    public static final AtomicBoolean o;

    public static void LIZJ() {
        C1128980fNN c1128980fNN = k;
        if (c1128980fNN != null) {
            Iterator<InterfaceC1129050fNU> it = g.iterator();
            while (it.hasNext()) {
                InterfaceC1129050fNU next = it.next();
                next.LJI(c1128980fNN, new ALambdaS85S0210000_25((InterfaceC1128610fMm) c1128980fNN, next, true, 6));
            }
            g.clear();
        }
    }

    static {
        FloatLayerScheduler floatLayerScheduler = new FloatLayerScheduler();
        a = floatLayerScheduler;
        e = new ConcurrentHashMap<>();
        f = new ConcurrentHashMap<>();
        g = new CopyOnWriteArraySet<>();
        h = new CopyOnWriteArraySet<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FloatLayerScheduler_<clinit>_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        i = transmitHandler2;
        j = new C1129020fNR(transmitHandler2, AFLambdaS383S0000000_25.get$arr$(627));
        o = new AtomicBoolean(false);
        EventBusWrapper.register(floatLayerScheduler);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.Unit] */
    public static void LJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        C1102220egD.LIZJ("FloatLayerScheduler", "initAvoidOriginPendant");
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1102404Ct)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null) {
            interfaceC1103330ei0.LJIIL(ProcessLifecycleOwner.Companion.get(), new Observer() { // from class: X.0fMB
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    C1102220egD.LIZJ("FloatLayerScheduler", "on hide when douyin gold show");
                    FloatLayerScheduler floatLayerScheduler = FloatLayerScheduler.a;
                    Boolean bool = Boolean.TRUE;
                    FloatLayerScheduler.n = Intrinsics.areEqual(obj2, bool);
                    if (Intrinsics.areEqual(obj2, bool)) {
                        FloatLayerScheduler.LIZJ();
                    }
                }
            });
        }
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
    }

    public final void LJFF() {
        C1127460fKv currentScene;
        WeakReference<Activity> weakReference;
        C1127740fLN c1127740fLNLIZJ;
        boolean z = false;
        if (b == null || c == null || d == null) {
            o.set(false);
        }
        C1102220egD.LIZJ("FloatLayerScheduler", "initListener");
        InterfaceC1128070fLu interfaceC1128070fLu = c;
        if (interfaceC1128070fLu != null) {
            interfaceC1128070fLu.LIZ(this);
        }
        InterfaceC1126520fJP interfaceC1126520fJP = d;
        if (interfaceC1126520fJP != null) {
            interfaceC1126520fJP.LJFF(this);
        }
        InterfaceC1128070fLu interfaceC1128070fLu2 = c;
        if (interfaceC1128070fLu2 != null && (currentScene = interfaceC1128070fLu2.getCurrentScene()) != null && (weakReference = currentScene.LIZLLL) != null) {
            f14056m = Integer.valueOf(weakReference.hashCode());
            Application application = b;
            Intrinsics.checkNotNull(application);
            InterfaceC1126520fJP interfaceC1126520fJP2 = d;
            if (interfaceC1126520fJP2 != null) {
                c1127740fLNLIZJ = interfaceC1126520fJP2.LIZJ();
            } else {
                c1127740fLNLIZJ = null;
            }
            k = new C1128980fNN(application, weakReference, Scene.SCENE_SERVICE, currentScene, null, c1127740fLNLIZJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("curFloatContext is null ");
            if (k == null) {
                z = true;
            }
            sb.append(z);
            C1102220egD.LIZJ("FloatLayerScheduler", StringBuilderCache.release(sb));
        }
        LJ();
    }

    @Subscribe
    public final void onReplace(C1106150emY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJ();
    }

    public static void LJIIIIZZ(final InterfaceC1128610fMm interfaceC1128610fMm) {
        C1102220egD.LIZJ("FloatLayerScheduler", "triggerFloatLayerSchedule");
        try {
            C1129020fNR c1129020fNR = j;
            if (c1129020fNR != null) {
                Intrinsics.checkNotNull(c1129020fNR);
                c1129020fNR.LIZ(interfaceC1128610fMm);
            } else {
                i.post(new Runnable() { // from class: X.0fNO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1102220egD.LIZJ("FloatLayerScheduler", "not use lock");
                        FloatLayerScheduler floatLayerScheduler = FloatLayerScheduler.a;
                        FloatLayerScheduler.LJII(interfaceC1128610fMm);
                    }
                });
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.pen1.co.man.flo16", "trifllay1sch3", "java/lang/Exception", ProfileManager.VERSION);
            C1129000fNP.LJ("triggerFloatLayerSchedule", ExceptionsKt__ExceptionsKt.stackTraceToString(e2));
        }
    }

    @Override // X.InterfaceC1126160fIp
    public void onEvent(C1127740fLN event) {
        C1127460fKv currentScene;
        WeakReference<Activity> weakReference;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent ");
        sb.append(event.LIZIZ);
        C1102220egD.LIZJ("FloatLayerScheduler", StringBuilderCache.release(sb));
        InterfaceC1128070fLu interfaceC1128070fLu = c;
        if (interfaceC1128070fLu != null && (currentScene = interfaceC1128070fLu.getCurrentScene()) != null && (weakReference = currentScene.LIZLLL) != null) {
            C1128980fNN c1128980fNN = new C1128980fNN(AppContextManager.INSTANCE.getApplicationContext(), weakReference, "Trigger", currentScene, currentScene, event);
            k = c1128980fNN;
            LJIIIIZZ(c1128980fNN);
        }
    }

    public static void LJI(InterfaceC1129060fNV interfaceC1129060fNV) {
        interfaceC1129060fNV.getType();
        String strLIZ = C1129030fNS.LIZ("pendant", interfaceC1129060fNV.getName());
        ConcurrentHashMap<String, InterfaceC1129050fNU> concurrentHashMap = e;
        if (!concurrentHashMap.containsKey(strLIZ)) {
            if (interfaceC1129060fNV.LIZ() == 0) {
                SimpleFloatLayerExecutor simpleFloatLayerExecutor = new SimpleFloatLayerExecutor(interfaceC1129060fNV);
                C1129130fNc info = simpleFloatLayerExecutor.LJI;
                Intrinsics.checkNotNullParameter(info, "info");
                ((ArrayList) C1129110fNa.LIZIZ).add(info);
                concurrentHashMap.put(strLIZ, simpleFloatLayerExecutor);
                return;
            }
            C1129070fNW c1129070fNW = new C1129070fNW(interfaceC1129060fNV, i);
            C1129130fNc info2 = c1129070fNW.LIZLLL;
            Intrinsics.checkNotNullParameter(info2, "info");
            ((ArrayList) C1129110fNa.LIZIZ).add(info2);
            concurrentHashMap.put(strLIZ, c1129070fNW);
        }
    }

    @Override // X.InterfaceC1128020fLp
    public final void onActivityDestroyed(Activity activity) {
        C1127740fLN c1127740fLNLIZJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityDestroyed ");
        sb.append(activity);
        C1102220egD.LIZJ("FloatLayerScheduler", StringBuilderCache.release(sb));
        Collection<InterfaceC1129050fNU> collectionValues = e.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (InterfaceC1129050fNU interfaceC1129050fNU : collectionValues) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            WeakReference weakReference = new WeakReference(activity);
            InterfaceC1126520fJP interfaceC1126520fJP = d;
            if (interfaceC1126520fJP != null) {
                c1127740fLNLIZJ = interfaceC1126520fJP.LIZJ();
            } else {
                c1127740fLNLIZJ = null;
            }
            interfaceC1129050fNU.LJIIZILJ(activity, new C1128980fNN(applicationContext, weakReference, "ViewDestroy", null, null, c1127740fLNLIZJ));
        }
    }

    @Override // X.InterfaceC1128020fLp
    public final void onActivityResume(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Schedule_onActivityResume ");
        sb.append(activity);
        sb.append("  cur ");
        sb.append(activity.hashCode());
        sb.append("  last  ");
        sb.append(f14056m);
        C1102220egD.LIZJ("FloatLayerScheduler", StringBuilderCache.release(sb));
        Integer num = f14056m;
        if (num != null) {
            if (num.intValue() == activity.hashCode()) {
                return;
            }
        }
        l = f14056m;
        f14056m = Integer.valueOf(activity.hashCode());
    }

    @Override // X.InterfaceC1128020fLp
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityStarted ");
        sb.append(activity);
        C1102220egD.LIZJ("FloatLayerScheduler", StringBuilderCache.release(sb));
        int iHashCode = activity.hashCode();
        Integer num = l;
        if (num != null && iHashCode == num.intValue()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("activty 回退 ");
            sb2.append(activity);
            C1102220egD.LIZJ("FloatLayerScheduler", StringBuilderCache.release(sb2));
            Collection<InterfaceC1129050fNU> collectionValues = e.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (InterfaceC1129050fNU interfaceC1129050fNU : collectionValues) {
                C1128980fNN c1128980fNN = k;
                if (c1128980fNN != null) {
                    interfaceC1129050fNU.LJFF(activity, c1128980fNN);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v51, types: [T, java.lang.Boolean] */
    public static void LJII(InterfaceC1128610fMm interfaceC1128610fMm) {
        Object value;
        boolean zAreEqual;
        C1127460fKv currentScene;
        if (interfaceC1128610fMm != null) {
            if (interfaceC1128610fMm.getActivity().get() != null) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                CallResult callResult = callScope.getCallResult();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isOriginPendantShow onDouyin ");
                C1039703vE.LIZ.getClass();
                ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
                Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class));
                if (obj == null) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("inject not found: ");
                    sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class).getQualifiedName());
                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                }
                Object obj2 = null;
                if (!(obj instanceof InterfaceC1102404Ct)) {
                    obj = null;
                }
                InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
                if (interfaceC1103330ei0 != null) {
                    value = interfaceC1103330ei0.getValue();
                } else {
                    value = null;
                }
                sb.append(value);
                C1102220egD.LIZJ("FloatLayerScheduler", StringBuilderCache.release(sb));
                Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class));
                if (obj3 == null) {
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("inject not found: ");
                    sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class).getQualifiedName());
                    campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                }
                if (!(obj3 instanceof InterfaceC1102404Ct)) {
                    obj3 = null;
                }
                InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj3;
                boolean zAreEqual2 = false;
                if (interfaceC1103330ei02 != null) {
                    zAreEqual = Intrinsics.areEqual(interfaceC1103330ei02.getValue(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                n = zAreEqual;
                Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class));
                if (obj4 == null) {
                    CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("inject not found: ");
                    sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class).getQualifiedName());
                    campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb4));
                }
                if (obj4 instanceof InterfaceC1102404Ct) {
                    obj2 = obj4;
                }
                InterfaceC1103330ei0 interfaceC1103330ei03 = (InterfaceC1103330ei0) obj2;
                if (interfaceC1103330ei03 != null) {
                    zAreEqual2 = Intrinsics.areEqual(interfaceC1103330ei03.getValue(), Boolean.TRUE);
                }
                callResult.value = Boolean.valueOf(zAreEqual2);
                callScope.setHasMatched(true);
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                    LIZJ();
                    return;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.addAll(((LinkedHashMap) C1129030fNS.LIZ).values());
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    InterfaceC1129060fNV interfaceC1129060fNV = (InterfaceC1129060fNV) it.next();
                    InterfaceC1128070fLu interfaceC1128070fLu = c;
                    if (interfaceC1128070fLu != null && (currentScene = interfaceC1128070fLu.getCurrentScene()) != null) {
                        interfaceC1129060fNV.LIZIZ();
                        if (C1127470fKw.LIZ(currentScene, CollectionsKt___CollectionsKt.toList(interfaceC1129060fNV.LJFF()))) {
                            LJI(interfaceC1129060fNV);
                        }
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("ensureAllControllerAddToSet controller size ");
                    sb5.append(e.size());
                    C1102220egD.LIZJ("FloatLayerScheduler", StringBuilderCache.release(sb5));
                }
                f.clear();
                Collection<InterfaceC1129050fNU> collectionValues = e.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                for (InterfaceC1129050fNU interfaceC1129050fNU : collectionValues) {
                    C1127460fKv c1127460fKvLIZIZ = interfaceC1128610fMm.LIZIZ();
                    if (c1127460fKvLIZIZ != null) {
                        interfaceC1129050fNU.getConfig().LIZIZ();
                        if (C1127470fKw.LIZ(c1127460fKvLIZIZ, CollectionsKt___CollectionsKt.toList(interfaceC1129050fNU.getConfig().LJFF()))) {
                            ConcurrentHashMap<String, CopyOnWriteArraySet<InterfaceC1129050fNU>> concurrentHashMap2 = f;
                            interfaceC1129050fNU.getConfig().getType();
                            CopyOnWriteArraySet<InterfaceC1129050fNU> copyOnWriteArraySet = concurrentHashMap2.get("pendant");
                            if (copyOnWriteArraySet == null) {
                                copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                            }
                            copyOnWriteArraySet.add(interfaceC1129050fNU);
                            interfaceC1129050fNU.getConfig().getType();
                            concurrentHashMap2.put("pendant", copyOnWriteArraySet);
                        }
                    }
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("getMatchConfigLayer executors ");
                ConcurrentHashMap<String, CopyOnWriteArraySet<InterfaceC1129050fNU>> concurrentHashMap3 = f;
                sb6.append(concurrentHashMap3);
                C1102220egD.LIZJ("FloatLayerScheduler", StringBuilderCache.release(sb6));
                LIZIZ(interfaceC1128610fMm, concurrentHashMap3);
                return;
            }
            return;
        }
        C1102220egD.LIZJ("FloatLayerScheduler", "realTriggerFloatLayerSchedule context is null");
    }

    public static void LIZLLL(String floatType, String floatName) {
        C1128980fNN c1128980fNN;
        Intrinsics.checkNotNullParameter(floatType, "floatType");
        Intrinsics.checkNotNullParameter(floatName, "floatName");
        String strLIZ = C1129030fNS.LIZ(floatType, floatName);
        Iterator<InterfaceC1129050fNU> it = g.iterator();
        while (it.hasNext()) {
            InterfaceC1129050fNU next = it.next();
            if (Intrinsics.areEqual(next.getId(), strLIZ) && (c1128980fNN = k) != null) {
                Intrinsics.checkNotNull(c1128980fNN);
                next.LJI(c1128980fNN, new ALambdaS201S1100000_25(next, floatType, 21));
                return;
            }
        }
    }

    @Override // X.InterfaceC1128020fLp
    public final void LIZ(C1127460fKv c1127460fKv, C1127460fKv c1127460fKv2) {
        Activity activity;
        C1127740fLN c1127740fLNLIZJ;
        boolean z;
        Intrinsics.checkNotNullParameter(c1127460fKv, "new");
        WeakReference<Activity> weakReference = c1127460fKv.LIZLLL;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            InterfaceC1126520fJP interfaceC1126520fJP = d;
            if (interfaceC1126520fJP != null) {
                c1127740fLNLIZJ = interfaceC1126520fJP.LIZJ();
            } else {
                c1127740fLNLIZJ = null;
            }
            C1128980fNN c1128980fNN = new C1128980fNN(applicationContext, weakReference, Scene.SCENE_SERVICE, c1127460fKv, c1127460fKv2, c1127740fLNLIZJ);
            k = c1128980fNN;
            LJIIIIZZ(c1128980fNN);
            String str = c1127460fKv.LIZ;
            if (ArraysKt___ArraysKt.contains(C1129040fNT.LIZ, str)) {
                z = activity instanceof IMainActivity;
            } else if (ArraysKt___ArraysKt.contains(C1129040fNT.LJI, str)) {
                z = activity instanceof InterfaceC1129310fNu;
            } else if (ArraysKt___ArraysKt.contains(C1129040fNT.LJII, str)) {
                z = activity instanceof InterfaceC1135470fXq;
            } else if (ArraysKt___ArraysKt.contains(C1129040fNT.LIZIZ, str)) {
                z = activity instanceof AnonymousClass1463;
            } else if (ArraysKt___ArraysKt.contains(C1129040fNT.LIZJ, str)) {
                z = activity instanceof InterfaceC1977607i7;
            } else if (ArraysKt___ArraysKt.contains(C1129040fNT.LIZLLL, str)) {
                z = activity instanceof DYLoginActivity;
            } else if (ArraysKt___ArraysKt.contains(C1129040fNT.LJ, str)) {
                z = activity instanceof InterfaceC1003830c7W;
            } else if (!ArraysKt___ArraysKt.contains(C1129040fNT.LJFF, str)) {
                return;
            } else {
                z = activity instanceof InterfaceC1181330gjo;
            }
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1127460fKv);
                sb.append(" activity:");
                sb.append(activity.getLocalClassName());
                C1129000fNP.LJ("SceneNotMatch", StringBuilderCache.release(sb));
            }
        }
    }

    public static void LIZIZ(InterfaceC1128610fMm interfaceC1128610fMm, Map map) {
        Activity activity;
        WeakReference<Activity> weakReference;
        WeakReference<Activity> weakReference2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
            linkedHashMap.put(entry.getKey(), CollectionsKt___CollectionsKt.sortedWith((Iterable) entry.getValue(), new AComparatorS78S0000000_25(76)));
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
            while (true) {
                if (it2.hasNext()) {
                    InterfaceC1129050fNU interfaceC1129050fNU = (InterfaceC1129050fNU) it2.next();
                    if (interfaceC1129050fNU.LIZLLL(interfaceC1128610fMm)) {
                        linkedHashSet.add(interfaceC1129050fNU);
                        break;
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchVisibleEvent nextShowControllers ");
        sb.append(linkedHashSet.size());
        C1102220egD.LIZJ("FloatLayerScheduler", StringBuilderCache.release(sb));
        CopyOnWriteArraySet<InterfaceC1129050fNU> copyOnWriteArraySet = g;
        if (Intrinsics.areEqual(copyOnWriteArraySet, linkedHashSet) && Intrinsics.areEqual(interfaceC1128610fMm.getScheduleType(), "Trigger")) {
            C1102220egD.LIZJ("FloatLayerScheduler", "no layers change TYPE_BY_TRIGGER");
            return;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        Iterator<InterfaceC1129050fNU> it3 = copyOnWriteArraySet.iterator();
        while (it3.hasNext()) {
            InterfaceC1129050fNU next = it3.next();
            linkedHashSet2.add(next.getId());
            if (!linkedHashSet.contains(next)) {
                next.LJI(interfaceC1128610fMm, AFLambdaS323S0000000_25.get$arr$(588));
            }
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            InterfaceC1129050fNU interfaceC1129050fNU2 = (InterfaceC1129050fNU) it4.next();
            linkedHashSet3.add(interfaceC1129050fNU2.getId());
            if (g.contains(interfaceC1129050fNU2)) {
                C1127460fKv c1127460fKvLIZIZ = interfaceC1128610fMm.LIZIZ();
                Activity activity2 = null;
                if (c1127460fKvLIZIZ != null && (weakReference2 = c1127460fKvLIZIZ.LIZLLL) != null) {
                    activity = weakReference2.get();
                } else {
                    activity = null;
                }
                C1127460fKv c1127460fKvLIZJ = interfaceC1128610fMm.LIZJ();
                if (c1127460fKvLIZJ != null && (weakReference = c1127460fKvLIZJ.LIZLLL) != null) {
                    activity2 = weakReference.get();
                }
                if (!Intrinsics.areEqual(activity, activity2)) {
                    interfaceC1129050fNU2.LJ(interfaceC1128610fMm, true, AFLambdaS323S0000000_25.get$arr$(589));
                } else {
                    interfaceC1129050fNU2.LJ(interfaceC1128610fMm, false, AFLambdaS323S0000000_25.get$arr$(590));
                }
            } else {
                interfaceC1129050fNU2.LJ(interfaceC1128610fMm, false, AFLambdaS323S0000000_25.get$arr$(591));
            }
        }
        CopyOnWriteArraySet<InterfaceC1129050fNU> copyOnWriteArraySet2 = g;
        copyOnWriteArraySet2.clear();
        copyOnWriteArraySet2.addAll(linkedHashSet);
        Iterator<InterfaceC1129260fNp> it5 = h.iterator();
        while (it5.hasNext()) {
            it5.next().LIZ();
        }
    }
}
