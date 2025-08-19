package com.ss.android.ugc.aweme.ml.impl.ohr;

import X.AnonymousClass1394;
import X.AnonymousClass1397;
import X.C03W1;
import X.C134E;
import X.C135K;
import X.C135M;
import X.C139A;
import X.C139D;
import X.C139I;
import X.C139N;
import X.C139P;
import X.C139R;
import X.C139T;
import X.C139U;
import X.C139W;
import X.C139Z;
import X.C1868100ybV;
import X.C19908012o7;
import X.C200051139a;
import X.C200052139b;
import X.C200054139d;
import X.C200057139g;
import X.C200059139i;
import X.C200060139j;
import X.C200069139s;
import X.C20010613Bd;
import X.C20011013Bh;
import X.C959780ayT;
import X.C962240b2R;
import X.C962250b2S;
import X.InterfaceC1178570gfM;
import X.InterfaceC200014137p;
import X.InterfaceC200055139e;
import X.InterfaceC200056139f;
import X.InterfaceC200058139h;
import X.InterfaceC200061139k;
import X.InterfaceC200064139n;
import X.InterfaceC200067139q;
import X.InterfaceC200068139r;
import X.InterfaceC595170NFw;
import android.app.Application;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.ml.ab.OHRHistoryRecordExperiment$OHRHistoryRecordModel;
import com.ss.android.ugc.aweme.ml.ab.SmartOHRExperiment$SmartOhrModel;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import com.ss.android.ugc.aweme.ml.infra.MlSdkConfig;
import com.ss.android.ugc.aweme.ml.infra.PitayaConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSdkConfig;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.aiservice.ohr.OHRMode;
import com.ss.ugc.clientai.aiservice.ohr.OHRService$notifyPredictResult$1;
import com.ss.ugc.clientai.aiservice.ohr.Orientation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SmartOHRServiceImpl implements SmartOHRService, InterfaceC1178570gfM {
    public static ConcurrentHashSet<C139A> LJIIL;
    public static volatile SmartOHRServiceImpl LJIILIIL;
    public volatile boolean LIZIZ;
    public int LIZJ;
    public InterfaceC595170NFw LIZLLL;
    public C962250b2S LJI;
    public C962250b2S LJII;
    public boolean LJIIIIZZ;
    public final C139T LIZ = new C139T();
    public final ConcurrentHashSet<InterfaceC200014137p> LJ = new ConcurrentHashSet<>();
    public final ConcurrentHashSet<InterfaceC200067139q> LJFF = new ConcurrentHashSet<>();
    public final Map<InterfaceC200061139k, C200052139b> LJIIIZ = new LinkedHashMap();
    public final C139N LJIIJ = new C139N(this);
    public final C135M LJIIJJI = new C135M(this);

    public static SmartOHRServiceImpl LJIIJJI() {
        if (LJIILIIL == null) {
            synchronized (SmartOHRServiceImpl.class) {
                if (LJIILIIL == null) {
                    LJIILIIL = new SmartOHRServiceImpl();
                }
            }
        }
        return LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartOHRService
    public final InterfaceC595170NFw getRecentlyUsedHand() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartOHRService
    public final ConcurrentLinkedDeque<Pair<String, Pair<Float, Float>>> LJIIIZ() {
        return this.LJIIJ.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartOHRService
    public final C962250b2S LIZ() {
        C962240b2R c962240b2R = this.LIZ.LJII;
        if (c962240b2R == null) {
            return null;
        }
        return new C962250b2S(c962240b2R);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartOHRService
    public final C959780ayT LJIIJ() {
        Object obj;
        C19908012o7 c19908012o7;
        Map<String, Object> map;
        C962240b2R c962240b2R = this.LIZ.LJII;
        if (c962240b2R != null && (map = c962240b2R.LIZ) != null) {
            obj = ((LinkedHashMap) map).get("slide_speed");
        } else {
            obj = null;
        }
        if (!(obj instanceof C19908012o7) || (c19908012o7 = (C19908012o7) obj) == null) {
            return null;
        }
        return new C959780ayT(c19908012o7.LIZJ, c19908012o7.LIZ, c19908012o7.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartOHRService
    public final C1868100ybV LJ() {
        RectF rectF;
        C139T c139t = this.LIZ;
        if (c139t.LIZIZ) {
            C139W c139w = c139t.LJ;
            int i = c139w.LIZJ;
            if (i == 1 || i == 2) {
                RectF rectF2 = c139w.LIZ[i - 1];
                LinkedList<RectF> linkedList = c139w.LIZIZ[i - 1];
                synchronized (linkedList) {
                    RectF rectF3 = new RectF(linkedList.getFirst());
                    RectF rectF4 = new RectF(linkedList.getFirst());
                    RectF rectF5 = new RectF(linkedList.getFirst());
                    Iterator<RectF> it = linkedList.iterator();
                    while (it.hasNext()) {
                        C139W.LIZIZ(rectF3, rectF4, rectF5, it.next());
                    }
                    rectF2.set(rectF3);
                    float f = rectF3.left;
                    float f2 = rectF4.left;
                    if (f - f2 < f2 - rectF5.left) {
                        rectF2.left = f2;
                    }
                    float f3 = rectF3.top;
                    float f4 = rectF4.top;
                    if (f3 - f4 < f4 - rectF5.top) {
                        rectF2.top = f4;
                    }
                    float f5 = rectF3.right;
                    float f6 = rectF4.right;
                    if (f5 - f6 > f6 - rectF5.right) {
                        rectF2.right = f6;
                    }
                    float f7 = rectF3.bottom;
                    float f8 = rectF4.bottom;
                    if (f7 - f8 > f8 - rectF5.bottom) {
                        rectF2.bottom = f8;
                    }
                }
                if (C20011013Bh.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("touch areas updated: hand=");
                    sb.append(c139w.LIZJ);
                    sb.append(", area=");
                    sb.append(rectF2);
                    C20011013Bh.LIZ("ml#core", StringBuilderCache.release(sb));
                }
            }
            C139W c139w2 = c139t.LJ;
            int i2 = c139w2.LIZJ;
            if ((i2 == 1 || i2 == 2) && (rectF = c139w2.LIZ[i2 - 1]) != null) {
                C200059139i c200059139i = new C200059139i(i2, rectF);
                return new C1868100ybV(c200059139i.LIZ, c200059139i.LIZIZ);
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [X.139l] */
    @Override // X.InterfaceC1178570gfM
    public final void checkAndInit() throws JSONException {
        TouchFeatureListConfig touchFeatureListConfig;
        C139P c139r;
        DisplayMetrics displayMetrics;
        Object systemService;
        if (this.LIZIZ) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!C200060139j.LIZ) {
            SmartOHRExperiment$SmartOhrModel smartOHRExperiment$SmartOhrModel = (SmartOHRExperiment$SmartOhrModel) ABManager.getInstance().getValueSafely(true, "smart_ohr_service", 31744, SmartOHRExperiment$SmartOhrModel.class, null);
            C200060139j.LIZIZ = smartOHRExperiment$SmartOhrModel;
            if (smartOHRExperiment$SmartOhrModel != null) {
                if (smartOHRExperiment$SmartOhrModel.getSdkConfig() == null) {
                    SmartSdkConfig smartSdkConfig = new SmartSdkConfig();
                    int i = C200060139j.LIZIZ.engine;
                    if (i == 1) {
                        MlSdkConfig mlSdkConfig = new MlSdkConfig();
                        mlSdkConfig.setPackageUrl(C200060139j.LIZIZ.model);
                        smartSdkConfig.setMlSdkConfig(mlSdkConfig);
                    } else if (i == 2) {
                        PitayaConfig pitayaConfig = new PitayaConfig();
                        pitayaConfig.setBusinessName(C200060139j.LIZIZ.model);
                        smartSdkConfig.setPitayaConfig(pitayaConfig);
                    }
                    C200060139j.LIZIZ.setSdkConfig(smartSdkConfig);
                }
                SmartOHRExperiment$SmartOhrModel smartOHRExperiment$SmartOhrModel2 = C200060139j.LIZIZ;
                C200060139j.LIZJ = smartOHRExperiment$SmartOhrModel2.minInterval;
                smartOHRExperiment$SmartOhrModel2.setDisableMonitor(true);
            }
            C200060139j.LIZ = true;
        }
        SmartOHRExperiment$SmartOhrModel smartOHRExperiment$SmartOhrModel3 = C200060139j.LIZIZ;
        if (smartOHRExperiment$SmartOhrModel3 == null || !smartOHRExperiment$SmartOhrModel3.enabled) {
            return;
        }
        this.LIZJ = smartOHRExperiment$SmartOhrModel3.taskMode;
        C139D.LIZ = C200069139s.LIZ("ohr_android");
        C139D.LIZIZ = smartOHRExperiment$SmartOhrModel3.reportSampleRate;
        final AnonymousClass1394 anonymousClass1394 = new AnonymousClass1394(smartOHRExperiment$SmartOhrModel3);
        C139Z c139z = new C139Z(new InterfaceC200064139n() { // from class: X.139l
            @Override // X.InterfaceC200064139n
            public final AnonymousClass1394 createEngine() {
                return anonymousClass1394;
            }
        });
        if (C139D.LIZ) {
            c139z.LIZ = new InterfaceC200068139r() { // from class: X.139H
                @Override // X.InterfaceC200068139r
                public final void LIZ(long j, long j2, long j3) {
                    C139G c139g;
                    if (C139D.LIZ) {
                        C139G c139g2 = new C139G();
                        C139D.LIZLLL = c139g2;
                        c139g2.LIZ = j;
                        c139g2.LIZIZ = j2;
                    }
                    if (C139D.LIZ && (c139g = C139D.LIZLLL) != null) {
                        c139g.LIZJ = j3;
                    }
                }
            };
        }
        if (this.LIZJ == 2) {
            OHRMode oHRMode = OHRMode.MULTI_TASK;
            Intrinsics.checkNotNullParameter(oHRMode, "<set-?>");
            c139z.LIZLLL = oHRMode;
        }
        c139z.LIZJ = smartOHRExperiment$SmartOhrModel3.sampleCount;
        c139z.LIZIZ = smartOHRExperiment$SmartOhrModel3.minInterval;
        c139z.LJ = smartOHRExperiment$SmartOhrModel3.horizontalThreshold;
        final C139T c139t = this.LIZ;
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        c139t.getClass();
        if (!c139t.LIZIZ) {
            c139t.LJFF = c139z;
            AnonymousClass1394 anonymousClass1394CreateEngine = c139z.LJFF.createEngine();
            c139t.LIZ = anonymousClass1394CreateEngine;
            if (anonymousClass1394CreateEngine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ohrEngine");
            }
            anonymousClass1394CreateEngine.LIZIZ = new C139I() { // from class: X.139M
                @Override // X.C139I
                public final void LIZ(C139E result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    int i2 = 0;
                    if (result.LIZ == 0) {
                        C139P c139p = c139t.LJI;
                        if (c139p == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ioAdapter");
                        }
                        c139p.getClass();
                        C962240b2R c962240b2RLIZJ = c139p.LIZJ(result);
                        if (c962240b2RLIZJ != null) {
                            C19908012o7 c19908012o7 = c139p.LJII;
                            if (c19908012o7 != null) {
                                c962240b2RLIZJ.LIZ.put("slide_speed", c19908012o7);
                            }
                            float f = c139p.LJIIJJI;
                            if (f > 1.0E-4f) {
                                c962240b2RLIZJ.LIZ.put("finger_size", Float.valueOf(f));
                            }
                            float f2 = c139p.LJIIL;
                            if (f2 > 1.0E-4f) {
                                c962240b2RLIZJ.LIZ.put("pressure", Float.valueOf(f2));
                            }
                            float f3 = c139p.LJIILIIL;
                            if (f3 > 1.0E-4f) {
                                c962240b2RLIZJ.LIZ.put("touch_major", Float.valueOf(f3));
                            }
                            float f4 = c139p.LJIILJJIL;
                            if (f4 > 1.0E-4f) {
                                c962240b2RLIZJ.LIZ.put("touch_minor", Float.valueOf(f4));
                            }
                            C139T c139t2 = c139t;
                            c139t2.getClass();
                            float f5 = c962240b2RLIZJ.LIZIZ;
                            float f6 = c962240b2RLIZJ.LIZJ;
                            if (f5 > f6) {
                                i2 = 1;
                            } else if (f6 > f5) {
                                i2 = 2;
                            }
                            C139W c139w = c139t2.LJ;
                            C139P ioAdapter = c139t2.LJI;
                            if (ioAdapter == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("ioAdapter");
                            }
                            c139w.getClass();
                            Intrinsics.checkNotNullParameter(ioAdapter, "ioAdapter");
                            if (i2 == 1 || i2 == 2) {
                                c139w.LIZJ = i2;
                                LinkedList<RectF> linkedList = c139w.LIZIZ[i2 - 1];
                                synchronized (linkedList) {
                                    linkedList.offerLast(C139W.LIZ(ioAdapter));
                                    if (linkedList.size() > 15) {
                                        linkedList.removeFirst();
                                    }
                                }
                            }
                            c139t2.LJII = c962240b2RLIZJ;
                            c139t2.LIZJ.post(new OHRService$notifyPredictResult$1(c139t2, c962240b2RLIZJ));
                        }
                    }
                }
            };
            int i2 = C200051139a.LIZ[c139z.LIZLLL.ordinal()];
            final int i3 = 9;
            if (i2 != 1) {
                if (i2 != 2) {
                    C139Z c139z2 = c139t.LJFF;
                    if (c139z2 != null) {
                        i3 = c139z2.LIZJ;
                    }
                    c139r = new C139R(i3);
                } else {
                    C139Z c139z3 = c139t.LJFF;
                    if (c139z3 != null) {
                        i3 = c139z3.LIZJ;
                    }
                    c139r = new C139P(i3) { // from class: X.139S
                        @Override // X.C139P
                        public final int LJI() {
                            return this.LJIILLIIL * 13;
                        }

                        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
                        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
                        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
                        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
                        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
                         */
                        @Override // X.C139P
                        public final C962240b2R LIZJ(C139E result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Iterator it = ((ArrayList) result.LIZJ).iterator();
                            float f = 0.0f;
                            float f2 = 0.0f;
                            float f3 = 0.0f;
                            float f4 = 0.0f;
                            while (it.hasNext()) {
                                C139F c139f = (C139F) it.next();
                                String str = c139f.LIZIZ;
                                switch (str.hashCode()) {
                                    case 99755:
                                        if (!str.equals("dry")) {
                                            break;
                                        } else {
                                            f3 = c139f.LIZJ;
                                            break;
                                        }
                                    case 117606:
                                        if (!str.equals("wet")) {
                                            break;
                                        } else {
                                            f4 = c139f.LIZJ;
                                            break;
                                        }
                                    case 3317767:
                                        if (!str.equals("left")) {
                                            break;
                                        } else {
                                            f = c139f.LIZJ;
                                            break;
                                        }
                                    case 108511772:
                                        if (!str.equals("right")) {
                                            break;
                                        } else {
                                            f2 = c139f.LIZJ;
                                            break;
                                        }
                                }
                            }
                            if (f + f2 + f3 + f4 < 1.0E-4f) {
                                return null;
                            }
                            return new C962240b2R(f, f2, f3, f4);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:12:0x002f A[PHI: r13 r16 r19
                          0x002f: PHI (r13v18 int) = (r13v12 int), (r13v19 int) binds: [B:29:0x0065, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]
                          0x002f: PHI (r16v16 int) = (r16v10 int), (r16v17 int) binds: [B:29:0x0065, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]
                          0x002f: PHI (r19v14 int) = (r19v8 int), (r19v15 int) binds: [B:29:0x0065, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
                        /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[PHI: r9 r13 r14 r16 r17 r19
                          0x003f: PHI (r9v12 float) = (r9v9 float), (r9v13 float) binds: [B:33:0x006d, B:16:0x003b] A[DONT_GENERATE, DONT_INLINE]
                          0x003f: PHI (r13v17 int) = (r13v14 int), (r13v18 int) binds: [B:33:0x006d, B:16:0x003b] A[DONT_GENERATE, DONT_INLINE]
                          0x003f: PHI (r14v10 float) = (r14v7 float), (r14v11 float) binds: [B:33:0x006d, B:16:0x003b] A[DONT_GENERATE, DONT_INLINE]
                          0x003f: PHI (r16v15 int) = (r16v12 int), (r16v16 int) binds: [B:33:0x006d, B:16:0x003b] A[DONT_GENERATE, DONT_INLINE]
                          0x003f: PHI (r17v8 float) = (r17v5 float), (r17v9 float) binds: [B:33:0x006d, B:16:0x003b] A[DONT_GENERATE, DONT_INLINE]
                          0x003f: PHI (r19v13 int) = (r19v10 int), (r19v14 int) binds: [B:33:0x006d, B:16:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
                        /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
                        /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
                        /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
                        /* JADX WARN: Removed duplicated region for block: B:43:0x008a A[PHI: r13 r16 r19
                          0x008a: PHI (r13v8 int) = (r13v2 int), (r13v9 int) binds: [B:60:0x00be, B:42:0x0086] A[DONT_GENERATE, DONT_INLINE]
                          0x008a: PHI (r16v7 int) = (r16v1 int), (r16v8 int) binds: [B:60:0x00be, B:42:0x0086] A[DONT_GENERATE, DONT_INLINE]
                          0x008a: PHI (r19v6 int) = (r19v0 int), (r19v7 int) binds: [B:60:0x00be, B:42:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:45:0x0090  */
                        /* JADX WARN: Removed duplicated region for block: B:48:0x009a A[PHI: r9 r13 r14 r16 r17 r19
                          0x009a: PHI (r9v5 float) = (r9v2 float), (r9v6 float) binds: [B:64:0x00c6, B:47:0x0096] A[DONT_GENERATE, DONT_INLINE]
                          0x009a: PHI (r13v7 int) = (r13v4 int), (r13v8 int) binds: [B:64:0x00c6, B:47:0x0096] A[DONT_GENERATE, DONT_INLINE]
                          0x009a: PHI (r14v4 float) = (r14v1 float), (r14v5 float) binds: [B:64:0x00c6, B:47:0x0096] A[DONT_GENERATE, DONT_INLINE]
                          0x009a: PHI (r16v6 int) = (r16v3 int), (r16v7 int) binds: [B:64:0x00c6, B:47:0x0096] A[DONT_GENERATE, DONT_INLINE]
                          0x009a: PHI (r17v3 float) = (r17v0 float), (r17v4 float) binds: [B:64:0x00c6, B:47:0x0096] A[DONT_GENERATE, DONT_INLINE]
                          0x009a: PHI (r19v5 int) = (r19v2 int), (r19v6 int) binds: [B:64:0x00c6, B:47:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
                        /* JADX WARN: Removed duplicated region for block: B:55:0x00b3  */
                        /* JADX WARN: Removed duplicated region for block: B:61:0x00c0  */
                        /* JADX WARN: Removed duplicated region for block: B:65:0x00c8  */
                        /* JADX WARN: Removed duplicated region for block: B:69:0x005d A[SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
                        @Override // X.C139P
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LJII(android.view.MotionEvent r21) {
                            /*
                                r20 = this;
                                java.lang.String r1 = "ev"
                                r0 = r21
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                                int r1 = r0.getPointerCount()
                                int r6 = r0.getHistorySize()
                                r5 = 0
                                r3 = 0
                            L11:
                                r2 = 1
                                r18 = -1082130432(0xffffffffbf800000, float:-1.0)
                                r4 = 2
                                r7 = r20
                                if (r3 >= r6) goto L74
                                long r11 = r0.getHistoricalEventTime(r3)
                                if (r1 <= 0) goto L60
                                int r13 = r0.getPointerId(r5)
                                if (r2 >= r1) goto L61
                                int r16 = r0.getPointerId(r2)
                                if (r4 >= r1) goto L63
                                int r19 = r0.getPointerId(r4)
                            L2f:
                                float r9 = r0.getHistoricalX(r5, r3)
                                if (r2 >= r1) goto L69
                                float r14 = r0.getHistoricalX(r2, r3)
                                if (r4 >= r1) goto L6b
                                float r17 = r0.getHistoricalX(r4, r3)
                            L3f:
                                float r10 = r0.getHistoricalY(r5, r3)
                                if (r2 >= r1) goto L71
                                float r15 = r0.getHistoricalY(r2, r3)
                                if (r4 >= r1) goto L4f
                                float r18 = r0.getHistoricalY(r4, r3)
                            L4f:
                                X.139U r8 = new X.139U
                                r8.<init>(r9, r10, r11, r13, r14, r15, r16, r17, r18, r19)
                                java.util.List<X.139U> r2 = r7.LIZIZ
                                if (r2 == 0) goto L5d
                                java.util.LinkedList r2 = (java.util.LinkedList) r2
                                r2.add(r8)
                            L5d:
                                int r3 = r3 + 1
                                goto L11
                            L60:
                                r13 = 0
                            L61:
                                r16 = 1
                            L63:
                                r19 = 2
                                if (r1 > 0) goto L2f
                                r9 = -1082130432(0xffffffffbf800000, float:-1.0)
                            L69:
                                r14 = -1082130432(0xffffffffbf800000, float:-1.0)
                            L6b:
                                r17 = -1082130432(0xffffffffbf800000, float:-1.0)
                                if (r1 > 0) goto L3f
                                r10 = -1082130432(0xffffffffbf800000, float:-1.0)
                            L71:
                                r15 = -1082130432(0xffffffffbf800000, float:-1.0)
                                goto L4f
                            L74:
                                long r11 = r0.getEventTime()
                                if (r1 <= 0) goto Lb9
                                int r13 = r0.getPointerId(r5)
                                if (r2 >= r1) goto Lba
                                int r16 = r0.getPointerId(r2)
                                if (r4 >= r1) goto Lbc
                                int r19 = r0.getPointerId(r4)
                            L8a:
                                float r9 = r0.getX(r5)
                                if (r2 >= r1) goto Lc2
                                float r14 = r0.getX(r2)
                                if (r4 >= r1) goto Lc4
                                float r17 = r0.getX(r4)
                            L9a:
                                float r10 = r0.getY(r5)
                                if (r2 >= r1) goto Lca
                                float r15 = r0.getY(r2)
                                if (r4 >= r1) goto Laa
                                float r18 = r0.getY(r4)
                            Laa:
                                X.139U r8 = new X.139U
                                r8.<init>(r9, r10, r11, r13, r14, r15, r16, r17, r18, r19)
                                java.util.List<X.139U> r0 = r7.LIZIZ
                                if (r0 == 0) goto Lb8
                                java.util.LinkedList r0 = (java.util.LinkedList) r0
                                r0.add(r8)
                            Lb8:
                                return
                            Lb9:
                                r13 = 0
                            Lba:
                                r16 = 1
                            Lbc:
                                r19 = 2
                                if (r1 > 0) goto L8a
                                r9 = -1082130432(0xffffffffbf800000, float:-1.0)
                            Lc2:
                                r14 = -1082130432(0xffffffffbf800000, float:-1.0)
                            Lc4:
                                r17 = -1082130432(0xffffffffbf800000, float:-1.0)
                                if (r1 > 0) goto L9a
                                r10 = -1082130432(0xffffffffbf800000, float:-1.0)
                            Lca:
                                r15 = -1082130432(0xffffffffbf800000, float:-1.0)
                                goto Laa
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C139S.LJII(android.view.MotionEvent):void");
                        }

                        @Override // X.C139P
                        public final void LIZLLL(PointF result, int i4) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            int i5 = i4 * 13;
                            result.x = LJFF()[i5];
                            result.y = LJFF()[i5 + 1];
                        }

                        @Override // X.C139P
                        public final float[] LIZIZ(long j, List dataList) {
                            Intrinsics.checkNotNullParameter(dataList, "dataList");
                            float[] fArrLJFF = LJFF();
                            float size = dataList.size();
                            int i4 = this.LJIILLIIL;
                            float f = size / i4;
                            for (int i5 = 0; i5 < i4; i5++) {
                                C139U c139u = (C139U) dataList.get((int) (i5 * f));
                                int i6 = i5 * 13;
                                fArrLJFF[i6] = c139u.LIZ;
                                fArrLJFF[i6 + 1] = c139u.LIZIZ;
                                fArrLJFF[i6 + 2] = c139u.LIZLLL;
                                fArrLJFF[i6 + 3] = c139u.LJ;
                                fArrLJFF[i6 + 4] = c139u.LJFF;
                                fArrLJFF[i6 + 5] = c139u.LJI;
                                fArrLJFF[i6 + 6] = c139u.LJII;
                                fArrLJFF[i6 + 7] = c139u.LJIIIIZZ;
                                fArrLJFF[i6 + 8] = c139u.LJIIIZ;
                                fArrLJFF[i6 + 9] = c139u.LIZJ - j;
                                fArrLJFF[i6 + 10] = this.LIZLLL;
                                fArrLJFF[i6 + 11] = this.LJ;
                                fArrLJFF[i6 + 12] = this.LJFF;
                            }
                            return fArrLJFF;
                        }
                    };
                }
            } else {
                C139Z c139z4 = c139t.LJFF;
                if (c139z4 != null) {
                    i3 = c139z4.LIZJ;
                }
                c139r = new C139R(i3) { // from class: X.139V
                    public final Orientation LJIIZILJ = Orientation.DEFAULT;

                    @Override // X.C139R, X.C139P
                    public final int LJI() {
                        return (((this.LJIILLIIL * 2) - 1) * 3) + 8;
                    }

                    @Override // X.C139R, X.C139P
                    public final void LIZLLL(PointF result, int i4) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        int iCoerceAtLeast = (i4 * 3) + (RangesKt___RangesKt.coerceAtLeast(i4 - 1, 0) * 3);
                        result.x = LJFF()[iCoerceAtLeast];
                        result.y = LJFF()[iCoerceAtLeast + 1];
                    }

                    @Override // X.C139R, X.C139P
                    public final float[] LIZIZ(long j, List dataList) {
                        Intrinsics.checkNotNullParameter(dataList, "dataList");
                        float[] fArrLJFF = LJFF();
                        int i4 = this.LJIILLIIL;
                        for (int i5 = 0; i5 < i4; i5++) {
                            float size = dataList.size() / this.LJIILLIIL;
                            C139U c139u = (C139U) dataList.get((int) (i5 * size));
                            int i6 = i5 - 1;
                            int iCoerceAtLeast = (i5 * 3) + (RangesKt___RangesKt.coerceAtLeast(i6, 0) * 3);
                            fArrLJFF[iCoerceAtLeast] = c139u.LIZ;
                            fArrLJFF[iCoerceAtLeast + 1] = c139u.LIZIZ;
                            fArrLJFF[iCoerceAtLeast + 2] = c139u.LIZJ - j;
                            if (i5 > 0) {
                                C139U c139u2 = (C139U) dataList.get((int) (i6 * size));
                                fArrLJFF[iCoerceAtLeast + 3] = c139u.LIZ - c139u2.LIZ;
                                fArrLJFF[iCoerceAtLeast + 4] = c139u.LIZIZ - c139u2.LIZIZ;
                                fArrLJFF[iCoerceAtLeast + 5] = c139u.LIZJ - c139u2.LIZJ;
                            }
                        }
                        int i7 = ((this.LJIILLIIL * 2) - 1) * 3;
                        fArrLJFF[i7] = this.LJIIZILJ.getFeature();
                        fArrLJFF[i7 + 1] = dataList.size();
                        fArrLJFF[i7 + 2] = this.LIZLLL;
                        fArrLJFF[i7 + 3] = this.LJ;
                        fArrLJFF[i7 + 4] = this.LJFF;
                        fArrLJFF[i7 + 5] = ((C139U) dataList.get(dataList.size() - 1)).LIZ;
                        fArrLJFF[i7 + 6] = ((C139U) dataList.get(dataList.size() - 1)).LIZIZ;
                        fArrLJFF[i7 + 7] = ((C139U) dataList.get(dataList.size() - 1)).LIZJ - j;
                        return fArrLJFF;
                    }
                };
            }
            c139t.LJI = c139r;
            c139r.LIZ = new InterfaceC200056139f() { // from class: X.139Y
                @Override // X.InterfaceC200056139f
                public final boolean LIZ() {
                    if (!c139t.LIZIZ) {
                        if (C20011013Bh.LIZ) {
                            C20011013Bh.LIZJ("ohr", "service hasn't initialized", null);
                        }
                        return false;
                    }
                    InterfaceC200058139h interfaceC200058139h = c139t.LIZ;
                    if (interfaceC200058139h == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ohrEngine");
                    }
                    if (!interfaceC200058139h.isStarted()) {
                        if (C20011013Bh.LIZ) {
                            C20011013Bh.LIZ("ohr", "engine hasn't started");
                        }
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC200056139f
                public final void LIZIZ(float[] inputBuffer) {
                    Intrinsics.checkNotNullParameter(inputBuffer, "inputBuffer");
                    InterfaceC200058139h interfaceC200058139h = c139t.LIZ;
                    if (interfaceC200058139h == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ohrEngine");
                    }
                    interfaceC200058139h.LIZ(new C139L(inputBuffer));
                }
            };
            c139r.LIZJ = c139z;
            try {
                displayMetrics = new DisplayMetrics();
                systemService = application.getSystemService("window");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.cli2.aiservice.ohr.IOAdapter", "in", "java/lang/Exception", ProfileManager.VERSION);
                C20011013Bh.LIZIZ().LIZIZ("ohr", "failed to retrieve the DisplayMetrics");
            }
            if (systemService != null) {
                ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
                c139r.LIZLLL = displayMetrics.widthPixels;
                c139r.LJ = displayMetrics.heightPixels;
                c139r.LJFF = displayMetrics.density;
                c139t.LIZIZ = true;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
            }
        }
        C135M c135m = this.LJIIJJI;
        c135m.getClass();
        OHRHistoryRecordExperiment$OHRHistoryRecordModel oHRHistoryRecordExperiment$OHRHistoryRecordModelLIZ = C135K.LIZ();
        if (oHRHistoryRecordExperiment$OHRHistoryRecordModelLIZ != null && oHRHistoryRecordExperiment$OHRHistoryRecordModelLIZ.recordEnable) {
            c135m.a = oHRHistoryRecordExperiment$OHRHistoryRecordModelLIZ.windowLength;
            boolean z = oHRHistoryRecordExperiment$OHRHistoryRecordModelLIZ.enableHabitWindow;
            c135m.d = z;
            if (z) {
                c135m.e = oHRHistoryRecordExperiment$OHRHistoryRecordModelLIZ.habitWindowLength * 24 * 60 * 60 * 1000;
                c135m.f = oHRHistoryRecordExperiment$OHRHistoryRecordModelLIZ.habitCountThreshold;
            }
            C139T c139t2 = c135m.u.LIZ;
            c139t2.getClass();
            c139t2.LIZLLL.LIZ.add(c135m);
            MLCommonService.Companion.getClass();
            C03W1.LIZ.addCommonEventListener("app_background", c135m);
            c135m.LIZJ();
            c135m.LJ();
            c135m.LJFF();
        }
        C139N c139n = this.LJIIJ;
        c139n.getClass();
        if (C200057139g.LIZIZ) {
            touchFeatureListConfig = C200057139g.LIZ;
        } else {
            touchFeatureListConfig = (TouchFeatureListConfig) ABManager.getInstance().getValueSafely(true, "touch_feature_list_ab", 31744, TouchFeatureListConfig.class, null);
            C200057139g.LIZ = touchFeatureListConfig;
            C200057139g.LIZIZ = true;
        }
        if (touchFeatureListConfig != null) {
            c139n.LIZ = touchFeatureListConfig.getEnable();
            c139n.LIZIZ = touchFeatureListConfig.getEnableRecordAllMotion();
            if (c139n.LIZ) {
                touchFeatureListConfig.getRecordGap();
                c139n.LIZJ = touchFeatureListConfig.getMaxSize();
                c139n.LIZLLL = touchFeatureListConfig.getEvCntThreshold();
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                c139n.LJFF = UIUtils.getScreenWidth(appContextManager.getApplicationContext());
                c139n.LJ = UIUtils.getScreenHeight(appContextManager.getApplicationContext());
                c139n.LJII = touchFeatureListConfig.getContinuousClicksJudge();
                c139n.LJIIIIZZ = touchFeatureListConfig.getCcCntThreshold();
                c139n.LJIIIZ = touchFeatureListConfig.getCcSizeThresholdX();
                c139n.LJIIJ = touchFeatureListConfig.getCcSizeThresholdY();
                c139n.LJIIJJI = touchFeatureListConfig.getCcTimeGapThreshold();
                c139n.LJIIL = touchFeatureListConfig.getCcMotionCntThreshold();
            }
        }
        if (C139D.LIZ) {
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            int i4 = this.LIZJ;
            if (C139D.LIZ && Random.Default.nextFloat() < C200069139s.LIZJ) {
                C139D.LIZJ = i4;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Scene.SCENE_SERVICE, "ohr_android");
                jSONObject.put("sdk_duration", jUptimeMillis2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_scene_init", jSONObject, "com.ss.android.ugc.aweme.ml.impl.ohr.DataTracker", "com.ss.android.ugc.aweme.ml.impl.ohr.DataTracker", "trackInitProcess", "(JI)V", "0");
            }
        }
        final C139T c139t3 = this.LIZ;
        if (c139t3.LIZIZ) {
            InterfaceC200058139h interfaceC200058139h = c139t3.LIZ;
            if (interfaceC200058139h == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ohrEngine");
            }
            interfaceC200058139h.start();
            c139t3.LIZJ.post(new Runnable() { // from class: com.ss.ugc.clientai.aiservice.ohr.OHRService$startup$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C200054139d<InterfaceC200055139e> c200054139d = c139t3.LIZLLL;
                    AFLambdaS398S0000000_40 lambda = AFLambdaS398S0000000_40.get$arr$(137);
                    c200054139d.getClass();
                    Intrinsics.checkNotNullParameter(lambda, "lambda");
                    Iterator<InterfaceC200055139e> it = c200054139d.LIZ.iterator();
                    while (it.hasNext()) {
                        lambda.invoke(it.next());
                    }
                }
            });
        }
        this.LIZIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartOHRService
    public final void LJI(boolean z) {
        this.LJIIIIZZ = z;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartOHRService
    public final void LJFF(C134E observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LJ.add(observer);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartOHRService
    public final C962250b2S LIZJ(boolean z) {
        if (z && this.LJII == null && !this.LIZIZ) {
            this.LJIIJJI.LIZLLL();
        }
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartOHRService
    public final void LJII(AnonymousClass1397 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (LJIIL == null) {
            LJIIL = new ConcurrentHashSet<>();
        }
        ConcurrentHashSet<C139A> concurrentHashSet = LJIIL;
        if (concurrentHashSet != null) {
            concurrentHashSet.add(observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartOHRService
    public final void LJIIIIZZ(InterfaceC200061139k observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Object obj = ((LinkedHashMap) this.LJIIIZ).get(observer);
        if (obj == null) {
            return;
        }
        C139T c139t = this.LIZ;
        c139t.getClass();
        c139t.LIZLLL.LIZ.remove(obj);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartOHRService
    public final C962250b2S mostUsedHand(boolean z) {
        if (z && this.LJI == null && !this.LIZIZ) {
            this.LJIIJJI.LIZLLL();
        }
        return this.LJI;
    }

    @Override // X.InterfaceC1178570gfM
    public final void LIZIZ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.LJIIIIZZ && ev.getAction() == 0) {
            LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.137n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<InterfaceC200014137p> it = this.a.LJ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().LIZ(System.currentTimeMillis());
                    }
                }
            });
        }
        C139N c139n = this.LJIIJ;
        if (c139n.LIZIZ) {
            c139n.LIZ(ev, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.ml.api.SmartOHRService
    public final void LIZLLL(final InterfaceC200061139k observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.LJIIIZ.containsKey(observer)) {
            return;
        }
        InterfaceC200055139e interfaceC200055139e = new InterfaceC200055139e(observer) { // from class: X.139b
            public final InterfaceC200061139k a;

            @Override // X.InterfaceC200055139e
            public final void LIZ() {
                this.a.LIZ();
            }

            {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a = observer;
            }

            @Override // X.InterfaceC200055139e
            public final void LIZIZ(C962240b2R result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.a.LIZIZ(new C962250b2S(result));
            }
        };
        this.LJIIIZ.put(observer, interfaceC200055139e);
        C139T c139t = this.LIZ;
        c139t.getClass();
        c139t.LIZLLL.LIZ.add(interfaceC200055139e);
    }

    @Override // X.InterfaceC1178570gfM
    public final void feedMotionEvent(MotionEvent ev) {
        long j;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (Lego.INSTANCE.isBootFinish()) {
            C139T c139t = this.LIZ;
            c139t.getClass();
            if (c139t.LIZIZ) {
                final C139P c139p = c139t.LJI;
                if (c139p == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ioAdapter");
                }
                c139p.getClass();
                if (!c139p.LJ(ev)) {
                    c139p.LIZIZ = null;
                } else {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long j2 = jElapsedRealtime - c139p.LJI;
                    C139Z c139z = c139p.LIZJ;
                    if (c139z != null) {
                        j = c139z.LIZIZ;
                    } else {
                        j = 5000;
                    }
                    if (j2 >= j) {
                        int action = ev.getAction();
                        if (action != 0) {
                            if (action != 1) {
                                if (action == 2 && c139p.LIZIZ != null) {
                                    c139p.LJII(ev);
                                }
                            } else {
                                float x = ev.getX();
                                float y = ev.getY();
                                float f = x - c139p.LJIIIZ;
                                float f2 = y - c139p.LJIIJ;
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - c139p.LJIIIIZZ;
                                if (jElapsedRealtime2 > 10) {
                                    float f3 = 1000;
                                    float f4 = jElapsedRealtime2;
                                    c139p.LJII = new C19908012o7(Math.abs((f * f3) / f4), Math.abs((f2 * f3) / f4), Math.abs((((float) Math.sqrt((f * f) + (f2 * f2))) * f3) / f4));
                                }
                                c139p.LJI = jElapsedRealtime;
                                final List<C139U> list = c139p.LIZIZ;
                                if (list != null) {
                                    C20010613Bd.LIZJ(100L, new Runnable() { // from class: X.139Q
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i;
                                            InterfaceC200068139r interfaceC200068139r;
                                            C139P c139p2 = c139p;
                                            List list2 = list;
                                            InterfaceC200056139f interfaceC200056139f = c139p2.LIZ;
                                            if (interfaceC200056139f != null && interfaceC200056139f.LIZ()) {
                                                boolean z = C20011013Bh.LIZ;
                                                if (z) {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("feedData, dataList.size=");
                                                    sb.append(list2.size());
                                                    C20011013Bh.LIZ("ohr", StringBuilderCache.release(sb));
                                                }
                                                if (!list2.isEmpty() && list2.size() >= c139p2.LJIILLIIL) {
                                                    float fAbs = Math.abs(((C139U) CollectionsKt___CollectionsKt.first(list2)).LIZIZ - ((C139U) CollectionsKt___CollectionsKt.last(list2)).LIZIZ);
                                                    C139Z c139z2 = c139p2.LIZJ;
                                                    if (c139z2 != null) {
                                                        i = c139z2.LJ;
                                                    } else {
                                                        i = 80;
                                                    }
                                                    if (fAbs < i) {
                                                        if (z) {
                                                            C20011013Bh.LIZ("ohr", "looks like a horizontal line, return.");
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                                    long j3 = ((C139U) CollectionsKt___CollectionsKt.first(list2)).LIZJ;
                                                    float[] fArrLIZIZ = c139p2.LIZIZ(j3, list2);
                                                    C139Z c139z3 = c139p2.LIZJ;
                                                    if (c139z3 != null && (interfaceC200068139r = c139z3.LIZ) != null) {
                                                        list2.size();
                                                        interfaceC200068139r.LIZ(jUptimeMillis, jUptimeMillis - j3, SystemClock.uptimeMillis() - jUptimeMillis);
                                                    }
                                                    c139p2.getClass();
                                                    interfaceC200056139f.LIZIZ(fArrLIZIZ);
                                                    return;
                                                }
                                                if (!z) {
                                                    return;
                                                }
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("sample not enough, dataList.size=");
                                                sb2.append(list2.size());
                                                C20011013Bh.LIZ("ohr", StringBuilderCache.release(sb2));
                                            }
                                        }
                                    });
                                }
                            }
                        } else {
                            c139p.LIZIZ = new LinkedList();
                            c139p.LJIIIIZZ = SystemClock.elapsedRealtime();
                            c139p.LJIIIZ = ev.getX();
                            c139p.LJIIJ = ev.getY();
                            c139p.LJIIJJI = ev.getSize();
                            c139p.LJIIL = ev.getPressure();
                            c139p.LJIILIIL = ev.getTouchMajor();
                            c139p.LJIILJJIL = ev.getTouchMinor();
                        }
                    }
                }
            }
            if (this.LJIIIIZZ && ev.getAction() == 0) {
                LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.137o
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator<InterfaceC200014137p> it = this.a.LJ.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            it.next().LIZ(System.currentTimeMillis());
                        }
                    }
                });
            }
            C139N c139n = this.LJIIJ;
            if (c139n.LIZ) {
                c139n.LIZ(ev, false);
            }
        }
    }
}
