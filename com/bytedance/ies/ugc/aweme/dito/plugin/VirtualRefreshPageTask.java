package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C16JI;
import X.C1908530zei;
import X.C1910940zib;
import X.C1916670zrq;
import X.C1917690ztU;
import X.C1917700ztV;
import X.C1917730ztY;
import X.C1CYR;
import X.C1ICT;
import X.C1ICX;
import X.C2219601BnH;
import X.C2383511ICc;
import X.InterfaceC1917710ztW;
import Y.ATListenerS633S0100000_27;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.ugc.aweme.dito.base.AwemeDitoBaseActivity;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.ies.ugc.aweme.dito.plugin.VirtualRefreshPageTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS136S0201000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.ALambdaS94S0210000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class VirtualRefreshPageTask implements Runnable, Observer<C1908530zei> {
    public CallbackRunnable _d_p;
    public final DitoFragment a;
    public final C1CYR b;
    public final C1ICT c;
    public final InterfaceC1917710ztW d;
    public final C2383511ICc e;
    public final String f;
    public boolean g;
    public volatile AtomicBoolean h;
    public boolean i;
    public DitoFragment j;
    public final String k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final Timer f7672m;
    public boolean n;
    public final Lazy o;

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
        Timer timer = this.f7672m;
        if (timer != null) {
            timer.cancel();
        }
        C1ICT c1ict = this.c;
        if (c1ict != null) {
            c1ict.onCancel();
        }
        LIZLLL(this, "user cancel", null, 4, 2);
    }

    public final void LJI() {
        if (!this.b.LIZIZ) {
            return;
        }
        ViewGroup viewGroupLJ = ((C1ICX) this.o.getValue()).LJ(this.a);
        ALambdaS883S0100000_52 aLambdaS883S0100000_52 = new ALambdaS883S0100000_52(this, 36);
        if (viewGroupLJ != null) {
            DmtLoadingLayout dmtLoadingLayout = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLJ, R.id.t0i);
            if (dmtLoadingLayout == null) {
                Context context = viewGroupLJ.getContext();
                if (context != null) {
                    dmtLoadingLayout = new DmtLoadingLayout(context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtLoadingLayout, new FrameLayout.LayoutParams(-1, -1));
                    dmtLoadingLayout.setId(R.id.t0i);
                    SceneContextHookUtil.setViewInvokePoint(dmtLoadingLayout, "com.bytedance.ies.ugc.aweme.dito.plugin.VirtualRefreshPageTask.showVirtualPageRefreshLoading()");
                    viewGroupLJ.addView(dmtLoadingLayout);
                } else {
                    return;
                }
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtLoadingLayout, new ATListenerS633S0100000_27(aLambdaS883S0100000_52, 0));
            dmtLoadingLayout.setVisibility(0);
        }
    }

    public final String toString() {
        return "VirtualRefreshPageTask(currentFra=" + this.a + ", param=" + this.b + ", stateChangeListener=" + this.c + ", result=" + this.d + ", isCancelled=" + this.g + ", isDone=" + this.h.get() + ", targetFra=" + this.j + ", schema='" + this.k + "', timeoutMill=" + this.l + ", timeOutTimer=" + this.f7672m + ", hasTimeOut=" + this.n + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCreateFailure;
        this.e.LIZ();
        try {
            LJI();
            Context context = this.a.getContext();
            if (context != null) {
                try {
                    Bundle bundle = new Bundle();
                    C16JI c16ji = new C16JI(0, 0, bundle);
                    Uri.Builder builderAppendQueryParameter = Uri.parse(this.k).buildUpon().appendQueryParameter("is_refresh_page", ProfileManager.VERSION).appendQueryParameter("virtual_refresh_id", this.f);
                    C1ICT c1ict = this.c;
                    if (c1ict != null) {
                        Intrinsics.checkNotNull(builderAppendQueryParameter);
                        c1ict.q1(builderAppendQueryParameter, bundle);
                    }
                    C1ICX c1icx = (C1ICX) this.o.getValue();
                    String string = builderAppendQueryParameter.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    c1icx.LJFF(context, string, c16ji);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.plu.vir1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open route error:");
                    sb.append(th.getMessage());
                    LIZLLL(this, StringBuilderCache.release(sb), th, 0, 4);
                }
            } else {
                LIZLLL(this, "current page has no context", null, 0, 6);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.dit.plu.vir1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unknown exception,");
            sb2.append(thM1869exceptionOrNullimpl);
            LIZLLL(this, StringBuilderCache.release(sb2), thM1869exceptionOrNullimpl, 0, 4);
        }
    }

    public final boolean LIZIZ(AwemeDitoBaseActivity awemeDitoBaseActivity) {
        Intent intent;
        Bundle extras;
        String string;
        if (awemeDitoBaseActivity != null && (intent = awemeDitoBaseActivity.getIntent()) != null && (extras = intent.getExtras()) != null && (string = extras.getString("virtual_refresh_id")) != null) {
            return string.equals(this.f);
        }
        return false;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String str;
        C1ICT c1ict;
        String message;
        C1908530zei c1908530zei = (C1908530zei) obj;
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("====>onChanged:");
        if (c1908530zei != null) {
            str = c1908530zei.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1916670zrq.e("VirtualRefreshPage", StringBuilderCache.release(sb));
        if (isRunning()) {
            DitoFragment ditoFragment = this.j;
            if (ditoFragment != null && c1908530zei != null) {
                if (Intrinsics.areEqual(c1908530zei.LIZ, "REQUEST_COMPLETE") || ((c1ict = this.c) != null && c1ict.Yu(ditoFragment, c1908530zei))) {
                    LIZJ(ditoFragment, 0);
                } else if (c1908530zei.LIZ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("target page error:");
                    Throwable th = c1908530zei.LIZJ;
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
                ALambdaS136S0201000_52 aLambdaS136S0201000_52 = new ALambdaS136S0201000_52(this, ditoFragment, i, 0);
                C1ICT c1ict = this.c;
                if (c1ict != null && !c1ict.zE(this.a, ditoFragment, i, aLambdaS136S0201000_52)) {
                    aLambdaS136S0201000_52.invoke();
                }
            } else {
                LIZLLL(this, "source page not visible", null, 0, 6);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.plu.vir1", "ocom10", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LIZLLL(this, "onComplete Error", thM1869exceptionOrNullimpl, 0, 4);
        }
    }

    public final void LJFF(DitoFragment newFra, boolean z) {
        VirtualRefreshPageTask virtualRefreshPageTaskCreateFailure;
        Intrinsics.checkNotNullParameter(newFra, "newFra");
        try {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS94S0210000_37(this, newFra, z, 1));
            virtualRefreshPageTaskCreateFailure = this;
            Result.m1866constructorimpl(virtualRefreshPageTaskCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.plu.vir1", "onTargetFragmentCreate$poi_service_release", "java/lang/Throwable", ProfileManager.VERSION);
            virtualRefreshPageTaskCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(virtualRefreshPageTaskCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(virtualRefreshPageTaskCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTargetPageCreate error:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            LIZLLL(this, StringBuilderCache.release(sb), thM1869exceptionOrNullimpl, 0, 4);
        }
    }

    public final void LJ(final boolean z, final int i, final String str) {
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("======>dispatchResult,success:");
        sb.append(z);
        sb.append(",resultFrom:");
        sb.append(i);
        sb.append(",msg:");
        sb.append(str);
        sb.append(",stack:");
        sb.append(Log.getStackTraceString(new Throwable()));
        c1916670zrq.d("VirtualRefreshPage", StringBuilderCache.release(sb));
        if (this.i) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refresh page has already dispatch result");
            sb2.append(this);
            c1916670zrq.e("VirtualRefreshPage", StringBuilderCache.release(sb2));
            return;
        }
        this.i = true;
        MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.dito.plugin.VirtualRefreshPageTask$onResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                View view;
                DmtLoadingLayout dmtLoadingLayout;
                DitoDataCenter ditoDataCenterOV;
                C1910940zib<C1908530zei> c1910940zibLJJIJIIJI;
                Timer timer;
                if (i != 1 && (timer = this.f7672m) != null) {
                    timer.cancel();
                }
                DitoFragment ditoFragment = this.j;
                if (ditoFragment != null && (ditoDataCenterOV = ditoFragment.OV()) != null && (c1910940zibLJJIJIIJI = ditoDataCenterOV.LJJIJIIJI()) != null) {
                    c1910940zibLJJIJIIJI.removeObserver(this);
                }
                VirtualRefreshPageTask virtualRefreshPageTask = this;
                if (virtualRefreshPageTask.b.LIZIZ && (view = virtualRefreshPageTask.a.getView()) != null && (dmtLoadingLayout = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t0i)) != null) {
                    dmtLoadingLayout.setVisibility(8);
                }
                this.e.LIZJ();
                InterfaceC1917710ztW interfaceC1917710ztW = this.d;
                if (interfaceC1917710ztW != null) {
                    C1917700ztV c1917700ztV = new C1917700ztV(z ? 1 : 0, str);
                    int i2 = i;
                    VirtualRefreshPageTask virtualRefreshPageTask2 = this;
                    c1917700ztV.LJFF = i2;
                    Map<String, Object> mapLIZJ = c1917700ztV.LIZJ();
                    if (mapLIZJ != null) {
                        mapLIZJ.put("result_from", Integer.valueOf(i2));
                    }
                    String str2 = virtualRefreshPageTask2.k;
                    c1917700ztV.LJII = str2;
                    Map<String, Object> mapLIZJ2 = c1917700ztV.LIZJ();
                    if (mapLIZJ2 != null) {
                        mapLIZJ2.put("page_url", str2);
                    }
                    C2383511ICc c2383511ICc = virtualRefreshPageTask2.e;
                    c1917700ztV.LJI = c2383511ICc;
                    Map<String, Object> mapLIZJ3 = c1917700ztV.LIZJ();
                    if (mapLIZJ3 != null) {
                        mapLIZJ3.put("metrics", c2383511ICc);
                    }
                    interfaceC1917710ztW.LIZ(c1917700ztV);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public VirtualRefreshPageTask(DitoFragment currentFra, C1CYR param, C1917730ztY c1917730ztY, C1917690ztU c1917690ztU) {
        C2383511ICc c2383511ICc = new C2383511ICc(System.currentTimeMillis());
        Intrinsics.checkNotNullParameter(currentFra, "currentFra");
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = currentFra;
        this.b = param;
        this.c = c1917730ztY;
        this.d = c1917690ztU;
        this.e = c2383511ICc;
        this.f = String.valueOf(System.currentTimeMillis());
        this.h = new AtomicBoolean(false);
        this.k = param.LIZ;
        long j = param.LIZJ;
        this.l = j;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 37));
        FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.1ICa
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentDestroyed(fm, f);
                if (Intrinsics.areEqual(f, this.a.a)) {
                    C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("======>onFragmentDestroyed,isRunning:");
                    sb.append(this.a.isRunning());
                    c1916670zrq.d("VirtualRefreshPage", StringBuilderCache.release(sb));
                    if (this.a.isRunning()) {
                        this.a.LIZ();
                    }
                    FragmentManager fragmentManagerLIZ = C2219601BnH.LIZ(this.a.a);
                    if (fragmentManagerLIZ != null) {
                        fragmentManagerLIZ.unregisterFragmentLifecycleCallbacks(this);
                    }
                }
            }
        };
        if (j > 0) {
            Timer timer = TimersKt.timer(null, false);
            timer.schedule(new TransmitTimerTask() { // from class: X.1ICS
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
                    VirtualRefreshPageTask virtualRefreshPageTask = this.b;
                    if (virtualRefreshPageTask.n) {
                        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("refresh page has already timeout ,");
                        sb.append(virtualRefreshPageTask);
                        c1916670zrq.e("VirtualRefreshPage", StringBuilderCache.release(sb));
                        return;
                    }
                    virtualRefreshPageTask.n = true;
                    C1ICT c1ict = virtualRefreshPageTask.c;
                    if (c1ict != null) {
                        c1ict.hm();
                    }
                    MapModeKtxKt.runOnUiThread(virtualRefreshPageTask, 0L, new ALambdaS883S0100000_52(virtualRefreshPageTask, 35));
                }
            }, 0L, j);
            this.f7672m = timer;
        }
        FragmentManager fragmentManagerLIZ = C2219601BnH.LIZ(currentFra);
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
            MapModeKtxKt.runOnUiThread(virtualRefreshPageTask, 0L, new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.dito.plugin.VirtualRefreshPageTask$onFailed$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Object objCreateFailure;
                    VirtualRefreshPageTask virtualRefreshPageTask2 = this.this$0;
                    String str2 = str;
                    Throwable th2 = th;
                    int i3 = i;
                    try {
                        ((C1ICX) virtualRefreshPageTask2.o.getValue()).LIZJ();
                        C1ICT c1ict = virtualRefreshPageTask2.c;
                        if (c1ict != null) {
                            c1ict.b0(i3, str2, th2);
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
                        CatcherTrace.reportThrowable(th3, "c.b.ie.u.aw.dit.plu.VirtualRefreshPageTask$onFailed$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        VirtualRefreshPageTask virtualRefreshPageTask3 = this.this$0;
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
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
