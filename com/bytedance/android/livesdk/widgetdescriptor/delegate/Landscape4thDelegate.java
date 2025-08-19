package com.bytedance.android.livesdk.widgetdescriptor.delegate;

import X.C06EX;
import X.C06FE;
import X.C06FF;
import X.C06FI;
import X.C06HF;
import X.C06YA;
import X.C1528505rs;
import X.C1567205y7;
import X.C1567305y8;
import X.C1625106Hu;
import X.C1634230sWI;
import X.C1713006gX;
import X.C1I8D;
import X.InterfaceC1162204Zt;
import X.InterfaceC1631406Kf;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.view.ViewPropertyAnimator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.commonui.LIVE_LANDSCAPE_OPT_CONFIG_V2;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeClearStatusViewModel;
import com.bytedance.android.livesdk.widgetdescriptor.delegate.element.VSLandscapeCommentDelegate;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class Landscape4thDelegate extends ViewLayerDelegate<C1567305y8> implements InterfaceC1631406Kf {
    public Disposable D;

    /* renamed from: m, reason: collision with root package name */
    public final long f6961m = 200;
    public final HashSet<C06FI> n = new HashSet<>();
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 462));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 474));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 468));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 478));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 461));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6962t = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 470));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 476));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 471));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 467));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 473));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 466));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 465));
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 477));
    public final Lazy B = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 472));
    public final Lazy C = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 475));
    public final Lazy E = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 463));
    public final Lazy F = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 464));
    public final Lazy G = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 479));
    public float H = 102.0f;

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJII(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C06FF LJIILIIL() {
        return (C06FF) this.o.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIILL() {
        return VrUtils.LJIILLIIL(((MiddlewareBaseLayerContext) LJFF()).getDataCenter(), false);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        if (LJIILL()) {
            return CollectionsKt__CollectionsJVMKt.listOf(ClearScreenEvent.class);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onDestroy() {
        IGameCpLiveService gameCpLiveService;
        Disposable disposable = this.D;
        if (disposable != null) {
            disposable.dispose();
        }
        Iterator<C06FI> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.n.clear();
        super.onDestroy();
        IMiddlewareHostGameCP iMiddlewareHostGameCP = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iMiddlewareHostGameCP != null && (gameCpLiveService = iMiddlewareHostGameCP.getGameCpLiveService()) != null) {
            gameCpLiveService.onInteractionVisibilityChanged(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onCreate() {
        InterfaceC1162204Zt<C1625106Hu> interfaceC1162204ZtUl1;
        super.onCreate();
        LJIILIIL().b.observe(this, (Observer) this.E.getValue());
        LJIILIIL().d.observe(this, (Observer) this.F.getValue());
        LJIILIIL().e.observe(this, (Observer) this.G.getValue());
        RoomContext roomContextLIZIZ = ((C1567205y7) LJFF()).LIZIZ();
        if (roomContextLIZIZ != null && (interfaceC1162204ZtUl1 = roomContextLIZIZ.Ul1()) != null) {
            onEvent(interfaceC1162204ZtUl1.getValue());
            ((InterfaceC918970Zue) interfaceC1162204ZtUl1.onValueChanged().observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3((Function1) new Landscape4thDelegate$onCreate$1$1(this), 631));
        }
        C1713006gX.LIZLLL().LJ().addRecordStatsChangeListener((C06FE) this.C.getValue());
        LJIIIIZZ(new VSLandscapeCommentDelegate(((MiddlewareBaseLayerContext) LJFF()).getElementList().getComment()));
    }

    public final void onEvent(C1625106Hu c1625106Hu) {
        float f;
        ViewProxy viewProxy = (ViewProxy) this.s.getValue();
        if (viewProxy != null) {
            viewProxy.LIZIZ(0, -3, -3, -3);
        }
        if (c1625106Hu != null) {
            f = c1625106Hu.LIZJ;
        } else {
            f = this.H;
        }
        this.H = f;
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof ClearScreenEvent) && LJIILL()) {
            Iterator<C06FI> it = this.n.iterator();
            while (it.hasNext()) {
                it.next().onEvent((ClearScreenEvent) event);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        Disposable disposableSubscribe;
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService;
        C06YA c06yaProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Observable<Boolean> observableOnValueChanged;
        C1I8D c1i8d;
        LandscapeClearStatusViewModel landscapeClearStatusViewModelLIZ;
        C06EX c06exLJII;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKn1;
        Intrinsics.checkNotNullParameter(element, "element");
        if (LJIILL() && (c06exLJII = element.LJII()) != null) {
            HashSet<C06FI> hashSet = this.n;
            C06FI c06fi = new C06FI(c06exLJII);
            if (Intrinsics.areEqual(element.e, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getRestoreView())) {
                c06fi.LIZJ = new ALambdaS834S0100000_3(this, 469);
            }
            hashSet.add(c06fi);
            RoomContext roomContextLIZIZ = ((C1567205y7) LJFF()).LIZIZ();
            if (roomContextLIZIZ != null && (interfaceC1162204ZtKn1 = roomContextLIZIZ.kn1()) != null && interfaceC1162204ZtKn1.getValue().booleanValue()) {
                c06exLJII.setVisibility(8);
            }
        }
        if (Intrinsics.areEqual(element.e, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getToolbar()) && (c1i8d = (C1I8D) element.LJFF(C1I8D.class)) != null && (landscapeClearStatusViewModelLIZ = LandscapeClearStatusViewModel.Companion.LIZ(((MiddlewareBaseLayerContext) LJFF()).getDataCenter())) != null) {
            landscapeClearStatusViewModelLIZ.Yk1(c1i8d);
        }
        C06YA.p.getClass();
        if (!LIVE_LANDSCAPE_OPT_CONFIG_V2.INSTANCE.getValue().LIZIZ()) {
            IVisibilityControlBrickService iVisibilityControlBrickService = (IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class);
            if (iVisibilityControlBrickService != null && (iVisibilityControlServiceProvideVisibilityControlService = iVisibilityControlBrickService.provideVisibilityControlService(((MiddlewareBaseLayerContext) LJFF()).getDataCenter())) != null && (c06yaProvideContext = iVisibilityControlServiceProvideVisibilityControlService.provideContext()) != null && (interfaceC1162204ZtCl1 = c06yaProvideContext.cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null) {
                disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 980), 631));
            } else {
                disposableSubscribe = null;
            }
            this.D = disposableSubscribe;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIILJJIL(Landscape4thDelegate landscape4thDelegate, boolean z, boolean z2, int i) {
        float fLJIIIZ;
        ViewPropertyAnimator viewPropertyAnimatorLIZ;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorLIZ2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorLIZ3;
        ViewPropertyAnimator duration3;
        float f = 0.0f;
        if ((i & 2) != 0) {
            fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(60.0f);
        } else {
            fLJIIIZ = 0.0f;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if (z) {
            landscape4thDelegate.getClass();
            C06YA c06yaLJI = C06HF.LJI(((MiddlewareBaseLayerContext) landscape4thDelegate.LJFF()).getDataCenter());
            if (c06yaLJI == null || !c06yaLJI.al1()) {
                return;
            }
        }
        RoomContext roomContextLIZIZ = ((C1567205y7) landscape4thDelegate.LJFF()).LIZIZ();
        if (roomContextLIZIZ != null && roomContextLIZIZ.isMediaRoom()) {
            float fLJIIIZ2 = fLJIIIZ + UtilityKotlinExtentionsKt.LJIIIZ(50.0f);
            ViewProxy viewProxy = (ViewProxy) landscape4thDelegate.v.getValue();
            if (viewProxy != null && (viewPropertyAnimatorLIZ3 = viewProxy.LIZ()) != null && (duration3 = viewPropertyAnimatorLIZ3.setDuration(landscape4thDelegate.f6961m)) != null) {
                if (!z || Intrinsics.areEqual(landscape4thDelegate.LJIILIIL().c.getValue(), Boolean.TRUE)) {
                    f = fLJIIIZ2;
                }
                duration3.translationY(f);
            }
        } else {
            float fLJIIIZ3 = UtilityKotlinExtentionsKt.LJIIIZ(90.0f) + fLJIIIZ;
            ViewProxy viewProxy2 = (ViewProxy) landscape4thDelegate.x.getValue();
            if (viewProxy2 != null && (viewPropertyAnimatorLIZ2 = viewProxy2.LIZ()) != null && (duration2 = viewPropertyAnimatorLIZ2.setDuration(landscape4thDelegate.f6961m)) != null) {
                if (z && !Intrinsics.areEqual(landscape4thDelegate.LJIILIIL().c.getValue(), Boolean.TRUE)) {
                    fLJIIIZ3 = 0.0f;
                }
                duration2.translationY(fLJIIIZ3);
            }
            ViewProxy viewProxy3 = (ViewProxy) landscape4thDelegate.f6962t.getValue();
            if (viewProxy3 != null && (viewPropertyAnimatorLIZ = viewProxy3.LIZ()) != null && (duration = viewPropertyAnimatorLIZ.setDuration(landscape4thDelegate.f6961m)) != null) {
                if (!z || Intrinsics.areEqual(landscape4thDelegate.LJIILIIL().c.getValue(), Boolean.TRUE)) {
                    f = fLJIIIZ;
                }
                duration.translationY(f);
            }
        }
        if (z2) {
            ViewProxy viewProxy4 = (ViewProxy) landscape4thDelegate.w.getValue();
            if (viewProxy4 != null) {
                viewProxy4.setVisibility(8);
            }
            ViewProxy viewProxy5 = (ViewProxy) landscape4thDelegate.x.getValue();
            if (viewProxy5 != null) {
                viewProxy5.setVisibility(8);
            }
            ViewProxy viewProxy6 = (ViewProxy) landscape4thDelegate.f6962t.getValue();
            if (viewProxy6 != null) {
                viewProxy6.setVisibility(8);
            }
            ViewProxy viewProxy7 = (ViewProxy) landscape4thDelegate.v.getValue();
            if (viewProxy7 != null) {
                viewProxy7.setVisibility(8);
            }
        }
    }
}
