package com.bytedance.locallife.aweme.groupon.bizmodule.opt;

import X.C1001530c3o;
import X.C1002460c5J;
import X.C1009660cGv;
import X.C1B2O;
import X.C547560LSt;
import X.C895370Yxg;
import X.C972830bJW;
import X.C989900bl3;
import X.C990460blx;
import X.C995620buH;
import X.C995640buJ;
import X.C998310byc;
import X.C998390byk;
import X.InterfaceC973680bKt;
import X.InterfaceC998360byh;
import X.InterfaceC998410bym;
import X.ViewTreeObserverOnWindowFocusChangeListenerC998350byg;
import Y.AComparatorS72S0000000_19;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.FeedRenderTriggerReason;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.push.BuildConfig;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class NearbyUndertakePerfOptManager implements InterfaceC998410bym {
    public static volatile C972830bJW<NearbyUndertakePerfOptManager> LJIILJJIL;
    public final NearbyPageType LIZ;
    public volatile boolean LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final String LJI;
    public C1001530c3o LJII;
    public final Lazy LJIIIIZZ;
    public InterfaceC973680bKt LJIIIZ;
    public ViewTreeObserverOnWindowFocusChangeListenerC998350byg LJIIJ;
    public int LJIIJJI;
    public final Lazy LJIIL;
    public final C998310byc LJIILIIL;

    public final CopyOnWriteArrayList<InterfaceC998360byh> LIZLLL() {
        return (CopyOnWriteArrayList) this.LJIIL.getValue();
    }

    public final void LJ() {
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ;
        C1001530c3o c1001530c3o = this.LJII;
        if (c1001530c3o != null && c1001530c3o.LJII() && (nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.LIZ)) != null) {
            nearbyOpenSubPageHandlerLJIIJ.LJ(this.LIZ, false, false);
            Companion.LIZIZ("团购承接半层的schema跳转时机前置");
        }
    }

    public final boolean LJIIIIZZ() {
        Boolean boolValueOf;
        Iterator<InterfaceC998360byh> it = LIZLLL().iterator();
        while (it.hasNext()) {
            InterfaceC998360byh next = it.next();
            if (next != null) {
                boolValueOf = Boolean.valueOf(next.LIZ());
            } else {
                boolValueOf = null;
            }
            if (C547560LSt.LIZLLL(boolValueOf, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean LJIIIZ() {
        Boolean boolValueOf;
        C1002460c5J c1002460c5JLJI;
        C1001530c3o c1001530c3o = this.LJII;
        if (c1001530c3o != null && c1001530c3o.LIZIZ()) {
            C995640buJ c995640buJ = C995620buH.LIZ;
            C995640buJ c995640buJ2 = C995620buH.LIZ;
            if (c995640buJ2 != null && (c1002460c5JLJI = c995640buJ2.LJI()) != null) {
                boolValueOf = Boolean.valueOf(c1002460c5JLJI.LIZ());
            } else {
                boolValueOf = null;
            }
            if (!C547560LSt.LIZLLL(boolValueOf, false)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJIIJ() {
        Boolean boolValueOf;
        C1002460c5J c1002460c5JLJI;
        C1001530c3o c1001530c3o = this.LJII;
        if (c1001530c3o != null && c1001530c3o.LIZJ()) {
            C995640buJ c995640buJ = C995620buH.LIZ;
            C995640buJ c995640buJ2 = C995620buH.LIZ;
            if (c995640buJ2 != null && (c1002460c5JLJI = c995640buJ2.LJI()) != null) {
                boolValueOf = Boolean.valueOf(c1002460c5JLJI.LIZ());
            } else {
                boolValueOf = null;
            }
            if (!C547560LSt.LIZLLL(boolValueOf, false)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJI() {
        C1B2O fragment;
        View view;
        ViewTreeObserver viewTreeObserver;
        C990460blx lifecycleOwner;
        LifecycleRegistry lifecycleRegistry;
        Companion.LIZIZ(BuildConfig.BUILD_TYPE);
        C1009660cGv.LIZJ(this);
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZJ.getValue(), null);
        EventCenter.unregisterJsEventSubscriber(this.LJI, (C998390byk) this.LJIIIIZZ.getValue());
        InterfaceC973680bKt interfaceC973680bKt = this.LJIIIZ;
        if (interfaceC973680bKt != null && (lifecycleOwner = interfaceC973680bKt.getLifecycleOwner()) != null && (lifecycleRegistry = lifecycleOwner.c) != null) {
            lifecycleRegistry.removeObserver(this.LJIILIIL);
        }
        InterfaceC973680bKt interfaceC973680bKt2 = this.LJIIIZ;
        if (interfaceC973680bKt2 != null && (fragment = interfaceC973680bKt2.getFragment()) != null && (view = fragment.getView()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this.LJIIJ);
        }
        LJIILJJIL = null;
        LIZLLL().clear();
    }

    public static final class Companion {
        public static void LIZIZ(String str) {
            Log.INSTANCE.d("NearbyUndertakePerfOptManager", str);
        }

        @JvmStatic
        public static NearbyUndertakePerfOptManager LIZ(NearbyPageType pageType) {
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            if (NearbyUndertakePerfOptManager.LJIILJJIL == null) {
                synchronized (Reflection.getOrCreateKotlinClass(NearbyUndertakePerfOptManager.class)) {
                    if (NearbyUndertakePerfOptManager.LJIILJJIL == null) {
                        NearbyUndertakePerfOptManager.LJIILJJIL = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(65));
                    }
                }
            }
            C972830bJW<NearbyUndertakePerfOptManager> c972830bJW = NearbyUndertakePerfOptManager.LJIILJJIL;
            if (c972830bJW != null) {
                return c972830bJW.LIZ(pageType, true);
            }
            return null;
        }
    }

    @Override // X.InterfaceC998410bym
    public final void LIZ(DelayRenderModule module) {
        Intrinsics.checkNotNullParameter(module, "module");
        LIZLLL().remove(LIZJ(module));
        if (LIZLLL().isEmpty()) {
            LJI();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C895370Yxg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZIZ) {
            this.LJ = true;
            LJII(FeedRenderTriggerReason.HALFPAGE_RENDER_FINISH);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0byc] */
    public NearbyUndertakePerfOptManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZJ = LazyKt__LazyJVMKt.lazy((NearbyUndertakePerfOptManager$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NearbyUndertakePerfOptManager$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJI = "OnNearbyHalfPageRenderFinishEvent";
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 78));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(85));
        this.LJIILIIL = new ByteXGenericLifecycleObserver() { // from class: X.0byc
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_START) {
                    onStart();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                if (this.a.LJIIIIZZ()) {
                    QmiHandler.removeCallbacksAndMessages2((Handler) this.a.LIZJ.getValue(), null);
                    this.a.LJI();
                }
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [X.0byg] */
            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart() {
                C1B2O fragment;
                View view;
                ViewTreeObserver viewTreeObserver;
                if (this.a.LJIIIIZZ()) {
                    final NearbyUndertakePerfOptManager nearbyUndertakePerfOptManager = this.a;
                    if (nearbyUndertakePerfOptManager.LJIIJ == null) {
                        nearbyUndertakePerfOptManager.LJIIJ = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0byg
                            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                            public final void onWindowFocusChanged(boolean z) {
                                nearbyUndertakePerfOptManager.LJFF = z;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("window focus changed:");
                                sb.append(nearbyUndertakePerfOptManager.LJFF);
                                NearbyUndertakePerfOptManager.Companion.LIZIZ(StringBuilderCache.release(sb));
                                if (!z) {
                                    nearbyUndertakePerfOptManager.LIZLLL = true;
                                } else {
                                    nearbyUndertakePerfOptManager.LJII(FeedRenderTriggerReason.GROUPON_RESUME);
                                }
                            }
                        };
                        InterfaceC973680bKt interfaceC973680bKt = nearbyUndertakePerfOptManager.LJIIIZ;
                        if (interfaceC973680bKt != null && (fragment = interfaceC973680bKt.getFragment()) != null && (view = fragment.getView()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                            viewTreeObserver.addOnWindowFocusChangeListener(this.a.LJIIJ);
                        }
                    }
                }
            }
        };
    }

    public final InterfaceC998360byh LIZJ(DelayRenderModule delayRenderModule) {
        Object objLJ;
        Iterator<InterfaceC998360byh> it = LIZLLL().iterator();
        while (true) {
            objLJ = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC998360byh interfaceC998360byh = (InterfaceC998360byh) next;
            if (interfaceC998360byh != null) {
                objLJ = interfaceC998360byh.LJ();
            }
            if (objLJ == delayRenderModule) {
                objLJ = next;
                break;
            }
        }
        return (InterfaceC998360byh) objLJ;
    }

    public final void LJII(FeedRenderTriggerReason feedRenderTriggerReason) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumeRender: ");
        sb.append(feedRenderTriggerReason);
        sb.append(' ');
        sb.append(this.LIZIZ);
        sb.append(' ');
        sb.append(LIZLLL().size());
        Companion.LIZIZ(StringBuilderCache.release(sb));
        CopyOnWriteArrayList<InterfaceC998360byh> copyOnWriteArrayListLIZLLL = LIZLLL();
        if (copyOnWriteArrayListLIZLLL.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(copyOnWriteArrayListLIZLLL, new AComparatorS72S0000000_19(16));
        }
        Iterator<InterfaceC998360byh> it = LIZLLL().iterator();
        while (it.hasNext()) {
            InterfaceC998360byh next = it.next();
            if (next != null) {
                next.LIZLLL(feedRenderTriggerReason);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0105 A[PHI: r7
      0x0105: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v7 java.lang.String) binds: [B:19:0x0041, B:63:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.InterfaceC973680bKt r11) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager.LJFF(X.0bKt):void");
    }

    public final void LIZIZ(Runnable runnable, DelayRenderModule delayRenderModule, NearbyC2FmpManager nearbyC2FmpManager) {
        Boolean boolValueOf;
        if (!this.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("半层页面没有开启性能优化或者已打开过，");
            sb.append(delayRenderModule);
            sb.append(" 直接渲染");
            Companion.LIZIZ(StringBuilderCache.release(sb));
            runnable.run();
            return;
        }
        InterfaceC998360byh interfaceC998360byhLIZJ = LIZJ(delayRenderModule);
        Boolean boolValueOf2 = null;
        if (interfaceC998360byhLIZJ != null) {
            boolValueOf = Boolean.valueOf(interfaceC998360byhLIZJ.LIZ());
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false) && ((!this.LIZLLL || !this.LJFF) && !this.LJ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(delayRenderModule);
            sb2.append(" 渲染被挂起，等待恢复");
            Companion.LIZIZ(StringBuilderCache.release(sb2));
            if (interfaceC998360byhLIZJ != null) {
                int i = this.LJIIJJI;
                this.LJIIJJI = i + 1;
                interfaceC998360byhLIZJ.LIZIZ(i, runnable, nearbyC2FmpManager);
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(delayRenderModule);
        sb3.append(" 立刻渲染，不延迟。");
        if (interfaceC998360byhLIZJ != null) {
            boolValueOf2 = Boolean.valueOf(interfaceC998360byhLIZJ.LIZ());
        }
        sb3.append(boolValueOf2);
        sb3.append(' ');
        sb3.append(this.LIZLLL);
        sb3.append(' ');
        sb3.append(this.LJFF);
        sb3.append(' ');
        sb3.append(this.LJ);
        Companion.LIZIZ(StringBuilderCache.release(sb3));
        runnable.run();
        LIZ(delayRenderModule);
    }
}
