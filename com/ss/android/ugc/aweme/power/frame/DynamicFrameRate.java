package com.ss.android.ugc.aweme.power.frame;

import X.AbstractC20163113oA;
import X.C1282260jMb;
import X.C1290030jZ8;
import X.C1303060ju9;
import X.C20079713ai;
import X.C20091813cf;
import X.C20152713mU;
import X.C20155213mt;
import X.C20155313mu;
import X.C20164113oK;
import X.C359701Lc;
import X.C468450IIm;
import X.HandlerC20155113ms;
import X.InterfaceC1303040ju7;
import X.InterfaceC20037813Lp;
import X.InterfaceC20154813mp;
import X.InterfaceC20154913mq;
import X.InterfaceC791210Uu4;
import android.app.Activity;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.watson.assist.utils.DebugLog;
import com.douyin.janna.Janna;
import com.douyin.janna.api.CapabilityType;
import com.douyin.janna.utils.RomUtils;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.power.frame.DynamicFrameRate;
import com.ss.android.ugc.aweme.power.frame.PowerFeedComponent;
import com.ss.android.ugc.aweme.power.frame.PowerFeedManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public final class DynamicFrameRate implements InterfaceC1303040ju7 {
    public static String B;
    public static volatile DynamicFrameRate C;
    public boolean a;
    public int b;
    public boolean d;
    public HandlerC20155113ms e;
    public long f;
    public long g;
    public long h;
    public Janna i;
    public String n;
    public String o;
    public int p;
    public Choreographer v;
    public boolean c = true;
    public int j = 10;
    public boolean k = true;
    public final HashMap<String, C20155213mt> l = new HashMap<String, C20155213mt>() { // from class: com.ss.android.ugc.aweme.power.frame.DynamicFrameRate.1
        {
            put("com.ss.android.ugc.aweme.main.MainActivity", new C20155213mt(0, 30, 60, 0, 1000));
            put("com.ss.android.ugc.aweme.splash.SplashActivity", new C20155213mt(0, 30, 60, 0, 1000));
            put("com.ss.android.ugc.aweme.detail.ui.LiveDetailActivity", new C20155213mt(0, 30, 60, 0, 1000));
            put("com.ss.android.ugc.aweme.detail.ui.DetailActivity", new C20155213mt(0, 30, 60, 0, 1000));
            put("com.ss.android.ugc.aweme.mix.videodetail.MixVideoPlayActivity", new C20155213mt(0, 30, 60, 0, 1000));
            put("com.ss.android.ugc.aweme.search.activity.SearchResultActivity", new C20155213mt(90, -1, -1, -1, -1));
            put("homepage_notification", new C20155213mt(90, -1, -1, -1, -1));
            put("homepage_mall", new C20155213mt(90, -1, -1, -1, -1));
            put("homepage_groupon", new C20155213mt(90, -1, -1, -1, -1));
            put("default_upgrade", new C20155213mt(90, -1, -1, -1, -1));
            put("default_degrade", new C20155213mt(60, -1, -1, -1, -1));
            put("comment_show", new C20155213mt(90, -1, -1, 90, 1000));
            put("live_full", new C20155213mt(30, -1, -1, -1, -1));
            put("live_play", new C20155213mt(0, -1, -1, -1, -1));
            put("page_profile", new C20155213mt(0, -1, -1, -1, -1));
            put("homepage_profile", new C20155213mt(0, -1, -1, -1, -1));
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final List<Integer> f11773m = new ArrayList<Integer>() { // from class: com.ss.android.ugc.aweme.power.frame.DynamicFrameRate.2
        {
            add(0);
            add(4);
            add(100);
        }
    };
    public String q = null;
    public int r = 0;
    public WeakReference<Activity> s = null;

    /* renamed from: t, reason: collision with root package name */
    public HashMap<String, C20155213mt> f11774t = new HashMap<>();
    public int u = -1;
    public boolean w = false;
    public int x = 0;
    public C20155213mt y = C20155213mt.LJI;
    public String z = null;
    public float A = 1.0f;

    public static DynamicFrameRate LIZ() {
        if (C == null) {
            synchronized (DynamicFrameRate.class) {
                if (C == null) {
                    C = new DynamicFrameRate();
                }
            }
        }
        return C;
    }

    public final void LIZJ(long j) {
        HandlerC20155113ms handlerC20155113ms;
        if (this.a && this.k && (handlerC20155113ms = this.e) != null) {
            if (QmiHandler.hasMessages2(handlerC20155113ms, 0)) {
                QmiHandler.removeMessages2(this.e, 0);
            }
            sendEmptyMessageDelayed(0, j);
        }
    }

    @Override // X.InterfaceC1303040ju7
    public void onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1) {
            if (this.w) {
                this.w = false;
                C20155213mt c20155213mt = this.y;
                if (c20155213mt != null && c20155213mt.LIZLLL != -1) {
                    LIZJ(c20155213mt.LJ);
                    return;
                }
                return;
            }
            return;
        }
        if ((motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 2) || this.w) {
            return;
        }
        this.w = true;
        C20155213mt c20155213mt2 = this.y;
        if (c20155213mt2 == null || c20155213mt2.LIZLLL == -1) {
            return;
        }
        LIZJ(0L);
    }

    public static Map LJ(String[] strArr) {
        String str;
        HashMap map = new HashMap();
        if (strArr != null && strArr.length != 0) {
            try {
                for (String str2 : strArr) {
                    if (str2 != null) {
                        String[] strArrSplit = str2.split("#");
                        if (strArrSplit.length == 7) {
                            C20155213mt c20155213mt = new C20155213mt();
                            String str3 = strArrSplit[0];
                            if (str3 != null && (str = strArrSplit[1]) != null) {
                                c20155213mt.LIZ = Integer.parseInt(str);
                                String str4 = strArrSplit[2];
                                if (str4 != null) {
                                    c20155213mt.LIZIZ = Integer.parseInt(str4);
                                    String str5 = strArrSplit[3];
                                    if (str5 != null) {
                                        c20155213mt.LIZJ = Integer.parseInt(str5);
                                        String str6 = strArrSplit[4];
                                        if (str6 != null) {
                                            c20155213mt.LIZLLL = Integer.parseInt(str6);
                                            String str7 = strArrSplit[5];
                                            if (str7 != null) {
                                                c20155213mt.LJ = Integer.parseInt(str7);
                                                if (strArrSplit[6] != null) {
                                                    c20155213mt.LJFF = Integer.parseInt(r0);
                                                    map.put(str3, c20155213mt);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.fra2.dyn16", "tra5lat4tratva", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return map;
    }

    public final void LIZIZ(final Looper looper) {
        boolean z;
        if (this.a) {
            return;
        }
        this.a = true;
        this.b = C20155313mu.LIZIZ();
        if (C20155313mu.LJII == -1) {
            C20155313mu.LJII = ABManager.getInstance().getIntValue(true, "dyframe_care_scrolling", 31744, 1);
        }
        boolean z2 = false;
        if (C20155313mu.LJII == 1) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        if (C20155313mu.LJIIIIZZ == -1) {
            C20155313mu.LJIIIIZZ = ABManager.getInstance().getIntValue(true, "dyframe_enable_touch_fling", 31744, 0);
        }
        if (C20155313mu.LJIIIIZZ == 1) {
            z2 = true;
        }
        this.d = z2;
        if (this.b == 0) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.13ms
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:148:0x03d6  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x01eb  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.os.Message r17) {
                /*
                    Method dump skipped, instructions count: 1174
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.HandlerC20155113ms.LJI(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "DynamicFrameRate_init_mHandler");
        this.e = (HandlerC20155113ms) transmitHandler;
        if (C20155313mu.LJ == -1) {
            C20155313mu.LJ = ABManager.getInstance().getIntValue(true, "dyframe_adjust_scale_delay", 31744, 50);
        }
        this.h = C20155313mu.LJ;
        if (C20155313mu.LJFF == -1) {
            C20155313mu.LJFF = ABManager.getInstance().getIntValue(true, "dyframe_feed_scale_up_delay", 31744, 10);
        }
        this.f = C20155313mu.LJFF;
        if (C20155313mu.LJI == -1) {
            C20155313mu.LJI = ABManager.getInstance().getIntValue(true, "dyframe_feed_scale_down_delay", 31744, 600);
        }
        this.g = C20155313mu.LJI;
        try {
            C359701Lc c359701Lc = (C359701Lc) ABManager.getInstance().getValueSafely(true, "dyframe_setting_new", 31744, C359701Lc.class, null);
            if (c359701Lc != null && c359701Lc.LIZ() != null) {
                Map<? extends String, ? extends C20155213mt> mapLJ = LJ(c359701Lc.LIZ());
                if (!((HashMap) mapLJ).isEmpty()) {
                    this.f11774t.putAll(mapLJ);
                }
            } else {
                this.f11774t = this.l;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.fra2.dyn16", "infraratset", "java/lang/Exception", ProfileManager.VERSION);
        }
        Janna janna = C1290030jZ8.LIZ;
        this.i = janna;
        janna.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        C20152713mU.LJI().LJIIIIZZ(new InterfaceC20037813Lp() { // from class: X.13mv
            @Override // X.InterfaceC20037813Lp
            public final void LIZJ(String str, String str2) {
                DynamicFrameRate dynamicFrameRate = this.a;
                dynamicFrameRate.n = str;
                dynamicFrameRate.o = str2;
                dynamicFrameRate.LIZJ(dynamicFrameRate.h);
            }
        });
        PowerFeedManager.LIZJ().LJ(new InterfaceC20154813mp() { // from class: X.13mo
            @Override // X.InterfaceC20154813mp
            public final void LIZJ(boolean z3) {
                DynamicFrameRate dynamicFrameRate = this.a;
                dynamicFrameRate.LIZJ(dynamicFrameRate.f);
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
            @Override // X.InterfaceC20154813mp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C20154213mj r4) {
                /*
                    r3 = this;
                    com.ss.android.ugc.aweme.power.frame.DynamicFrameRate r0 = r3.a
                    java.lang.String r1 = r0.z
                    if (r1 == 0) goto Le
                    java.lang.String r0 = r4.LJ
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L23
                Le:
                    com.ss.android.ugc.aweme.power.frame.DynamicFrameRate r1 = r3.a
                    java.lang.String r0 = r4.LJ
                    r1.z = r0
                    com.ss.android.ugc.aweme.power.frame.PowerFeedManager r0 = com.ss.android.ugc.aweme.power.frame.PowerFeedManager.LIZJ()
                    com.ss.android.ugc.aweme.power.frame.PowerFeedComponent r0 = r0.f
                    if (r0 == 0) goto L3a
                    X.0tB6 r0 = r0.a
                    if (r0 != 0) goto L2f
                    r0 = 0
                L21:
                    r1.A = r0
                L23:
                    boolean r0 = r4.LIZLLL
                    if (r0 == 0) goto L3d
                    com.ss.android.ugc.aweme.power.frame.DynamicFrameRate r2 = r3.a
                    long r0 = r2.f
                    r2.LIZJ(r0)
                    return
                L2f:
                    com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext r0 = r0.feedPlayerContext()
                    if (r0 == 0) goto L3a
                    float r0 = r0.LJII()
                    goto L21
                L3a:
                    r0 = 1065353216(0x3f800000, float:1.0)
                    goto L21
                L3d:
                    com.ss.android.ugc.aweme.power.frame.DynamicFrameRate r2 = r3.a
                    long r0 = r2.g
                    r2.LIZJ(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20154713mo.LIZ(X.13mj):void");
            }

            @Override // X.InterfaceC20154813mp
            public final void LIZIZ(int i) {
                DynamicFrameRate dynamicFrameRate = this.a;
                int i2 = dynamicFrameRate.p;
                if (i != i2) {
                    if (i != 1 && i != 2) {
                        float fLJII = 1.0f;
                        if (i2 == 4) {
                            if (C20155313mu.LIZ() == 1) {
                                DynamicFrameRate dynamicFrameRate2 = this.a;
                                PowerFeedComponent powerFeedComponent = PowerFeedManager.LIZJ().f;
                                if (powerFeedComponent != null) {
                                    InterfaceC1659530tB6 interfaceC1659530tB6 = powerFeedComponent.a;
                                    if (interfaceC1659530tB6 == null) {
                                        fLJII = 0.0f;
                                    } else {
                                        FeedPlayerContext feedPlayerContext = interfaceC1659530tB6.feedPlayerContext();
                                        if (feedPlayerContext != null) {
                                            fLJII = feedPlayerContext.LJII();
                                        }
                                    }
                                }
                                dynamicFrameRate2.A = fLJII;
                            }
                            DynamicFrameRate dynamicFrameRate3 = this.a;
                            dynamicFrameRate3.LIZJ(dynamicFrameRate3.g);
                        } else if (i == 4) {
                            dynamicFrameRate.A = 1.0f;
                            dynamicFrameRate.LIZJ(dynamicFrameRate.f);
                        } else if (i == 0) {
                            dynamicFrameRate.LIZJ(dynamicFrameRate.f);
                        }
                    }
                    this.a.p = i;
                }
            }
        });
        PowerFeedManager powerFeedManagerLIZJ = PowerFeedManager.LIZJ();
        InterfaceC20154913mq interfaceC20154913mq = new InterfaceC20154913mq() { // from class: X.13mr
            @Override // X.InterfaceC20154913mq
            public final void LIZ(Boolean bool) {
                this.LIZ.LIZJ(0L);
            }
        };
        synchronized (powerFeedManagerLIZJ.q) {
            if (!((ArrayList) powerFeedManagerLIZJ.q).contains(interfaceC20154913mq)) {
                ((ArrayList) powerFeedManagerLIZJ.q).add(interfaceC20154913mq);
            }
        }
        if (this.d) {
            C1303060ju9.LIZ(this);
            C1303060ju9.LIZ = true;
        }
        if (C20155313mu.LIZ() == 1) {
            C20091813cf.LJIJI.LJIIL.LIZIZ(new InterfaceC791210Uu4<C20079713ai>() { // from class: X.13hf
                @Override // X.InterfaceC791210Uu4
                public final void accept(C20079713ai c20079713ai) {
                    DynamicFrameRate dynamicFrameRate = this.a;
                    float f = dynamicFrameRate.A;
                    float f2 = c20079713ai.LIZJ;
                    if (f != f2) {
                        dynamicFrameRate.A = f2;
                        dynamicFrameRate.LIZJ(0L);
                    }
                }
            });
        }
    }

    public final synchronized void LIZLLL(int i, String str) {
        Activity activity;
        C20164113oK c20164113oK;
        AbstractC20163113oA abstractC20163113oA;
        if (!this.k) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scaleRefreshRate failed,not enable,fps:");
            sb.append(i);
            DebugLog.LIZIZ("POWER_DynamicFrameRate", StringBuilderCache.release(sb));
            return;
        }
        int i2 = this.b;
        if (i2 == 2 || i2 == 4 || i2 == 3 || i2 == 5) {
            if (this.i == null) {
                return;
            }
            WeakReference<Activity> weakReference = this.s;
            if (weakReference == null) {
                activity = null;
            } else {
                activity = weakReference.get();
                if (activity != null) {
                    String name = activity.getClass().getName();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(B);
                    sb2.append(name);
                    if (!str.equals(StringBuilderCache.release(sb2))) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(B);
                        sb3.append("com.ss.android.ugc.aweme.splash.SplashActivity");
                        if (!str.equals(StringBuilderCache.release(sb3)) || !name.equals("com.ss.android.ugc.aweme.main.MainActivity")) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("not do scaleRefreshRate target activity: ");
                            sb4.append(str);
                            sb4.append(" fps:");
                            sb4.append(i);
                            sb4.append(", but currentActivity:");
                            sb4.append(activity);
                            DebugLog.LIZLLL("POWER_DynamicFrameRate", StringBuilderCache.release(sb4));
                            return;
                        }
                    }
                }
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("do scaleRefreshRate fps:");
            sb5.append(i);
            DebugLog.LIZLLL("POWER_DynamicFrameRate", StringBuilderCache.release(sb5));
            if ((!TextUtils.isEmpty(C468450IIm.LIZ("ro.miui.ui.version.name"))) && i > 60) {
                DebugLog.LIZLLL("POWER_DynamicFrameRate", "not set high frameRate, only use setscene when xm rom");
                return;
            }
            int i3 = this.b;
            if (i3 != 2 && i3 != 4) {
                if (i3 == 3 || i3 == 5) {
                    Janna janna = this.i;
                    Surface surfaceLIZ = RomUtils.LIZ(activity);
                    float f = i;
                    if (janna.LIZ && (abstractC20163113oA = (c20164113oK = janna.LIZIZ).LIZIZ) != null) {
                        if (abstractC20163113oA.LJI(CapabilityType.SET_REFRESH_RATE)) {
                            c20164113oK.LIZIZ.LJIILL(surfaceLIZ, f);
                        } else {
                            C1282260jMb.LIZ("PlatformAdapter", "setSurfaceFrameRate, not has this capability");
                        }
                    }
                }
            } else {
                this.i.LJ(activity, i);
            }
        }
    }
}
