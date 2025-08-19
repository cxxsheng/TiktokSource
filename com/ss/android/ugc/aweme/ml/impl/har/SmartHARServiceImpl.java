package com.ss.android.ugc.aweme.ml.impl.har;

import X.C03W1;
import X.C1255850ig0;
import X.C138P;
import X.C138Q;
import X.C138S;
import X.C138U;
import X.C138W;
import X.C138Z;
import X.C19947012uP;
import X.C19947612uV;
import X.C19948512ue;
import X.C200025138a;
import X.C200027138c;
import X.C200029138e;
import X.C200030138f;
import X.C200032138h;
import X.C200035138k;
import X.C200036138l;
import X.C200039138o;
import X.C200069139s;
import X.C20010613Bd;
import X.InterfaceC19936012sd;
import X.InterfaceC19954612vd;
import X.InterfaceC199913133s;
import X.InterfaceC200033138i;
import X.InterfaceC200037138m;
import Y.AConsumerS127S0100000_40;
import android.content.Context;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.ab.SmartHARExperiment$SmartHarModel;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.ml.impl.har.SmartHARServiceImpl;
import com.ss.android.ugc.aweme.ml.infra.MlSdkConfig;
import com.ss.android.ugc.aweme.ml.infra.PitayaConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSdkConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SmartHARServiceImpl extends SmartHARService implements InterfaceC200037138m, InterfaceC19936012sd {
    public static ConcurrentHashSet<InterfaceC199913133s> v;
    public static volatile SmartHARServiceImpl w;
    public int a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public int g;
    public boolean i;
    public boolean j;
    public SmartHARExperiment$SmartHarModel k;
    public C138P l;
    public int r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11320t;
    public final int f = 24;
    public final int h = 12;

    /* renamed from: m, reason: collision with root package name */
    public int f11319m = -999;
    public final ArrayList<InterfaceC19954612vd> n = new ArrayList<>();
    public final int o = 5;
    public final LinkedList<Integer> p = new LinkedList<>();
    public final LinkedList<Integer> q = new LinkedList<>();
    public int[] s = new int[0];
    public Pair<Integer, Integer> u = new Pair<>(0, 0);

    public static SmartHARServiceImpl LIZJ() {
        if (w == null) {
            synchronized (SmartHARServiceImpl.class) {
                if (w == null) {
                    w = new SmartHARServiceImpl();
                }
            }
        }
        return w;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService, com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public final boolean enable() {
        SmartHARExperiment$SmartHarModel smartHARExperiment$SmartHarModel = this.k;
        if (smartHARExperiment$SmartHarModel != null) {
            return smartHARExperiment$SmartHarModel.enable;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService, com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public final int getLastStatus() {
        int iLJFF = C200035138k.LIZ.LJFF();
        if (this.f11320t && LIZLLL()) {
            return this.u.getSecond().intValue();
        }
        return iLJFF;
    }

    public final boolean LIZLLL() {
        getRecentlyStatus();
        int iIntValue = this.u.getFirst().intValue();
        int iIntValue2 = this.u.getSecond().intValue();
        if (iIntValue != 1 && iIntValue != 2) {
            return false;
        }
        if (iIntValue2 == 0 || iIntValue2 == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService, com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public final Map<String, Float> getLastResult() {
        Map<String, Float> mapLJII = C200035138k.LIZ.LJII();
        if (this.f11320t && mapLJII != null && LIZLLL()) {
            String strIntStatusToName = intStatusToName(this.u.getFirst().intValue());
            String strIntStatusToName2 = intStatusToName(this.u.getSecond().intValue());
            Float f = mapLJII.get(strIntStatusToName);
            mapLJII.put(strIntStatusToName, mapLJII.get(strIntStatusToName2));
            mapLJII.put(strIntStatusToName2, f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change status,lastResult:");
            sb.append(mapLJII);
            StringBuilderCache.release(sb);
        }
        return mapLJII;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService, com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public final void checkAndInit() {
        float f;
        if (this.i) {
            return;
        }
        this.i = true;
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return;
        }
        if (!C200036138l.LIZ) {
            SmartHARExperiment$SmartHarModel smartHARExperiment$SmartHarModel = (SmartHARExperiment$SmartHarModel) ABManager.getInstance().getValueSafely(true, "smart_har_ml", 31744, SmartHARExperiment$SmartHarModel.class, null);
            C200036138l.LIZIZ = smartHARExperiment$SmartHarModel;
            if (smartHARExperiment$SmartHarModel != null) {
                if (smartHARExperiment$SmartHarModel.getSdkConfig() == null) {
                    SmartSdkConfig smartSdkConfig = new SmartSdkConfig();
                    if (!TextUtils.isEmpty(C200036138l.LIZIZ.mlSdkPackageUrl)) {
                        MlSdkConfig mlSdkConfig = new MlSdkConfig();
                        mlSdkConfig.setPackageUrl(C200036138l.LIZIZ.mlSdkPackageUrl);
                        smartSdkConfig.setMlSdkConfig(mlSdkConfig);
                    } else {
                        PitayaConfig pitayaConfig = new PitayaConfig();
                        pitayaConfig.setBusinessName(C200036138l.LIZIZ.pitayaBusinessName);
                        smartSdkConfig.setPitayaConfig(pitayaConfig);
                    }
                    C200036138l.LIZIZ.setSdkConfig(smartSdkConfig);
                }
                C200036138l.LIZIZ.setDisableMonitor(true);
            }
            C200036138l.LIZ = true;
        }
        SmartHARExperiment$SmartHarModel smartHARExperiment$SmartHarModel2 = C200036138l.LIZIZ;
        if (smartHARExperiment$SmartHarModel2 == null) {
            return;
        }
        this.k = smartHARExperiment$SmartHarModel2;
        MLCommonService.Companion.getClass();
        IMLCommonService iMLCommonService = C03W1.LIZ;
        iMLCommonService.addCommonEventListener("play_first_frame", this);
        iMLCommonService.addCommonEventListener("hot_downgrade_event", this);
        C138U c138u = C138Q.LIZ;
        c138u.LIZIZ = C200069139s.LIZ("har_android");
        SmartHARExperiment$SmartHarModel smartHARExperiment$SmartHarModel3 = this.k;
        if (smartHARExperiment$SmartHarModel3 != null) {
            f = smartHARExperiment$SmartHarModel3.reportTrackRate;
        } else {
            f = 0.0f;
        }
        c138u.LIZJ = f;
        this.l = new C138P(smartHARExperiment$SmartHarModel2);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService, com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public final int getRecentlyStatus() {
        synchronized (this.p) {
            if (Intrinsics.areEqual(this.p, this.q)) {
                return this.r;
            }
            int i = 0;
            if (this.s.length == 0) {
                int i2 = this.o;
                int[] iArr = new int[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    iArr[i3] = 0;
                }
                this.s = iArr;
            }
            Iterator<Integer> it = this.p.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Integer next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                int iIntValue = next.intValue();
                if (iIntValue < this.o) {
                    int[] iArr2 = this.s;
                    int i4 = iArr2[iIntValue] + 1;
                    iArr2[iIntValue] = i4;
                    if (i4 >= i) {
                        this.r = iIntValue;
                        i = i4;
                    }
                }
            }
            ArraysKt___ArraysJvmKt.fill$default(this.s, 0, 0, 0, 6, (Object) null);
            this.q.clear();
            this.q.addAll(this.p);
            if (this.f11320t) {
                this.u = new Pair<>(Integer.valueOf(C200035138k.LIZ.LJFF()), Integer.valueOf(this.r));
            }
            return this.r;
        }
    }

    public final void LIZIZ() throws JSONException {
        int i;
        if (this.j) {
            return;
        }
        this.j = true;
        C138P c138p = this.l;
        SmartHARExperiment$SmartHarModel smartHARExperiment$SmartHarModel = this.k;
        if (enable() && c138p != null && smartHARExperiment$SmartHarModel != null) {
            SmartHARService.Companion.getClass();
            C200039138o.LIZ = SmartHARService.debug;
            C200027138c.LIZ = true;
            C200030138f.LIZ = C1255850ig0.LIZ;
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(83), 61));
            C200032138h c200032138h = new C200032138h();
            c200032138h.LIZ = smartHARExperiment$SmartHarModel.pitayaBusinessName;
            c200032138h.LIZJ = smartHARExperiment$SmartHarModel.optSensorRegister;
            c200032138h.LIZIZ = smartHARExperiment$SmartHarModel.runContinuesGapMs;
            c200032138h.LIZLLL = smartHARExperiment$SmartHarModel.optSensorDataThread;
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            C138U c138u = C138Q.LIZ;
            if (c138u.LIZIZ) {
                c138u.LIZLLL.LIZ = System.currentTimeMillis();
            }
            C138Z c138z = C200035138k.LIZ;
            c138z.getClass();
            if (C200039138o.LIZ) {
                Objects.toString(c200032138h);
                Objects.toString(c138p);
            }
            if (c138z.LJIILL) {
                i = c138z.LJIILLIIL;
            } else {
                try {
                    if (C200039138o.LIZ) {
                        System.currentTimeMillis();
                    }
                    c138z.LJIILL = true;
                    c138z.LJ = c200032138h;
                    c138z.LIZLLL = c138p;
                    C200025138a c200025138a = new C200025138a();
                    c138z.LJIILJJIL = c200025138a;
                    int iLIZJ = c200025138a.LIZJ(applicationContext);
                    C200025138a c200025138a2 = c138z.LJIILJJIL;
                    if (c200025138a2.b && c200025138a2.c == 0) {
                        if (C200039138o.LIZ) {
                            System.currentTimeMillis();
                        }
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "HARService_init_uiHandler");
                        c138z.LJIIJJI = transmitHandler;
                        HandlerThread handlerThreadObtainReuseHandlerThreadForASM = HandlerHub.obtainReuseHandlerThreadForASM("har-service", 1);
                        c138z.LJIIL = handlerThreadObtainReuseHandlerThreadForASM;
                        ThreadMethodProxy.start(handlerThreadObtainReuseHandlerThreadForASM);
                        TransmitHandler transmitHandler2 = new TransmitHandler(c138z.LJIIL.getLooper());
                        QmiHandler.setName2(transmitHandler2, "HARService_init_workHandler");
                        c138z.LJIILIIL = transmitHandler2;
                        if (C200039138o.LIZ) {
                            System.currentTimeMillis();
                        }
                        c138z.LJIILJJIL.k = c138z.LJIJI;
                        c138z.LJ.getClass();
                        C200025138a c200025138a3 = c138z.LJIILJJIL;
                        c200025138a3.getClass();
                        c200025138a3.z = c138z.LJ.LIZLLL;
                        if (C200039138o.LIZ) {
                            System.currentTimeMillis();
                        }
                        c138z.LIZLLL.init(applicationContext);
                        if (C200039138o.LIZ) {
                            System.currentTimeMillis();
                        }
                        c138z.LJIILLIIL = 0;
                    } else {
                        c138z.LJIILLIIL = iLIZJ;
                    }
                    if (C200039138o.LIZ) {
                        System.currentTimeMillis();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.har2.se.har8", "in", "java/lang/Throwable", ProfileManager.VERSION);
                    c138z.LJIILLIIL = -4;
                    try {
                        c138z.LJIILJJIL();
                        synchronized (c138z.LJFF) {
                            c138z.LJFF.clear();
                            TransmitHandler transmitHandler3 = c138z.LJIILIIL;
                            if (transmitHandler3 != null) {
                                QmiHandler.removeCallbacksAndMessages2(transmitHandler3, null);
                                c138z.LJIILIIL = null;
                            }
                            TransmitHandler transmitHandler4 = c138z.LJIIJJI;
                            if (transmitHandler4 != null) {
                                QmiHandler.removeCallbacksAndMessages2(transmitHandler4, null);
                                c138z.LJIIJJI = null;
                            }
                            C200025138a c200025138a4 = c138z.LJIILJJIL;
                            if (c200025138a4 != null) {
                                c200025138a4.LJIIIIZZ();
                                c138z.LJIILJJIL = null;
                            }
                            InterfaceC200033138i interfaceC200033138i = c138z.LIZLLL;
                            if (interfaceC200033138i != null) {
                                interfaceC200033138i.unInit();
                                c138z.LIZLLL = null;
                            }
                            HandlerThread handlerThread = c138z.LJIIL;
                            if (handlerThread != null) {
                                handlerThread.quitSafely();
                                c138z.LJIIL = null;
                            }
                            c138z.LJ = null;
                            c138z.LJIILL = false;
                            c138z.LJIILLIIL = -999;
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.har2.se.har8", "unin", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                i = c138z.LJIILLIIL;
            }
            this.f11319m = i;
            C138U c138u2 = C138Q.LIZ;
            if (c138u2.LIZIZ) {
                c138u2.LIZLLL.LIZIZ = System.currentTimeMillis();
                int i2 = (int) (-1);
                c138u2.LJ = i2;
                c138u2.LJFF = i2;
                c138u2.LJI = i;
                if (Random.Default.nextFloat() < C200069139s.LIZJ) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(Scene.SCENE_SERVICE, c138u2.LIZ);
                        jSONObject.put("sdk_duration", Float.valueOf(c138u2.LIZLLL.LIZ()));
                        jSONObject.put("download_cost", c138u2.LJ);
                        jSONObject.put("model_cost", c138u2.LJFF);
                        jSONObject.put("sdk_success", c138u2.LJI);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.har2.dat28", "chandrinmod", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_scene_init", jSONObject, "com.ss.android.ugc.aweme.ml.impl.har.DataTracker", "com.ss.android.ugc.aweme.ml.impl.har.DataTracker", "checkAndReportInitMonitorData", "()V", "0");
                }
            }
            C200035138k.LIZ.LIZ(this);
            this.f11320t = smartHARExperiment$SmartHarModel.useSmooth;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkAndInitHarService initRetCode:");
            sb.append(this.f11319m);
            StringBuilderCache.release(sb);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService
    public final String intStatusToName(int i) {
        return intStringStatusToName(String.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService
    public final String intStringStatusToName(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        String strLIZJ = C200027138c.LIZJ(status);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "intStringStatusToName(...)");
        return strLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService
    public final void removeSensorChangedListener(InterfaceC199913133s listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConcurrentHashSet<InterfaceC199913133s> concurrentHashSet = v;
        if (concurrentHashSet != null) {
            concurrentHashSet.remove(listener);
        }
    }

    public final void LJ(int i) {
        synchronized (this.p) {
            this.p.addLast(Integer.valueOf(i));
            if (this.p.size() > this.o) {
                this.p.removeFirst();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService, com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public final void addPredictListener(InterfaceC19954612vd interfaceC19954612vd) {
        if (interfaceC19954612vd != null) {
            synchronized (this.n) {
                if (!this.n.contains(interfaceC19954612vd)) {
                    this.n.add(interfaceC19954612vd);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService, com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public final void addSensorChangedListener(InterfaceC199913133s listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (v == null) {
            v = new ConcurrentHashSet<>();
        }
        ConcurrentHashSet<InterfaceC199913133s> concurrentHashSet = v;
        if (concurrentHashSet != null) {
            concurrentHashSet.add(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService, com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public final void removePredictListener(InterfaceC19954612vd interfaceC19954612vd) {
        if (interfaceC19954612vd != null) {
            synchronized (this.n) {
                if (this.n.contains(interfaceC19954612vd)) {
                    this.n.remove(interfaceC19954612vd);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService, com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public final int getLastStatusForSubTask(int i) {
        C138Z c138z = C200035138k.LIZ;
        c138z.getClass();
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService.getLastStatus subTask result:");
            sb.append(c138z.LJII);
            sb.append(" ,");
            sb.append(c138z.LJIIIIZZ);
            StringBuilderCache.release(sb);
        }
        if (i == 0) {
            C138W c138w = c138z.LJII;
            if (c138w != null) {
                return c138w.LIZ;
            }
            return 0;
        }
        C138S c138s = c138z.LJIIIIZZ;
        if (c138s != null) {
            return c138s.LIZ;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService, com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public final boolean triggerSmartHarPredict(String str) {
        boolean z;
        int i;
        final SmartHARExperiment$SmartHarModel smartHARExperiment$SmartHarModel = this.k;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerSmartHarPredict enable:");
        if (smartHARExperiment$SmartHarModel != null) {
            z = smartHARExperiment$SmartHarModel.enable;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" aid:");
        sb.append(str);
        sb.append(" envNotReadyTimes:");
        sb.append(this.e);
        sb.append(" runFailTimes:");
        sb.append(this.g);
        sb.append(" skipTimes:");
        sb.append(this.a);
        sb.append(" skipFeedCount:");
        sb.append(this.d);
        sb.append(" isRunning:");
        sb.append(this.b);
        sb.append(" gap:");
        sb.append(System.currentTimeMillis() - this.c);
        StringBuilderCache.release(sb);
        if (!enable() || smartHARExperiment$SmartHarModel == null || str == null || this.e >= this.f || this.g >= this.h || AppMonitor.INSTANCE.isAppBackground()) {
            return false;
        }
        int i2 = smartHARExperiment$SmartHarModel.skipCount;
        if (i2 > 0 && (i = this.a) < i2) {
            this.a = i + 1;
            return false;
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = smartHARExperiment$SmartHarModel.runDelay;
        if (Intrinsics.areEqual(str, "la_walk_guide")) {
            longRef.element += Random.Default.nextLong(0L, 5000L);
        }
        if (smartHARExperiment$SmartHarModel.runTimeGap > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.c < smartHARExperiment$SmartHarModel.runTimeGap) {
                return false;
            }
            this.c = jCurrentTimeMillis + longRef.element;
        }
        int i3 = smartHARExperiment$SmartHarModel.runFeedGap;
        if (i3 > 0) {
            int i4 = this.d;
            if (i4 < i3) {
                this.d = i4 + 1;
                return false;
            }
            this.d = 0;
        }
        if (C19947012uP.LIZIZ(smartHARExperiment$SmartHarModel)) {
            return false;
        }
        if (smartHARExperiment$SmartHarModel.runMode == 0) {
            C138Z c138z = C200035138k.LIZ;
            c138z.getClass();
            if (C200039138o.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("HARService.isPredicting:");
                sb2.append(c138z.LIZ);
                sb2.append(" oncePredicting:");
                sb2.append(c138z.LIZJ);
                StringBuilderCache.release(sb2);
            }
            if (c138z.LIZ || c138z.LIZJ) {
                return true;
            }
        }
        if (this.b) {
            return true;
        }
        this.b = true;
        C20010613Bd.LIZJ(longRef.element, new Runnable() { // from class: X.138b
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IComplianceBusinessService iComplianceBusinessServiceLIZ;
                Boolean boolValueOf;
                SmartService smartService;
                boolean zLJIILIIL;
                try {
                    if (AppMonitor.INSTANCE.isAppBackground()) {
                        SmartHARServiceImpl smartHARServiceImpl = this.a;
                        if (smartHARServiceImpl.f11320t) {
                            smartHARServiceImpl.q.clear();
                            this.a.p.clear();
                            this.a.r = 0;
                        }
                    } else if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && ((iComplianceBusinessServiceLIZ = ComplianceBusinessServiceImpl.LIZ()) == null || !iComplianceBusinessServiceLIZ.isGuestMode())) {
                        this.a.LIZIZ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("triggerSmartHarPredict real in task and envReady:");
                        C138P c138p = this.a.l;
                        if (c138p != null) {
                            boolValueOf = Boolean.valueOf(c138p.isReady());
                        } else {
                            boolValueOf = null;
                        }
                        sb3.append(boolValueOf);
                        sb3.append('!');
                        StringBuilderCache.release(sb3);
                        C138P c138p2 = this.a.l;
                        if (c138p2 != null && c138p2.isReady()) {
                            C138U c138u = C138Q.LIZ;
                            if (c138u.LIZIZ) {
                                c138u.LJII.LIZ = System.currentTimeMillis();
                                c138u.LJIIIIZZ.LIZ = c138u.LJII.LIZ;
                            }
                            int i5 = smartHARExperiment$SmartHarModel.runMode;
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        zLJIILIIL = false;
                                    } else {
                                        zLJIILIIL = C200035138k.LIZ.LJIIJJI();
                                    }
                                } else {
                                    zLJIILIIL = C200035138k.LIZ.LJIIL();
                                }
                            } else {
                                zLJIILIIL = C200035138k.LIZ.LJIILIIL();
                            }
                            if (c138u.LIZIZ) {
                                c138u.LJIIIIZZ.LIZIZ = System.currentTimeMillis();
                            }
                            if (zLJIILIIL) {
                                this.a.g = 0;
                            } else {
                                this.a.g++;
                                c138u.LIZ(C200035138k.LIZ.LJIIZILJ, -2, null);
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("triggerSmartHarPredict run delay:");
                            sb4.append(longRef.element);
                            sb4.append(" success:");
                            sb4.append(zLJIILIIL);
                            sb4.append('!');
                            StringBuilderCache.release(sb4);
                        } else {
                            SmartHARServiceImpl smartHARServiceImpl2 = this.a;
                            smartHARServiceImpl2.e++;
                            C138P c138p3 = smartHARServiceImpl2.l;
                            if (c138p3 != null && (smartService = c138p3.LIZJ) != null && smartService.enable()) {
                                smartService.LJIIIZ();
                            }
                        }
                    }
                } finally {
                    this.a.b = false;
                }
            }
        });
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService, com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public final int getLastRangeMostStatus(int i, boolean z) {
        return C200035138k.LIZ.LJI(i, z);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService, com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public final List<Integer> getLastRangeStatus(int i, boolean z) {
        ArrayList arrayList;
        List<C138W> listLJIIIIZZ = C200035138k.LIZ.LJIIIIZZ(i, z);
        if (listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty()) {
            arrayList = new ArrayList();
            int size = listLJIIIIZZ.size();
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                arrayList.add(Integer.valueOf(listLJIIIIZZ.get(i2).LIZ));
                if (i2 < size - 1) {
                    i2++;
                }
            }
        } else {
            arrayList = null;
        }
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService.getLastRangeStatus out:");
            sb.append(arrayList);
            StringBuilderCache.release(sb);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartHARService, com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public final ArrayList<float[]> getLastSensorValue(String sensor, int i) {
        float[][] fArr;
        Intrinsics.checkNotNullParameter(sensor, "sensor");
        C200025138a c200025138a = C200035138k.LIZ.LJIILJJIL;
        if (c200025138a != null) {
            C200029138e c200029138e = c200025138a.x;
            c200029138e.getClass();
            if (TextUtils.equals("accelerometer", sensor)) {
                fArr = c200029138e.LIZIZ;
            } else if (TextUtils.equals("gyroscope", sensor)) {
                fArr = c200029138e.LIZJ;
            } else if (TextUtils.equals("linear_acceleration", sensor)) {
                fArr = c200029138e.LIZLLL;
            } else {
                fArr = null;
            }
            if (i > 0 && fArr != null && fArr.length >= i) {
                c200029138e.LIZ.readLock().lock();
                try {
                    ArrayList<float[]> arrayList = new ArrayList<>();
                    int length = fArr.length;
                    for (int i2 = length - i; i2 < length; i2++) {
                        arrayList.add(fArr[i2]);
                    }
                    return arrayList;
                } finally {
                    c200029138e.LIZ.readLock().unlock();
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String aid;
        String nickname;
        Aweme awemeLIZ;
        User author;
        Aweme awemeLIZ2;
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent type:");
        sb.append(type);
        sb.append(" aweme:");
        String aid2 = null;
        if (c19948512ue != null && (awemeLIZ2 = C19947612uV.LIZ(c19948512ue)) != null) {
            aid = awemeLIZ2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        if (c19948512ue != null && (awemeLIZ = C19947612uV.LIZ(c19948512ue)) != null && (author = awemeLIZ.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(type, "play_first_frame")) {
            if (c19948512ue != null) {
                Aweme awemeLIZ3 = C19947612uV.LIZ(c19948512ue);
                if (awemeLIZ3 != null) {
                    aid2 = awemeLIZ3.getAid();
                }
                triggerSmartHarPredict(aid2);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(type, "hot_downgrade_event")) {
            return;
        }
        boolean z = C19947012uP.LIZ;
        if (!C19947012uP.LIZIZ(this.k)) {
            return;
        }
        C200035138k.LIZ.LJIILJJIL();
    }

    @Override // X.InterfaceC200037138m
    public final void LIZ(int i, Map map, boolean z) throws JSONException {
        int iLIZIZ;
        ArrayList arrayList;
        if (z) {
            iLIZIZ = C200027138c.LIZIZ(C200027138c.LIZ(map));
            LJ(iLIZIZ);
            C138Q.LIZ.LIZ(i, iLIZIZ, map);
        } else {
            C138Q.LIZ.LIZ(i, -2, map);
            iLIZIZ = 0;
        }
        if (!this.n.isEmpty()) {
            synchronized (this.n) {
                arrayList = new ArrayList(this.n);
            }
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                ((InterfaceC19954612vd) next).LIZ(iLIZIZ, map, z);
            }
        }
    }
}
