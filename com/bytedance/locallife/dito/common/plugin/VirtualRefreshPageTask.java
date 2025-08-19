package com.bytedance.locallife.dito.common.plugin;

import X.C1908520zeh;
import X.C1916390zrO;
import X.C1917580ztJ;
import X.C1917740ztZ;
import X.C1CYS;
import X.C1ICV;
import X.C1ICZ;
import X.C2219611BnI;
import X.C2383521ICd;
import X.InterfaceC1917640ztP;
import Y.ATListenerS633S0100000_27;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.concurrent.TimersKt;
import kotlin.jvm.internal.ALambdaS136S0201000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class VirtualRefreshPageTask implements Runnable, Observer<C1908520zeh> {
    public CallbackRunnable _d_p;
    public final DitoFragment a;
    public final C1CYS b;
    public final C1ICV c;
    public final InterfaceC1917640ztP d;
    public final C2383521ICd e;
    public final String f;
    public boolean g;
    public volatile AtomicBoolean h;
    public boolean i;
    public DitoFragment j;
    public final String k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final Timer f7969m;
    public boolean n;
    public final TransmitHandler o;
    public final Lazy p;

    public final boolean isRunning() {
        if (!this.h.get() && !this.g) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        if (this.g) {
            return;
        }
        this.g = true;
        Timer timer = this.f7969m;
        if (timer != null) {
            timer.cancel();
        }
        C1ICV c1icv = this.c;
        if (c1icv != null) {
            c1icv.onCancel();
        }
        LIZLLL(this, "user cancel", null, 4, 2);
    }

    public final void LJI() {
        if (!this.b.LIZIZ) {
            return;
        }
        ViewGroup viewGroupLJ = ((C1ICZ) this.p.getValue()).LJ(this.a);
        ALambdaS883S0100000_52 aLambdaS883S0100000_52 = new ALambdaS883S0100000_52(this, 42);
        if (viewGroupLJ != null) {
            DmtLoadingLayout dmtLoadingLayout = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLJ, R.id.t0i);
            if (dmtLoadingLayout == null) {
                Context context = viewGroupLJ.getContext();
                if (context != null) {
                    dmtLoadingLayout = new DmtLoadingLayout(context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtLoadingLayout, new FrameLayout.LayoutParams(-1, -1));
                    dmtLoadingLayout.setId(R.id.t0i);
                    SceneContextHookUtil.setViewInvokePoint(dmtLoadingLayout, "com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask.showVirtualPageRefreshLoading()");
                    viewGroupLJ.addView(dmtLoadingLayout);
                } else {
                    return;
                }
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtLoadingLayout, new ATListenerS633S0100000_27(aLambdaS883S0100000_52, 1));
            dmtLoadingLayout.setVisibility(0);
        }
    }

    public final String toString() {
        return "VirtualRefreshPageTask(currentFra=" + this.a + ", param=" + this.b + ", stateChangeListener=" + this.c + ", result=" + this.d + ", isCancelled=" + this.g + ", isDone=" + this.h.get() + ", targetFra=" + this.j + ", schema='" + this.k + "', timeoutMill=" + this.l + ", timeOutTimer=" + this.f7969m + ", hasTimeOut=" + this.n + ')';
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0081 A[Catch: all -> 0x008d, TryCatch #1 {all -> 0x008d, blocks: (B:3:0x000f, B:11:0x007d, B:14:0x0087, B:13:0x0081, B:10:0x0063, B:5:0x001b, B:7:0x0041, B:8:0x0049), top: B:23:0x000f, inners: #0 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r13 = this;
            java.lang.String r7 = "java/lang/Throwable"
            java.lang.String r6 = "ru"
            java.lang.String r5 = "c.b.lo.dit.com.plu.vir1"
            java.lang.String r2 = "1"
            X.1ICd r0 = r13.e
            r0.LIZ()
            r4 = 4
            r3 = 0
            r13.LJI()     // Catch: java.lang.Throwable -> L8d
            com.bytedance.locallife.dito.core.DitoFragment r0 = r13.a     // Catch: java.lang.Throwable -> L8d
            android.content.Context r11 = r0.getContext()     // Catch: java.lang.Throwable -> L8d
            r9 = 0
            if (r11 == 0) goto L81
            android.os.Bundle r8 = new android.os.Bundle     // Catch: java.lang.Throwable -> L62
            r8.<init>()     // Catch: java.lang.Throwable -> L62
            X.16JH r10 = new X.16JH     // Catch: java.lang.Throwable -> L62
            r10.<init>(r3, r3, r8)     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = r13.k     // Catch: java.lang.Throwable -> L62
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L62
            android.net.Uri$Builder r1 = r0.buildUpon()     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = "is_refresh_page"
            android.net.Uri$Builder r12 = r1.appendQueryParameter(r0, r2)     // Catch: java.lang.Throwable -> L62
            java.lang.String r1 = "virtual_refresh_id"
            java.lang.String r0 = r13.f     // Catch: java.lang.Throwable -> L62
            android.net.Uri$Builder r12 = r12.appendQueryParameter(r1, r0)     // Catch: java.lang.Throwable -> L62
            X.1ICV r1 = r13.c     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L49
            java.lang.String r0 = "targetSchemaBuilder"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)     // Catch: java.lang.Throwable -> L62
            r1.q1(r12, r8)     // Catch: java.lang.Throwable -> L62
        L49:
            kotlin.Lazy r0 = r13.p     // Catch: java.lang.Throwable -> L62
            java.lang.Object r8 = r0.getValue()     // Catch: java.lang.Throwable -> L62
            X.1ICZ r8 = (X.C1ICZ) r8     // Catch: java.lang.Throwable -> L62
            android.net.Uri r0 = r12.build()     // Catch: java.lang.Throwable -> L62
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = "targetSchemaBuilder.build().toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L62
            r8.LIZLLL(r11, r1, r10)     // Catch: java.lang.Throwable -> L62
            goto L7d
        L62:
            r8 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r5, r6, r7, r2)     // Catch: java.lang.Throwable -> L8d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = "open route error:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = r8.getMessage()     // Catch: java.lang.Throwable -> L8d
            r1.append(r0)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L8d
            LIZLLL(r13, r0, r8, r3, r4)     // Catch: java.lang.Throwable -> L8d
        L7d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8d
            if (r0 != 0) goto L87
        L81:
            java.lang.String r1 = "current page has no context"
            r0 = 6
            LIZLLL(r13, r1, r9, r3, r0)     // Catch: java.lang.Throwable -> L8d
        L87:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8d
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L8d
            goto L98
        L8d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L98:
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r2 == 0) goto Lb1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "unknown exception,"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            LIZLLL(r13, r0, r2, r3, r4)
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask.run():void");
    }

    public final boolean LIZIZ(FragmentActivity fragmentActivity) {
        Intent intent;
        Bundle extras;
        String string;
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null && (extras = intent.getExtras()) != null && (string = extras.getString("virtual_refresh_id")) != null) {
            return string.equals(this.f);
        }
        return false;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String str;
        C1ICV c1icv;
        String message;
        C1908520zeh c1908520zeh = (C1908520zeh) obj;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("====>onChanged:");
        if (c1908520zeh != null) {
            str = c1908520zeh.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1916390zrO.e("VirtualRefreshPage", StringBuilderCache.release(sb));
        if (isRunning()) {
            DitoFragment ditoFragment = this.j;
            if (ditoFragment != null && c1908520zeh != null) {
                if (Intrinsics.areEqual(c1908520zeh.LIZ, "REQUEST_COMPLETE") || ((c1icv = this.c) != null && c1icv.aR(ditoFragment, c1908520zeh))) {
                    LIZJ(ditoFragment, 0);
                } else if (c1908520zeh.LIZ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("target page error:");
                    Throwable th = c1908520zeh.LIZJ;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb2.append(message);
                    LIZLLL(this, StringBuilderCache.release(sb2), null, 0, 6);
                }
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            LIZLLL(this, "target page is null", null, 0, 6);
        }
    }

    public final void LIZJ(DitoFragment ditoFragment, int i) {
        Object objCreateFailure;
        try {
            this.e.LIZIZ();
            if (this.a.isVisible()) {
                ALambdaS136S0201000_52 aLambdaS136S0201000_52 = new ALambdaS136S0201000_52(this, ditoFragment, i, 1);
                C1ICV c1icv = this.c;
                if (c1icv != null && !c1icv.Me(this.a, ditoFragment, i, aLambdaS136S0201000_52)) {
                    aLambdaS136S0201000_52.invoke();
                }
            } else {
                LIZLLL(this, "source page not visible", null, 0, 6);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.plu.vir1", "ocom10", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LIZLLL(this, "onComplete Error", thM1869exceptionOrNullimpl, 0, 4);
        }
    }

    public final void LJFF(final DitoFragment newFra, final boolean z) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(newFra, "newFra");
        try {
            objCreateFailure = Boolean.valueOf(this.o.post(new Runnable() { // from class: X.0zta
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VirtualRefreshPageTask virtualRefreshPageTask = this.a;
                    DitoFragment ditoFragment = newFra;
                    virtualRefreshPageTask.j = ditoFragment;
                    C1ICV c1icv = virtualRefreshPageTask.c;
                    if (c1icv != null) {
                        c1icv.fV(ditoFragment, z);
                    }
                    newFra.PV().LJJIJIIJI().observe(newFra, this.a);
                }
            }));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.plu.vir1", "onTargetFragmentCreate$dito_common_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTargetPageCreate error:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            LIZLLL(this, StringBuilderCache.release(sb), thM1869exceptionOrNullimpl, 0, 4);
        }
    }

    public final void LJ(final boolean z, final int i, final String str) {
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("======>dispatchResult,success:");
        sb.append(z);
        sb.append(",resultFrom:");
        sb.append(i);
        sb.append(",msg:");
        sb.append(str);
        sb.append(",stack:");
        sb.append(Log.getStackTraceString(new Throwable()));
        c1916390zrO.d("VirtualRefreshPage", StringBuilderCache.release(sb));
        if (this.i) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refresh page has already dispatch result");
            sb2.append(this);
            c1916390zrO.e("VirtualRefreshPage", StringBuilderCache.release(sb2));
            return;
        }
        this.i = true;
        this.o.post(new Runnable() { // from class: X.0ztT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                DmtLoadingLayout dmtLoadingLayout;
                DitoDataCenter ditoDataCenterPV;
                C1910980zif<C1908520zeh> c1910980zifLJJIJIIJI;
                Timer timer;
                if (i != 1 && (timer = this.f7969m) != null) {
                    timer.cancel();
                }
                DitoFragment ditoFragment = this.j;
                if (ditoFragment != null && (ditoDataCenterPV = ditoFragment.PV()) != null && (c1910980zifLJJIJIIJI = ditoDataCenterPV.LJJIJIIJI()) != null) {
                    c1910980zifLJJIJIIJI.removeObserver(this);
                }
                VirtualRefreshPageTask virtualRefreshPageTask = this;
                if (virtualRefreshPageTask.b.LIZIZ && (view = virtualRefreshPageTask.a.getView()) != null && (dmtLoadingLayout = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t0i)) != null) {
                    dmtLoadingLayout.setVisibility(8);
                }
                this.e.LIZJ();
                InterfaceC1917640ztP interfaceC1917640ztP = this.d;
                if (interfaceC1917640ztP != null) {
                    C1917610ztM c1917610ztM = new C1917610ztM(z ? 1 : 0, str);
                    int i2 = i;
                    VirtualRefreshPageTask virtualRefreshPageTask2 = this;
                    c1917610ztM.LJFF = i2;
                    Map<String, Object> mapLIZLLL = c1917610ztM.LIZLLL();
                    if (mapLIZLLL != null) {
                        mapLIZLLL.put("result_from", Integer.valueOf(i2));
                    }
                    String str2 = virtualRefreshPageTask2.k;
                    c1917610ztM.LJII = str2;
                    Map<String, Object> mapLIZLLL2 = c1917610ztM.LIZLLL();
                    if (mapLIZLLL2 != null) {
                        mapLIZLLL2.put("page_url", str2);
                    }
                    C2383521ICd c2383521ICd = virtualRefreshPageTask2.e;
                    c1917610ztM.LJI = c2383521ICd;
                    Map<String, Object> mapLIZLLL3 = c1917610ztM.LIZLLL();
                    if (mapLIZLLL3 != null) {
                        mapLIZLLL3.put("metrics", c2383521ICd);
                    }
                    interfaceC1917640ztP.LIZ(c1917610ztM);
                }
            }
        });
    }

    public VirtualRefreshPageTask(DitoFragment currentFra, C1CYS param, C1917740ztZ c1917740ztZ, C1917580ztJ c1917580ztJ) {
        C2383521ICd c2383521ICd = new C2383521ICd(System.currentTimeMillis());
        Intrinsics.checkNotNullParameter(currentFra, "currentFra");
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = currentFra;
        this.b = param;
        this.c = c1917740ztZ;
        this.d = c1917580ztJ;
        this.e = c2383521ICd;
        this.f = String.valueOf(System.currentTimeMillis());
        this.h = new AtomicBoolean(false);
        this.k = param.LIZ;
        long j = param.LIZJ;
        this.l = j;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VirtualRefreshPageTask_<init>_mainHandler");
        this.o = transmitHandler;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 43));
        FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.1ICb
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentDestroyed(fm, f);
                if (Intrinsics.areEqual(f, this.a.a)) {
                    C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("======>onFragmentDestroyed,isRunning:");
                    sb.append(this.a.isRunning());
                    c1916390zrO.d("VirtualRefreshPage", StringBuilderCache.release(sb));
                    if (this.a.isRunning()) {
                        this.a.LIZ();
                    }
                    FragmentManager fragmentManagerLIZ = C2219611BnI.LIZ(this.a.a);
                    if (fragmentManagerLIZ != null) {
                        fragmentManagerLIZ.unregisterFragmentLifecycleCallbacks(this);
                    }
                }
            }
        };
        if (j > 0) {
            Timer timer = TimersKt.timer(null, false);
            timer.schedule(new TransmitTimerTask() { // from class: X.1ICU
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        LIZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                public final void LIZ() {
                    final VirtualRefreshPageTask virtualRefreshPageTask = this.b;
                    if (virtualRefreshPageTask.n) {
                        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("refresh page has already timeout ,");
                        sb.append(virtualRefreshPageTask);
                        c1916390zrO.e("VirtualRefreshPage", StringBuilderCache.release(sb));
                        return;
                    }
                    virtualRefreshPageTask.n = true;
                    C1ICV c1icv = virtualRefreshPageTask.c;
                    if (c1icv != null) {
                        c1icv.mj();
                    }
                    virtualRefreshPageTask.o.post(new Runnable() { // from class: X.1ICY
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (virtualRefreshPageTask.h.get()) {
                                C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("refresh page has already done ,");
                                sb2.append(virtualRefreshPageTask);
                                c1916390zrO2.w("VirtualRefreshPage", StringBuilderCache.release(sb2));
                                return;
                            }
                            VirtualRefreshPageTask virtualRefreshPageTask2 = virtualRefreshPageTask;
                            if (virtualRefreshPageTask2.b.LIZLLL) {
                                DitoFragment ditoFragment = virtualRefreshPageTask2.j;
                                if (ditoFragment != null) {
                                    virtualRefreshPageTask2.LIZJ(ditoFragment, 1);
                                    if (Unit.INSTANCE != null) {
                                        return;
                                    }
                                }
                                VirtualRefreshPageTask.LIZLLL(virtualRefreshPageTask, "target page not create yet", null, 1, 2);
                                return;
                            }
                            VirtualRefreshPageTask.LIZLLL(virtualRefreshPageTask2, "timeout called", null, 1, 2);
                        }
                    });
                }
            }, 0L, j);
            this.f7969m = timer;
        }
        FragmentManager fragmentManagerLIZ = C2219611BnI.LIZ(currentFra);
        if (fragmentManagerLIZ != null) {
            fragmentManagerLIZ.registerFragmentLifecycleCallbacks(fragmentLifecycleCallbacks, false);
        }
    }

    public static void LIZLLL(final VirtualRefreshPageTask virtualRefreshPageTask, final String str, final Throwable th, final int i, int i2) {
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            i = 3;
        }
        if (virtualRefreshPageTask.h.compareAndSet(false, true)) {
            virtualRefreshPageTask.o.post(new Runnable() { // from class: X.1ICW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure;
                    VirtualRefreshPageTask virtualRefreshPageTask2 = this.a;
                    String str2 = str;
                    Throwable th2 = th;
                    int i3 = i;
                    try {
                        ((C1ICZ) virtualRefreshPageTask2.p.getValue()).LIZJ();
                        C1ICV c1icv = virtualRefreshPageTask2.c;
                        if (c1icv != null) {
                            c1icv.b0(i3, str2, th2);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("error:");
                        sb.append(str2);
                        sb.append(",param:");
                        sb.append(virtualRefreshPageTask2.b);
                        sb.append(",stack trace:\n");
                        sb.append(Log.getStackTraceString(th2));
                        virtualRefreshPageTask2.LJ(false, i3, StringBuilderCache.release(sb));
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.lo.dit.com.plu.VirtualRefreshPageTask$onFailed$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        VirtualRefreshPageTask virtualRefreshPageTask3 = this.a;
                        int i4 = i;
                        Throwable th4 = th;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("error:");
                        sb2.append(thM1869exceptionOrNullimpl.getMessage());
                        sb2.append(",param:");
                        sb2.append(virtualRefreshPageTask3.b);
                        sb2.append(",onFailed error,stack trace:\n");
                        sb2.append(Log.getStackTraceString(th4));
                        virtualRefreshPageTask3.LJ(false, i4, StringBuilderCache.release(sb2));
                    }
                }
            });
        }
    }
}
