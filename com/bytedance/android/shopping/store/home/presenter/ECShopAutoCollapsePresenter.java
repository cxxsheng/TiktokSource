package com.bytedance.android.shopping.store.home.presenter;

import X.C041J;
import X.C0NRZ;
import X.C337620D5h;
import X.C598120NRf;
import X.C602170Ncq;
import X.C602230Ncw;
import X.InterfaceC602180Ncr;
import Y.AConsumerS101S0100000_14;
import Y.AObjectS152S0100000_14;
import Y.ATListenerS621S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.utils.taskmanager.TaskPriority;
import com.bytedance.android.shopping.store.home.event.ChangeStateType;
import com.bytedance.android.shopping.store.home.frame.container.ShopContainerType;
import com.bytedance.android.shopping.store.home.view.ECStoreHeaderFrameLayout;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.shopping.store.viewmodel.ShopStatus;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopAutoCollapsePresenter extends ECShopBasePresenter implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int w = 0;
    public Disposable r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public ShopStatus f7224t;
    public final Lazy u;
    public boolean v;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        R0();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        d0().H2 = false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        R0();
        E0().removeObserver(this);
    }

    public final void R0() {
        Disposable disposable = this.r;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.r;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.r = null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        C598120NRf c598120NRf = d0().W;
        if (c598120NRf != null && c598120NRf.LJIIIIZZ() && d0().H2) {
            M0();
        }
    }

    public final void M0() {
        ShopStatus shopStatus;
        boolean z;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ec_shop_ECShopAutoCollapsePresenter");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collapseHeaderIfNeed: changeStatus:");
        C602170Ncq value = d0().z.getValue();
        if (value != null) {
            shopStatus = value.LIZJ;
        } else {
            shopStatus = null;
        }
        sb.append(shopStatus);
        sb.append(", currentStatus:");
        sb.append(d0().V1.getValue());
        sb.append(",upglide=");
        sb.append(d0().y1.getValue());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (d0().V1.getValue() == ShopStatus.PREVIEW_EXPANDED) {
            ECStoreViewModel eCStoreViewModelD0 = d0();
            C602170Ncq c602170Ncq = new C602170Ncq(3, ChangeStateType.AUTO, ShopStatus.PREVIEW_COLLAPSE);
            eCStoreViewModelD0.getClass();
            Iterator it = ((ArrayList) eCStoreViewModelD0.U4).iterator();
            while (it.hasNext()) {
                ((InterfaceC602180Ncr) it.next()).LLZILL(c602170Ncq);
            }
            z = true;
        } else {
            z = false;
        }
        if (C337620D5h.LJ(d0().y1.getValue()) < 1.0f) {
            ECStoreViewModel eCStoreViewModelD02 = d0();
            C602230Ncw c602230Ncw = new C602230Ncw(1, ChangeStateType.AUTO);
            eCStoreViewModelD02.getClass();
            Iterator it2 = ((ArrayList) eCStoreViewModelD02.U4).iterator();
            while (it2.hasNext()) {
                ((InterfaceC602180Ncr) it2.next()).LLILII(c602230Ncw);
            }
        } else if (!z) {
            return;
        }
        d0().onLynxEvent("ecom.shop_info_area.close_prompt_bubble", null);
    }

    public ECShopAutoCollapsePresenter(Fragment fragment) {
        super(fragment);
        this.f7224t = ShopStatus.NORMAL;
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(403));
    }

    public final Disposable Q0(long j) {
        R0();
        Observable<Long> observableTimer = Observable.timer(j, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(observableTimer).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 288), 50), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(145), 50));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ECStoreHeaderFrameLayout eCStoreHeaderFrameLayout;
        E0().addObserver(this);
        View viewKl1 = d0().kl1(ShopContainerType.LIVE_PREVIEW_CONTAINER);
        if (viewKl1 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewKl1, new ATListenerS621S0100000_14(this, 0));
        }
        ECStoreViewModel eCStoreViewModelD0 = d0();
        ShopContainerType shopContainerType = ShopContainerType.SHOP_INFO_CONTAINER;
        View viewKl12 = eCStoreViewModelD0.kl1(shopContainerType);
        if (viewKl12 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewKl12, new ATListenerS621S0100000_14(this, 1));
        }
        View viewKl13 = d0().kl1(shopContainerType);
        if ((viewKl13 instanceof ECStoreHeaderFrameLayout) && (eCStoreHeaderFrameLayout = (ECStoreHeaderFrameLayout) viewKl13) != null) {
            eCStoreHeaderFrameLayout.setOnClickContentListener(new C041J() { // from class: X.0Nct
                @Override // X.C041J
                public final void onClick() {
                    this.LIZ.v = true;
                }
            });
        }
        d0().C2.LIZIZ(i0(), new AObjectS152S0100000_14(this, 43), false);
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        C0NRZ.LIZ().LIZ(d0().f.getLifecycleMonitorId(), TaskPriority.AFTER_FIRST_SCREEN, new ALambdaS845S0100000_14(this, 380));
        d0().G.LIZIZ(i0(), new AObjectS152S0100000_14(this, 44), false);
        d0().V1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 45), false);
        d0().y1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 46), false);
    }
}
