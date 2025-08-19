package com.relax;

import X.AbstractC950900ak9;
import X.C0H30;
import X.C0XNL;
import X.C1096730eXM;
import X.C1096740eXN;
import X.C14RY;
import X.C1783440wOx;
import X.C1I00;
import X.C1I0B;
import X.C1I0E;
import X.C1I0F;
import X.C1I0G;
import X.C1I0H;
import X.C1I0I;
import X.C1I0J;
import X.C1I0K;
import X.C2292511Eha;
import X.C2380301Hzt;
import X.C438940H2z;
import X.InterfaceC20307814Rl;
import X.InterfaceC2380311Hzu;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.coremedia.iso.boxes.PerformerBox;
import com.relax.BackendWorker;
import com.relax.RelaxEngine;
import com.relax.RelaxJNI;
import com.relax.RelaxView;
import com.relax.embedding.LLog;
import com.relax.embedding.module.ModuleEcho;
import com.relax.embedding.module.NativeModuleRegistry;
import com.relax.embedding.module.PerformanceCollector;
import com.relax.embedding.module.gen.ModuleNetworkAndroid;
import com.relax.relaxui.RelaxUIBody;
import com.relax.uirender.UIRenderRegistry;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes49.dex */
public class RelaxView extends FrameLayout {
    public static boolean w;
    public static final ViewGroup.LayoutParams x = new ViewGroup.LayoutParams(-1, -1);
    public long a;
    public ViewGroup b;
    public C1I0B c;
    public AbstractC950900ak9 d;
    public volatile RelaxEngine e;
    public C14RY f;
    public volatile boolean g;
    public List<Runnable> h;
    public boolean i;
    public String j;
    public Map<String, Object> k;
    public C1I00 l;

    /* renamed from: m, reason: collision with root package name */
    public CountDownLatch f8322m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public C1I0J s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f8323t;
    public C1I0E u;
    public final UIRenderRegistry.RenderType v;

    @Override // android.view.View
    public Object getTag() {
        return "relaxview";
    }

    public String getCurrentUrl() {
        return this.j;
    }

    public AbstractC950900ak9 getRelaxViewClient() {
        return this.d;
    }

    public boolean initRuntime() throws InterruptedException {
        LIZJ();
        return true;
    }

    public void onEnterBackground() {
        LIZ(new Runnable() { // from class: X.1Hzz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RelaxView onEnterBackground:");
                sb.append(toString());
                LLog.i(StringBuilderCache.release(sb));
                RelaxEngine relaxEngine = this.a.e;
                synchronized (relaxEngine) {
                    if (!relaxEngine.LIZJ.LIZIZ()) {
                        return;
                    }
                    RelaxJNI relaxJNI = relaxEngine.LIZIZ;
                    if (relaxJNI != null) {
                        relaxJNI.LIZJ();
                    }
                }
            }
        });
        C1I0B c1i0b = this.c;
        if (c1i0b != null) {
            c1i0b.onEnterBackground();
        }
    }

    public void onEnterForeground() {
        LIZ(new Runnable() { // from class: X.1Hzy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RelaxView onEnterForeground:");
                sb.append(toString());
                LLog.i(StringBuilderCache.release(sb));
                RelaxEngine relaxEngine = this.a.e;
                synchronized (relaxEngine) {
                    if (!relaxEngine.LIZJ.LIZIZ()) {
                        return;
                    }
                    RelaxJNI relaxJNI = relaxEngine.LIZIZ;
                    if (relaxJNI != null) {
                        relaxJNI.LIZLLL();
                    }
                }
            }
        });
        C1I0B c1i0b = this.c;
        if (c1i0b != null) {
            c1i0b.onEnterForeground();
        }
    }

    public final void LIZJ() throws InterruptedException {
        if (this.g) {
            return;
        }
        try {
            if (!this.n) {
                this.f8322m.await();
            }
            bindRelaxEngine(this.e);
            this.g = true;
        } catch (InterruptedException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void reloadAndInit() {
        AbstractC950900ak9 abstractC950900ak9 = this.d;
        Map<String, Object> map = this.k;
        destroy();
        this.d = abstractC950900ak9;
        LIZIZ(getContext(), true, this.n);
        setGlobalProps(map);
    }

    private UIRenderRegistry.RenderType getRenderType() {
        UIRenderRegistry.RenderType renderType = this.v;
        if (renderType != null) {
            return renderType;
        }
        if (!C0H30.LIZ.booleanValue()) {
            return UIRenderRegistry.RenderType.CLAY;
        }
        if (C0H30.LIZJ.booleanValue()) {
            return UIRenderRegistry.RenderType.CLAY;
        }
        if (C0H30.LIZLLL.booleanValue()) {
            return UIRenderRegistry.RenderType.LYNX_UI;
        }
        return UIRenderRegistry.RenderType.CLAY;
    }

    public void destroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelaxView destroy: ");
        sb.append(toString());
        LLog.i(StringBuilderCache.release(sb));
        this.i = true;
        C1I0B c1i0b = this.c;
        if (c1i0b != null) {
            c1i0b.onDestroy();
            this.c = null;
            this.d = null;
            this.l = null;
            this.b = null;
        }
        if (this.e != null) {
            if (!C0H30.LIZIZ.booleanValue()) {
                NativeModuleRegistry.unregisterFunction(this.e.LIZIZ.LIZIZ(), "");
            }
            RelaxEngine relaxEngine = this.e;
            synchronized (relaxEngine) {
                if (relaxEngine.LIZJ.LIZIZ() && relaxEngine.LIZIZ != null) {
                    relaxEngine.LIZJ.LIZ();
                    relaxEngine.LIZIZ = null;
                    relaxEngine.LIZJ = null;
                }
            }
            InterfaceC2380311Hzu interfaceC2380311Hzu = this.f.LIZ;
            if (interfaceC2380311Hzu != null) {
                interfaceC2380311Hzu.destroy();
            }
            this.e = null;
            this.g = false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.h = null;
        this.d = null;
        this.k = null;
    }

    public void setOnDispatchTouchEventListener(C1I0E c1i0e) {
        this.u = c1i0e;
    }

    public static synchronized void initGlobal(Context context) {
        initGlobal(context, "");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C1I0E c1i0e = this.u;
        if (c1i0e != null) {
            c1i0e.onDispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void getAllTimingInfo(InterfaceC20307814Rl interfaceC20307814Rl) {
        LIZ(new Runnable() { // from class: X.1I02
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RelaxEngine relaxEngine = this.a.e;
                synchronized (relaxEngine) {
                    if (relaxEngine.LIZJ.LIZIZ()) {
                        RelaxJNI relaxJNI = relaxEngine.LIZIZ;
                        if (relaxJNI != null) {
                            boolean z = C1780420wK5.LIZ;
                            ByteBuffer byteBufferLIZ = relaxJNI.LIZ();
                            if (byteBufferLIZ != null) {
                                C1780420wK5.LIZ(byteBufferLIZ);
                                throw null;
                            }
                        }
                        throw null;
                    }
                    throw null;
                }
            }
        });
    }

    public void setExtraTiming(C1I0K c1i0k) {
        LIZ(new Runnable() { // from class: X.1I0D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.l.getClass();
                throw null;
            }
        });
    }

    public void setGlobalProps(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.k = map;
        LIZ(new Runnable() { // from class: X.1Hzw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final BackendWorker backendWorker = this.a.e.LIZJ;
                final Map<String, Object> map2 = this.a.k;
                synchronized (backendWorker) {
                    backendWorker.LIZJ(new Runnable() { // from class: X.1Hzs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (backendWorker.LIZ != null) {
                                boolean z = C1780420wK5.LIZ;
                                backendWorker.LIZ.LJII(C1780420wK5.LIZIZ(map2));
                            }
                        }
                    });
                }
            }
        });
    }

    public final void LIZ(Runnable runnable) {
        if (this.i) {
            return;
        }
        if (this.g) {
            runnable.run();
        } else {
            ((ArrayList) this.h).add(runnable);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(final Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.e != null) {
            this.e.LIZJ(configuration);
        } else {
            LIZ(new Runnable() { // from class: X.1I0C
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.e.LIZJ(configuration);
                }
            });
        }
    }

    public void setOnRootSizeChangedCallback(C1I0J c1i0j) {
        int i;
        this.s = c1i0j;
        int i2 = this.o;
        if (i2 != -1 && (i = this.p) != -1 && c1i0j != null) {
            RelaxView relaxView = ((C1I0G) c1i0j).LIZ;
            if (relaxView.p == i && relaxView.o == i2) {
                return;
            }
            relaxView.p = i;
            relaxView.o = i2;
        }
    }

    public void setRelaxViewClient(AbstractC950900ak9 abstractC950900ak9) {
        this.d = abstractC950900ak9;
        LIZ(new Runnable() { // from class: X.1I0A
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RelaxView relaxView = this.a;
                relaxView.l.LIZ(relaxView.d);
            }
        });
        C1I0B c1i0b = this.c;
        if (c1i0b != null) {
            c1i0b.LIZJ(abstractC950900ak9);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void bindRelaxEngine(RelaxEngine relaxEngine) {
        RelaxJNI relaxJNI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelaxView bindRelaxEngine: ");
        sb.append(toString());
        LLog.i(StringBuilderCache.release(sb));
        if (!this.i && relaxEngine != null) {
            if (this.g && this.e != null) {
                throw new RuntimeException("There is already an asynchronous engine construction running here. If you want to use another independent engine instance, please create RelaxView with autoCreateRuntimeContext = false!");
            }
            if (this.b != null) {
                this.e = relaxEngine;
                BackendWorker backendWorker = this.e.LIZJ;
                synchronized (backendWorker) {
                    backendWorker.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    TransmitHandler transmitHandler = new TransmitHandler(backendWorker.LIZIZ);
                    QmiHandler.setName2(transmitHandler, "BackendWorker_switchToMainThread_mHandler");
                    backendWorker.LIZLLL = transmitHandler;
                }
                RelaxEngine relaxEngine2 = this.e;
                C1I0J c1i0j = this.s;
                if (relaxEngine2.LIZJ.LIZIZ() && (relaxJNI = relaxEngine2.LIZIZ) != null) {
                    relaxJNI.LIZ = c1i0j;
                }
                this.c.LIZ(this.e.LIZIZ.LJ);
                InterfaceC2380311Hzu interfaceC2380311Hzu = this.f.LIZ;
                if (interfaceC2380311Hzu != null) {
                    interfaceC2380311Hzu.LIZLLL();
                }
                C1I00 c1i00 = new C1I00(this);
                this.l = c1i00;
                c1i00.LIZ = this.e;
                this.l.LIZ(this.d);
                final String str = "create_lynx_start";
                final long j = this.a;
                LIZ(new Runnable() { // from class: X.1I05
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String a = "";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1I00 c1i002 = this.d.l;
                        String str2 = this.a;
                        String str3 = str;
                        long j2 = j * 1000;
                        RelaxEngine relaxEngine3 = c1i002.LIZ;
                        if (relaxEngine3 != null) {
                            synchronized (relaxEngine3) {
                                if (relaxEngine3.LIZJ.LIZIZ()) {
                                    RelaxJNI relaxJNI2 = relaxEngine3.LIZIZ;
                                    if (relaxJNI2 != null) {
                                        relaxJNI2.LJFF(j2, str2, str3);
                                    }
                                }
                            }
                        }
                    }
                });
                final String str2 = "create_lynx_end";
                final long jCurrentTimeMillis = System.currentTimeMillis();
                LIZ(new Runnable() { // from class: X.1I05
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String a = "";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1I00 c1i002 = this.d.l;
                        String str22 = this.a;
                        String str3 = str2;
                        long j2 = jCurrentTimeMillis * 1000;
                        RelaxEngine relaxEngine3 = c1i002.LIZ;
                        if (relaxEngine3 != null) {
                            synchronized (relaxEngine3) {
                                if (relaxEngine3.LIZJ.LIZIZ()) {
                                    RelaxJNI relaxJNI2 = relaxEngine3.LIZIZ;
                                    if (relaxJNI2 != null) {
                                        relaxJNI2.LJFF(j2, str22, str3);
                                    }
                                }
                            }
                        }
                    }
                });
                this.e.LIZJ.LIZLLL(new C2380301Hzt(this));
                this.e.LIZIZ(new C1I0F(this));
                Iterator it = ((ArrayList) this.h).iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                ((ArrayList) this.h).clear();
                this.g = true;
                return;
            }
            throw new RuntimeException("There is no content view to bind!");
        }
    }

    public void callRTSFunction(String str, Object obj) {
        callRTSFunction(str, obj, null);
    }

    public boolean loadFile(byte[] bArr, String str) throws InterruptedException {
        LIZJ();
        return innerLoadFile(bArr, str);
    }

    public void fireEvent(final String str, final Object obj) {
        LIZ(new Runnable() { // from class: X.1Hzx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final BackendWorker backendWorker = this.c.e.LIZJ;
                final String str2 = str;
                final Object obj2 = obj;
                synchronized (backendWorker) {
                    backendWorker.LIZJ(new Runnable() { // from class: X.1Hzr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (backendWorker.LIZ != null) {
                                boolean z = C1780420wK5.LIZ;
                                ByteBuffer byteBufferLIZIZ = C1780420wK5.LIZIZ(obj2);
                                byteBufferLIZIZ.flip();
                                byte[] bArr = new byte[byteBufferLIZIZ.remaining()];
                                byteBufferLIZIZ.get(bArr);
                                backendWorker.LIZ.LIZJ(str2, bArr);
                            }
                        }
                    });
                }
            }
        });
    }

    public void registerBridgeModule(final String str, final Object obj) {
        LIZ(new Runnable() { // from class: X.1I09
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws SecurityException {
                NativeModuleRegistry.registerObject(this.c.e.LIZIZ.LIZIZ(), str, obj);
            }
        });
    }

    public static synchronized void initGlobal(Context context, String str) {
        if (w) {
            return;
        }
        w = true;
        context.getApplicationContext();
        C1783440wOx.LIZ();
        LLog.Initialize(context);
        C438940H2z.LIZ(context, str);
    }

    public boolean loadBytecode(byte[] bArr, String str) throws InterruptedException {
        boolean zLIZLLL;
        BackendWorkerJNI backendWorkerJNI;
        LIZJ();
        this.j = str;
        AbstractC950900ak9 abstractC950900ak9 = this.d;
        if (abstractC950900ak9 != null) {
            abstractC950900ak9.LIZLLL(this);
        }
        BackendWorker backendWorker = this.e.LIZJ;
        if (backendWorker.LIZIZ() && (backendWorkerJNI = backendWorker.LIZ) != null) {
            zLIZLLL = backendWorkerJNI.LIZLLL(bArr, str);
        } else {
            zLIZLLL = false;
        }
        AbstractC950900ak9 abstractC950900ak92 = this.d;
        if (abstractC950900ak92 != null) {
            abstractC950900ak92.LIZIZ(this);
        }
        return zLIZLLL;
    }

    public boolean loadScript(String str, String str2) throws InterruptedException {
        boolean zLJFF;
        BackendWorkerJNI backendWorkerJNI;
        LIZJ();
        this.j = str2;
        AbstractC950900ak9 abstractC950900ak9 = this.d;
        if (abstractC950900ak9 != null) {
            abstractC950900ak9.LIZLLL(this);
        }
        BackendWorker backendWorker = this.e.LIZJ;
        backendWorker.getClass();
        if (!TextUtils.isEmpty(str) && backendWorker.LIZIZ() && (backendWorkerJNI = backendWorker.LIZ) != null) {
            zLJFF = backendWorkerJNI.LJFF(str, str2);
        } else {
            zLJFF = false;
        }
        AbstractC950900ak9 abstractC950900ak92 = this.d;
        if (abstractC950900ak92 != null) {
            abstractC950900ak92.LIZIZ(this);
        }
        return zLJFF;
    }

    public boolean innerLoadFile(byte[] bArr, String str) {
        this.j = str;
        AbstractC950900ak9 abstractC950900ak9 = this.d;
        if (abstractC950900ak9 != null) {
            abstractC950900ak9.LIZLLL(this);
        }
        BackendWorker backendWorker = this.e.LIZJ;
        boolean zLJ = false;
        if (bArr == null) {
            backendWorker.getClass();
        } else if (backendWorker.LIZIZ()) {
            if (backendWorker.LIZJ != null) {
                LLog.e("loadFile more than once in the same runtime current.");
            } else {
                BackendWorkerJNI backendWorkerJNI = backendWorker.LIZ;
                if (backendWorkerJNI != null) {
                    backendWorker.LIZJ = bArr;
                    zLJ = backendWorkerJNI.LJ(bArr, str);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelaxView loadFile finish: ");
        sb.append(toString());
        LLog.i(StringBuilderCache.release(sb));
        AbstractC950900ak9 abstractC950900ak92 = this.d;
        if (abstractC950900ak92 != null) {
            abstractC950900ak92.LIZIZ(this);
        }
        return zLJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0075  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r16, int r17) {
        /*
            Method dump skipped, instructions count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.relax.RelaxView.onMeasure(int, int):void");
    }

    public void callRTSFunction(final String str, final Object obj, C1I0I c1i0i) {
        LIZ(new Runnable() { // from class: X.1Hzv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BackendWorker backendWorker = this.c.e.LIZJ;
                String str2 = str;
                Object obj2 = obj;
                if (backendWorker.LIZIZ() && backendWorker.LIZ != null) {
                    byte[] bArrLIZ = backendWorker.LIZ.LIZ(str2, C1780420wK5.LIZIZ(obj2));
                    if (bArrLIZ != null) {
                        C1780420wK5.LIZ(ByteBuffer.wrap(bArrLIZ));
                    }
                }
            }
        });
    }

    public RelaxView(Context context, boolean z, boolean z2) {
        super(context);
        this.n = true;
        this.o = -1;
        this.p = -1;
        this.s = new C1I0G(this);
        this.f8323t = null;
        this.u = null;
        this.v = null;
        LIZIZ(context, z, z2);
    }

    public final void LIZIZ(Context context, boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelaxView init: ");
        sb.append(toString());
        LLog.i(StringBuilderCache.release(sb));
        this.a = System.currentTimeMillis();
        this.f = new C14RY(context, this);
        initGlobal(context.getApplicationContext());
        try {
            try {
                NativeModuleRegistry.registerFunction("echo", ModuleEcho.class);
                NativeModuleRegistry.registerFunction(PerformerBox.TYPE, PerformanceCollector.class);
                NativeModuleRegistry.registerFunction("network", ModuleNetworkAndroid.class);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } catch (Throwable th) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ModuleManager init error: ");
            sb2.append(th);
            LLog.e(StringBuilderCache.release(sb2));
        }
        this.h = new ArrayList();
        this.n = z2;
        if (z) {
            if (z2) {
                C1096730eXM c1096730eXM = C1096740eXN.LIZ;
                Context context2 = getContext();
                c1096730eXM.getClass();
                this.e = new RelaxEngine(context2);
            } else {
                this.f8322m = new CountDownLatch(1);
                final C1096730eXM c1096730eXM2 = C1096740eXN.LIZ;
                final Context context3 = getContext();
                final C1I0H c1i0h = new C1I0H(this);
                c1096730eXM2.LIZ.post(new Runnable() { // from class: X.1I08
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1096750eXO interfaceC1096750eXO = c1i0h;
                        C1096730eXM c1096730eXM3 = c1096730eXM2;
                        Context context4 = context3;
                        c1096730eXM3.getClass();
                        C1I0H c1i0h2 = (C1I0H) interfaceC1096750eXO;
                        c1i0h2.LIZ.e = new RelaxEngine(context4);
                        c1i0h2.LIZ.f8322m.countDown();
                    }
                });
            }
        }
        C2292511Eha c2292511EhaLIZ = UIRenderRegistry.LIZ.get(getRenderType()).LIZ(getContext(), this.f8323t);
        this.c = c2292511EhaLIZ;
        c2292511EhaLIZ.getClass();
        RelaxUIBody relaxUIBodyLIZIZ = this.c.LIZIZ(context, this.f8323t);
        this.b = relaxUIBodyLIZIZ;
        addView(relaxUIBodyLIZIZ, -1, x);
        AbstractC950900ak9 abstractC950900ak9 = this.d;
        if (abstractC950900ak9 != null) {
            abstractC950900ak9.LIZ(this);
        }
        this.i = false;
    }

    @Override // android.view.View
    public final void onSizeChanged(final int i, final int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        final int i5 = this.q;
        final int i6 = this.r;
        if (!this.i) {
            LIZ(new Runnable() { // from class: X.1I01
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RelaxEngine relaxEngine = this.e.e;
                    int i7 = i;
                    int i8 = i5;
                    int i9 = i2;
                    int i10 = i6;
                    if (relaxEngine.LIZJ.LIZIZ() && relaxEngine.LIZIZ != null) {
                        C1I06 c1i06 = relaxEngine.LIZLLL;
                        if (c1i06.LJI != i7 || c1i06.LJII != i9 || c1i06.LJIIIIZZ != i8 || c1i06.LJIIIZ != i10) {
                            c1i06.LJI = i7;
                            c1i06.LJII = i9;
                            c1i06.LJIIIIZZ = i8;
                            c1i06.LJIIIZ = i10;
                            relaxEngine.LIZ(false);
                        }
                    }
                }
            });
        }
        AbstractC950900ak9 abstractC950900ak9 = this.d;
        if (abstractC950900ak9 != null) {
            abstractC950900ak9.LIZJ(this);
        }
    }

    public RelaxView(Context context, UIRenderRegistry.RenderType renderType, Object obj, boolean z, boolean z2) {
        super(context);
        this.n = true;
        this.o = -1;
        this.p = -1;
        this.s = new C1I0G(this);
        this.f8323t = null;
        this.u = null;
        this.v = null;
        this.v = renderType;
        this.f8323t = obj;
        LIZIZ(context, z, z2);
    }
}
