package com.ss.android.ugc.aweme.payment;

import X.C1684710tpi;
import X.C1693920u4Z;
import X.C1694220u53;
import X.C1694230u54;
import X.C1695330u6q;
import X.C1695420u6z;
import X.C1697090u9g;
import X.C1CZ5;
import X.C1CZH;
import X.C1CZK;
import X.C1CZL;
import X.C1CZM;
import X.C1CZN;
import X.C1CZO;
import X.C1CZP;
import X.C1CZQ;
import X.C1CZS;
import X.C1CZT;
import X.C1CZU;
import X.C1CZV;
import X.C1CZW;
import X.C1CZX;
import X.C1CZZ;
import X.C2236651CZg;
import X.C2236691CZk;
import X.C2236731CZo;
import X.C909680Zff;
import X.C960790b06;
import X.C960800b07;
import X.InterfaceC1685090tqK;
import X.InterfaceC1697150u9m;
import X.InterfaceC2236631CZe;
import X.InterfaceC8180031j;
import X.InterfaceC8181031k;
import Y.AConsumerS128S0100000_41;
import android.app.Activity;
import android.content.Context;
import android.net.TrafficStats;
import android.view.View;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.payment.PaymentBusinessManager;
import com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider;
import com.ss.android.ugc.aweme.payment.experiment.PaymentMonitorStrategySetting;
import com.ss.android.ugc.aweme.payment.model.DeliveryResponse;
import com.ss.android.ugc.aweme.payment.model.PreviewConfig;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PaymentBusinessManager implements InterfaceC1685090tqK, InterfaceC2236631CZe {
    public final C1695330u6q LIZ;
    public final String LIZIZ;
    public final WeakReference<Context> LIZJ;
    public final Map<String, String> LIZLLL;
    public C1CZH LJ;
    public final IPaymentInnerService LJFF;
    public final String LJI;
    public Disposable LJII;
    public final HashMap<Class<? extends C1CZL>, C1CZL> LJIIIIZZ;
    public final List<C1CZ5> LJIIIZ;
    public final C909680Zff LJIIJ;
    public final C1CZZ LJIIJJI;
    public WeakReference<View> LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;

    @Override // X.InterfaceC1685090tqK
    public final void LJIIJJI() {
        this.LJIILIIL = false;
    }

    @Override // X.InterfaceC2236631CZe
    public final void LJIILL() {
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CZG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1CZH c1czh = this.a.LJ;
                if (c1czh != null) {
                    c1czh.play();
                }
                String str = this.a.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invokePlay: controller=");
                sb.append(this.a.LJ);
                ALog.i(str, StringBuilderCache.release(sb));
            }
        });
    }

    @Override // X.InterfaceC2236631CZe
    public final View LJIILLIIL() {
        WeakReference<View> weakReference = this.LJIIL;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // X.InterfaceC2236621CZd
    public final void LJIJI() {
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CYz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ALog.i(this.a.LJI, "onSendAwardCancelled: ");
                Iterator<C1CZ5> it = this.a.LJIIIZ.iterator();
                while (it.hasNext()) {
                    it.next().LJIJI();
                }
            }
        });
    }

    @Override // X.InterfaceC2236631CZe
    public final void LJJIIZ() {
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CZI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1CZH c1czh = this.a.LJ;
                if (c1czh != null) {
                    c1czh.pause();
                }
                String str = this.a.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invokeStop: controller=");
                sb.append(this.a.LJ);
                ALog.i(str, StringBuilderCache.release(sb));
            }
        });
    }

    @Override // X.InterfaceC1685090tqK
    public final boolean LJJIIJZLJL() {
        this.LJIIJ.LIZ().getClass();
        if ((!(r0 instanceof C2236731CZo)) && !this.LJIILJJIL && this.LJIILIIL) {
            return true;
        }
        return false;
    }

    public final void LJJIJ() {
        C1CZO c1czo = (C1CZO) LJJIIZI(C1CZO.class);
        if (c1czo != null) {
            c1czo.LIZIZ("reset");
        }
        C1CZM c1czm = (C1CZM) LJJIIZI(C1CZM.class);
        if (c1czm != null) {
            c1czm.LIZLLL("reset");
        }
    }

    @Override // X.InterfaceC1685090tqK
    public final Map<String, String> getMobParams() {
        Map<String, String> mobParams;
        InterfaceC8181031k interfaceC8181031k = (InterfaceC8181031k) LJJIIZI(InterfaceC8181031k.class);
        if (interfaceC8181031k == null || (mobParams = interfaceC8181031k.getMobParams()) == null) {
            return new LinkedHashMap();
        }
        return mobParams;
    }

    @Override // X.InterfaceC1684520tpP
    public final boolean LIZ() {
        String str = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBlock: current state=");
        sb.append(this.LJIIJ.LIZ().LIZ);
        ALog.i(str, StringBuilderCache.release(sb));
        C2236651CZg c2236651CZgLIZ = this.LJIIJ.LIZ();
        c2236651CZgLIZ.getClass();
        return c2236651CZgLIZ instanceof C2236691CZk;
    }

    @Override // X.InterfaceC1684520tpP
    public final boolean isActive() {
        String str = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isActive: current state is active=");
        this.LJIIJ.LIZ().getClass();
        sb.append(!(r0 instanceof C2236731CZo));
        sb.append(", state=");
        sb.append(this.LJIIJ.LIZ().LIZ);
        ALog.i(str, StringBuilderCache.release(sb));
        this.LJIIJ.LIZ().getClass();
        return !(r0 instanceof C2236731CZo);
    }

    @Override // X.InterfaceC1684510tpO
    public final void onPause() {
        Collection<C1CZL> collectionValues = this.LJIIIIZZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((C1CZL) it.next()).LIZ();
        }
        this.LJIILJJIL = true;
    }

    @Override // X.InterfaceC1684510tpO
    public final void onResume() {
        C1CZP c1czp = (C1CZP) LJJIIZI(C1CZP.class);
        if (c1czp != null) {
            c1czp.LJIIJJI(new ALambdaS879S0100000_48(this, 383));
        }
        Collection<C1CZL> collectionValues = this.LJIIIIZZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((C1CZL) it.next()).LJII();
        }
        this.LJIILJJIL = false;
    }

    @Override // X.InterfaceC1685090tqK
    public final Pair<Long, Long> LJIIZILJ() {
        long jLongValue;
        Function0<Long> function0;
        Long lInvoke;
        Function0<Long> function02;
        Long lInvoke2;
        PreviewConfig previewConfig = this.LIZ.LJFF;
        boolean z = false;
        if (previewConfig != null && previewConfig.LIZ) {
            z = true;
        }
        long jLongValue2 = 0;
        if (z) {
            if (previewConfig != null && (function02 = previewConfig.LIZJ) != null && (lInvoke2 = function02.invoke()) != null) {
                jLongValue = lInvoke2.longValue();
            } else {
                jLongValue = 0;
            }
            Long lValueOf = Long.valueOf(jLongValue);
            PreviewConfig previewConfig2 = this.LIZ.LJFF;
            if (previewConfig2 != null && (function0 = previewConfig2.LIZLLL) != null && (lInvoke = function0.invoke()) != null) {
                jLongValue2 = lInvoke.longValue();
            }
            return new Pair<>(lValueOf, Long.valueOf(jLongValue2));
        }
        return new Pair<>(0L, 0L);
    }

    @Override // X.InterfaceC1684510tpO
    public final void onHide() {
        InterfaceC8180031j interfaceC8180031j;
        ALog.i(this.LJI, "onHide");
        this.LJIIJ.LIZ().getClass();
        if ((!(r0 instanceof C2236731CZo)) && (interfaceC8180031j = (InterfaceC8180031j) LJJIIZI(InterfaceC8180031j.class)) != null) {
            interfaceC8180031j.LJIILJJIL("payment_content_hide", null, null);
        }
        C909680Zff.LIZIZ(this.LJIIJ, new C1CZS());
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJII = null;
        LJIILJJIL(this.LIZ);
        Collection<C1CZL> collectionValues = this.LJIIIIZZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((C1CZL) it.next()).onHide();
        }
    }

    @Override // X.InterfaceC1684510tpO
    public final void release() {
        String str = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release, aid=");
        sb.append(this.LIZ.LIZ);
        ALog.i(str, StringBuilderCache.release(sb));
        Collection<C1CZL> collectionValues = this.LJIIIIZZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((C1CZL) it.next()).release();
        }
        C909680Zff.LIZIZ(this.LJIIJ, new C1CZS());
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJII = null;
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CZJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((ArrayList) this.a.LJIIIZ).clear();
            }
        });
        LJJIJ();
        this.LJFF.LIZLLL(this.LIZ.LIZ, this.LIZIZ);
    }

    public final void LJJIJIIJIL() {
        ALog.i(this.LJI, "startCheckPaymentInfo");
        C1695420u6z c1695420u6z = this.LIZ.LJI;
        if (c1695420u6z == null || !c1695420u6z.LIZ()) {
            C1695330u6q c1695330u6q = this.LIZ;
            if (c1695330u6q.LJII == null && c1695330u6q.LJFF == null) {
                C909680Zff.LIZIZ(this.LJIIJ, new C1CZS());
                LJJIJIIJI(false);
                return;
            }
        }
        ALog.i(this.LJI, "has payment info transition to active");
        C909680Zff.LIZIZ(this.LJIIJ, new C1CZV() { // from class: X.1CZR
        });
        C1CZP c1czp = (C1CZP) LJJIIZI(C1CZP.class);
        if (c1czp != null && c1czp.LJIJJ()) {
            C909680Zff.LIZIZ(this.LJIIJ, new C1CZW());
        } else {
            C1CZM c1czm = (C1CZM) LJJIIZI(C1CZM.class);
            if (c1czm != null && c1czm.LJIJ()) {
                C909680Zff.LIZIZ(this.LJIIJ, new C1CZU());
            } else {
                C1CZO c1czo = (C1CZO) LJJIIZI(C1CZO.class);
                if (c1czo != null && c1czo.LJI()) {
                    C909680Zff.LIZIZ(this.LJIIJ, new C1CZX());
                }
            }
        }
        LJJIJIIJI(true);
    }

    @Override // X.InterfaceC1684510tpO
    public final void onShow() {
        boolean z;
        Map<String, String> linkedHashMap;
        String strRelease;
        this.LJIIJ.LIZ().getClass();
        if (!(!(r0 instanceof C2236731CZo))) {
            C1693920u4Z c1693920u4Z = (C1693920u4Z) PaymentMonitorStrategySetting.LIZIZ.getValue();
            if (c1693920u4Z != null && c1693920u4Z.LIZJ()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Pair[] pairArr = new Pair[1];
                Context context = this.LIZJ.get();
                if (context != null) {
                    context.getApplicationInfo();
                    long totalRxBytes = TrafficStats.getTotalRxBytes() / 1024;
                    if (totalRxBytes == -1) {
                        strRelease = "UNSUPPORTED";
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            long j = ((totalRxBytes - C1CZT.LIZ) * 1000) / (jCurrentTimeMillis - C1CZT.LIZIZ);
                            C1CZT.LIZIZ = jCurrentTimeMillis;
                            C1CZT.LIZ = totalRxBytes;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(j);
                            sb.append(" KB/s");
                            strRelease = StringBuilderCache.release(sb);
                        } catch (ArithmeticException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.ut.net4", "gdowspe1", "java/lang/ArithmeticException", ProfileManager.VERSION);
                            strRelease = "0 KB/s";
                        }
                    }
                } else {
                    strRelease = null;
                }
                pairArr[0] = TuplesKt.to("network_quality", String.valueOf(strRelease));
                linkedHashMap = MapsKt__MapsKt.mutableMapOf(pairArr);
            } else {
                linkedHashMap = new LinkedHashMap<>();
            }
            InterfaceC8180031j interfaceC8180031j = (InterfaceC8180031j) LJJIIZI(InterfaceC8180031j.class);
            if (interfaceC8180031j != null) {
                interfaceC8180031j.LJIILJJIL("payment_content_show", null, linkedHashMap);
            }
        }
        LJJIJIIJIL();
        C1CZP c1czp = (C1CZP) LJJIIZI(C1CZP.class);
        if (c1czp != null) {
            c1czp.LJIIJJI(new ALambdaS879S0100000_48(this, 384));
        }
        Collection<C1CZL> collectionValues = this.LJIIIIZZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((C1CZL) it.next()).onShow();
        }
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJII = Observable.interval(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS932S0100000_48(this, 292), 51));
    }

    @Override // X.InterfaceC1685090tqK
    public final void LJIL(View view) {
        this.LJIIL = new WeakReference<>(view);
    }

    @Override // X.InterfaceC1685090tqK
    public final void LJJIFFI(C1CZH controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LJ = controller;
    }

    @Override // X.InterfaceC1685090tqK
    public final void LIZLLL(final C1CZ5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CZD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1684710tpi c1684710tpiLJIILL;
                if (!((ArrayList) this.a.LJIIIZ).contains(listener)) {
                    ((ArrayList) this.a.LJIIIZ).add(listener);
                    if (this.a.LJIIJ.LIZ() instanceof C2236691CZk) {
                        C1CZE c1cze = (C1CZE) this.a.LJJIIZI(C1CZE.class);
                        if (c1cze != null) {
                            c1684710tpiLJIILL = c1cze.LJIILL();
                        } else {
                            c1684710tpiLJIILL = null;
                        }
                        String str = this.a.LJI;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("addPaidStatusListener: listener=");
                        sb.append(listener);
                        sb.append(", current state is block, callback blockParam=");
                        sb.append(c1684710tpiLJIILL);
                        ALog.i(str, StringBuilderCache.release(sb));
                        if (c1684710tpiLJIILL != null) {
                            listener.LJIILIIL(c1684710tpiLJIILL);
                        }
                    } else if (this.a.LJIIJ.LIZ() instanceof C2236681CZj) {
                        String str2 = this.a.LJI;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("addPaidStatusListener: listener=");
                        sb2.append(listener);
                        sb2.append(", current state is full right");
                        ALog.i(str2, StringBuilderCache.release(sb2));
                        listener.LJFF(new C1694220u53(null, null, null, null, null, null, 0, 254));
                    }
                    listener.LJIILJJIL(this.a.LIZ);
                }
            }
        });
    }

    @Override // X.InterfaceC1685090tqK
    public final void LJ(final boolean z) {
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CZ4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2 = z;
                PaymentBusinessManager paymentBusinessManager = this;
                C1695330u6q c1695330u6q = paymentBusinessManager.LIZ;
                C1670160tSF c1670160tSF = new C1670160tSF(z2, c1695330u6q.LIZ, c1695330u6q.LJ);
                String str = paymentBusinessManager.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshDataSuccess: listeners count=");
                sb.append(((ArrayList) this.LJIIIZ).size());
                sb.append(", params=");
                sb.append(c1670160tSF);
                ALog.i(str, StringBuilderCache.release(sb));
                Iterator<C1CZ5> it = this.LJIIIZ.iterator();
                while (it.hasNext()) {
                    it.next().LJLJJI(c1670160tSF);
                }
            }
        });
    }

    @Override // X.InterfaceC2236621CZd
    public final void LJFF(final C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CZ3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                String str = this.a.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onHasFullRight: listeners count=");
                List<C1CZ5> list = this.a.LJIIIZ;
                if (list != null) {
                    numValueOf = Integer.valueOf(((ArrayList) list).size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", params=");
                sb.append(params);
                ALog.i(str, StringBuilderCache.release(sb));
                List<C1CZ5> list2 = this.a.LJIIIZ;
                C1694220u53 c1694220u53 = params;
                Iterator<C1CZ5> it = list2.iterator();
                while (it.hasNext()) {
                    it.next().LJFF(c1694220u53);
                }
            }
        });
    }

    @Override // X.InterfaceC2236621CZd
    public final void LJI(final Long l) {
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CZ0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<C1CZ5> list = this.a.LJIIIZ;
                Long l2 = l;
                Iterator<C1CZ5> it = list.iterator();
                while (it.hasNext()) {
                    it.next().LJI(l2);
                }
            }
        });
    }

    @Override // X.InterfaceC2236621CZd
    public final void LJII(final C960790b06 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CZ8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<C1CZ5> list = this.a.LJIIIZ;
                C960790b06 c960790b06 = params;
                Iterator<C1CZ5> it = list.iterator();
                while (it.hasNext()) {
                    it.next().LJII(c960790b06);
                }
            }
        });
    }

    @Override // X.InterfaceC2236621CZd
    public final void LJIIJ(final C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CZ6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<C1CZ5> list = this.a.LJIIIZ;
                C960800b07 c960800b07 = params;
                Iterator<C1CZ5> it = list.iterator();
                while (it.hasNext()) {
                    it.next().LJIIJ(c960800b07);
                }
            }
        });
    }

    @Override // X.InterfaceC2236621CZd
    public final void LJIILIIL(final C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CZ1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                String str = this.a.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onBlockShow: listeners count=");
                List<C1CZ5> list = this.a.LJIIIZ;
                if (list != null) {
                    numValueOf = Integer.valueOf(((ArrayList) list).size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", params=");
                sb.append(params);
                ALog.i(str, StringBuilderCache.release(sb));
                List<C1CZ5> list2 = this.a.LJIIIZ;
                C1684710tpi c1684710tpi = params;
                Iterator<C1CZ5> it = list2.iterator();
                while (it.hasNext()) {
                    it.next().LJIILIIL(c1684710tpi);
                }
            }
        });
    }

    @Override // X.InterfaceC2236631CZe
    public final void LJIILJJIL(final C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CYy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                String str = this.a.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateOriginData: listeners count=");
                List<C1CZ5> list = this.a.LJIIIZ;
                if (list != null) {
                    numValueOf = Integer.valueOf(((ArrayList) list).size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                ALog.i(str, StringBuilderCache.release(sb));
                List<C1CZ5> list2 = this.a.LJIIIZ;
                C1695330u6q c1695330u6q = paymentData;
                Iterator<C1CZ5> it = list2.iterator();
                while (it.hasNext()) {
                    it.next().LJIILJJIL(c1695330u6q);
                }
            }
        });
    }

    @Override // X.InterfaceC2236621CZd
    public final void LJJ(final C1694230u54 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CZ7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<C1CZ5> list = this.a.LJIIIZ;
                C1694230u54 c1694230u54 = params;
                Iterator<C1CZ5> it = list.iterator();
                while (it.hasNext()) {
                    it.next().LJJ(c1694230u54);
                }
            }
        });
    }

    @Override // X.InterfaceC2236621CZd
    public final void LJJI(final C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CZ2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str = this.a.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onHasFullRight: listeners count=");
                sb.append(((ArrayList) this.a.LJIIIZ).size());
                sb.append(", params=");
                sb.append(params);
                ALog.i(str, StringBuilderCache.release(sb));
                List<C1CZ5> list = this.a.LJIIIZ;
                C1694220u53 c1694220u53 = params;
                Iterator<C1CZ5> it = list.iterator();
                while (it.hasNext()) {
                    it.next().LJJI(c1694220u53);
                }
            }
        });
    }

    @Override // X.InterfaceC1685090tqK
    public final void LJJII(final C1CZ5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1CZF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((ArrayList) this.a.LJIIIZ).remove(listener);
            }
        });
    }

    @Override // X.InterfaceC1685090tqK
    public final void LIZJ(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        C1CZN c1czn = (C1CZN) LJJIIZI(C1CZN.class);
        if (c1czn != null) {
            c1czn.LIZJ(paymentData);
        }
    }

    @Override // X.InterfaceC1685090tqK
    public final void LJIIL(DeliveryResponse deliveryResponse) {
        Intrinsics.checkNotNullParameter(deliveryResponse, "deliveryResponse");
        C1CZN c1czn = (C1CZN) LJJIIZI(C1CZN.class);
        if (c1czn != null) {
            c1czn.LJ(deliveryResponse);
        }
    }

    @Override // X.InterfaceC1685090tqK
    public final void LJIJJ(C1695330u6q c1695330u6q) {
        boolean z;
        C1CZK c1czk;
        C1695330u6q c1695330u6q2 = this.LIZ;
        C1695420u6z c1695420u6z = c1695330u6q2.LJI;
        if (c1695420u6z != null && c1695420u6z.LJIJ == 1) {
            z = true;
        } else {
            z = false;
        }
        if ((z || (c1695420u6z != null && c1695420u6z.LJIJ == 3)) && c1695330u6q != null) {
            c1695330u6q2.LJI = c1695330u6q.LJI;
        }
        C1695420u6z c1695420u6z2 = c1695330u6q2.LJI;
        if (c1695420u6z2 != null && c1695420u6z2.LJIJ == 3 && (c1czk = (C1CZK) LJJIIZI(C1CZK.class)) != null) {
            c1czk.LJIIIIZZ();
        }
    }

    public final <T extends C1CZL> T LJJIIZI(Class<? extends C1CZL> cls) {
        try {
            if (!this.LJIIIIZZ.containsKey(cls) || this.LJIIIIZZ.get(cls) == null) {
                return null;
            }
            T t2 = (T) this.LJIIIIZZ.get(cls);
            if (t2 != null) {
                return t2;
            }
            throw new RuntimeException("是不是传错东西进来了？ clazz=".concat(cls.getName()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.pay12", "gabi1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJJIJIIJI(boolean z) {
        Activity activity;
        if (!this.LJIILIIL) {
            return;
        }
        Context context = this.LIZJ.get();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null) {
            String str = this.LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setRecordState ");
            sb.append(z);
            sb.append(" start");
            ALog.i(str, StringBuilderCache.release(sb));
            C1CZQ c1czq = (C1CZQ) this.LJFF.LJIIIIZZ(C1CZQ.class);
            if (c1czq != null) {
                c1czq.LJII(activity, z);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        String str2 = this.LJI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setRecordState ");
        sb2.append(z);
        sb2.append(" fail: activity=");
        sb2.append(this.LIZJ.get());
        sb2.append(" not instance of Activity");
        ALog.i(str2, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1685090tqK, X.InterfaceC19517511Hm
    public final void LIZIZ(String eventName, Map<String, String> map) {
        String strKey;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        InterfaceC1697150u9m interfaceC1697150u9mLJI = C1697090u9g.LJI();
        if (interfaceC1697150u9mLJI == null || (strKey = interfaceC1697150u9mLJI.key()) == null) {
            strKey = "";
        }
        InterfaceC8181031k interfaceC8181031k = (InterfaceC8181031k) LJJIIZI(InterfaceC8181031k.class);
        if (interfaceC8181031k != null) {
            interfaceC8181031k.reportEvent(strKey, eventName, map);
        }
    }

    @Override // X.InterfaceC870310XyM
    public final void LJIIIZ(float f, long j) {
        this.LJIIJ.LIZ().getClass();
        if (!(!(r0 instanceof C2236731CZo))) {
            return;
        }
        Collection<C1CZL> collectionValues = this.LJIIIIZZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((C1CZL) it.next()).LJIIL(f, j);
        }
    }

    @Override // X.C1BZY
    public final void LJIJJLI(String eventName, JSONObject category) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(category, "category");
        try {
            Map<String, String> map = this.LIZLLL;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    category.put(entry.getKey(), entry.getValue());
                }
            }
            ApmAgent.monitorEvent(eventName, category, null, null);
            ALog.i(this.LJI, "monitor " + eventName + " success, catogary=" + category);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.pay12", "mo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.i(this.LJI, "monitor " + eventName + " fail, reason=" + thM1869exceptionOrNullimpl.getMessage());
        }
    }

    @Override // X.C1BZY
    public final void LJIIIIZZ(String eventType, Map<String, ? extends Object> map, Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        InterfaceC8180031j interfaceC8180031j = (InterfaceC8180031j) LJJIIZI(InterfaceC8180031j.class);
        if (interfaceC8180031j != null) {
            interfaceC8180031j.LJIILJJIL(eventType, map, map2);
        }
    }

    @Override // X.InterfaceC1685090tqK
    public final void LJIJ(String eventType, String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        InterfaceC8181031k interfaceC8181031k = (InterfaceC8181031k) LJJIIZI(InterfaceC8181031k.class);
        if (interfaceC8181031k != null) {
            interfaceC8181031k.reportEvent(eventType, eventName, map);
        }
    }

    @Override // X.InterfaceC1685090tqK
    public final void LJJIIJ(Map<String, String> logMap, Boolean bool, boolean z, Function1<? super Boolean, Unit> loadCallback) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(loadCallback, "loadCallback");
        C1CZK c1czk = (C1CZK) LJJIIZI(C1CZK.class);
        if (c1czk != null) {
            c1czk.LJIJI(logMap, bool, new ALambdaS932S0100000_48(this, 290), loadCallback);
        }
    }

    @Override // X.InterfaceC1685090tqK
    public final void LJJIII(Map<String, String> logMap, Boolean bool, boolean z, Function1<? super Boolean, Unit> loadCallback) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(loadCallback, "loadCallback");
        C1CZK c1czk = (C1CZK) LJJIIZI(C1CZK.class);
        if (c1czk != null) {
            c1czk.LJIIZILJ(logMap, bool, z, new ALambdaS932S0100000_48(this, 289), loadCallback);
        }
    }

    public PaymentBusinessManager(C1695330u6q paymentData, String entranceKey, WeakReference<Context> activity, Map<String, String> map, C1CZH c1czh, IPaymentInnerService innerService) {
        Context context;
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        Intrinsics.checkNotNullParameter(entranceKey, "entranceKey");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(innerService, "innerService");
        this.LIZ = paymentData;
        this.LIZIZ = entranceKey;
        this.LIZJ = activity;
        this.LIZLLL = map;
        this.LJ = c1czh;
        this.LJFF = innerService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentBusinessManager[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(paymentData.LIZ);
        sb.append("][");
        sb.append(paymentData.LIZLLL);
        sb.append("][");
        sb.append(entranceKey);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        this.LJI = strRelease;
        this.LJIIIIZZ = new HashMap<>();
        this.LJIIIZ = new ArrayList();
        C909680Zff c909680Zff = new C909680Zff();
        this.LJIIJ = c909680Zff;
        this.LJIIJJI = new C1CZZ(paymentData, activity, c909680Zff, innerService, this, map);
        this.LJIILIIL = true;
        ALog.i(strRelease, "initStateMachine");
        ((ArrayList) c909680Zff.LIZ).add(new PaymentBusinessManager$initStateMachine$1(this));
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_payment_ability_IPaymentAbilityProvider = MonsterSingleTon.com_ss_android_ugc_aweme_payment_ability_IPaymentAbilityProvider(false);
        if (setCom_ss_android_ugc_aweme_payment_ability_IPaymentAbilityProvider != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setCom_ss_android_ugc_aweme_payment_ability_IPaymentAbilityProvider) {
                if (((IPaymentAbilityProvider) obj).LIZIZ(this.LIZ)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair<Class<? extends C1CZL>, C1CZL> pairLIZ = ((IPaymentAbilityProvider) it.next()).LIZ();
                pairLIZ.getSecond().LJIIJ(this.LJIIJJI);
                arrayList2.add(this.LJIIIIZZ.put(pairLIZ.getFirst(), pairLIZ.getSecond()));
            }
        }
        C1693920u4Z c1693920u4Z = (C1693920u4Z) PaymentMonitorStrategySetting.LIZIZ.getValue();
        if (c1693920u4Z != null && c1693920u4Z.LIZJ() && (context = this.LIZJ.get()) != null && C1CZT.LIZ <= 0) {
            C1CZT.LIZIZ = System.currentTimeMillis();
            context.getApplicationInfo();
            C1CZT.LIZ = TrafficStats.getTotalRxBytes() / 1024;
        }
    }
}
