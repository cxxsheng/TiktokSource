package com.bytedance.android.shopping.store.home.presenter.preview;

import X.AbstractC601570Nbs;
import X.C0NRZ;
import X.C602430NdG;
import X.InterfaceC601650Nc0;
import Y.AObjectS152S0100000_14;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.common.api.IBottomRightCardManager;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.utils.taskmanager.TaskPriority;
import com.bytedance.android.shopping.store.live.event.ShopLiveState;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopExplainCardPresenter extends AbstractC601570Nbs<StoreV3LiveRoomVO> implements ByteXGenericLifecycleObserver {
    public ViewGroup e;
    public ViewGroup f;
    public IBottomRightCardManager g;
    public final Lazy h;
    public final Lazy i;
    public StoreV3LiveRoomVO j;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LLJL().removeObserver(this);
    }

    @Override // X.AbstractC601570Nbs
    public final void LLJLLL() {
        InterfaceC601650Nc0 interfaceC601650Nc0 = (InterfaceC601650Nc0) this.h.getValue();
        if (interfaceC601650Nc0 != null) {
            interfaceC601650Nc0.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        IBottomRightCardManager iBottomRightCardManager = this.g;
        if (iBottomRightCardManager != null) {
            iBottomRightCardManager.onDestroy();
        }
        this.g = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.j != null && this.e != null) {
            Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
            C0NRZ.LIZ().LIZ(LLJJL().getLifecycleMonitorId(), TaskPriority.AFTER_FIRST_SCREEN, new ALambdaS845S0100000_14(this, 416));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopExplainCardPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNull(fragment);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 415));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 414));
    }

    @Override // X.AbstractC601570Nbs
    public final void LLJLILLLLZIIL(StoreV3LiveRoomVO storeV3LiveRoomVO) {
        C602430NdG<ShopLiveState> c602430NdGLJII;
        StoreV3LiveRoomVO storeV3LiveRoomVO2 = storeV3LiveRoomVO;
        InterfaceC601650Nc0 interfaceC601650Nc0 = (InterfaceC601650Nc0) this.h.getValue();
        if (interfaceC601650Nc0 != null && interfaceC601650Nc0.LIZLLL()) {
            this.j = storeV3LiveRoomVO2;
            this.e = (ViewGroup) getQuery().find(R.id.y8w).view();
            this.f = (ViewGroup) getQuery().find(R.id.geb).view();
            InterfaceC601650Nc0 interfaceC601650Nc02 = (InterfaceC601650Nc0) this.h.getValue();
            if (interfaceC601650Nc02 != null && (c602430NdGLJII = interfaceC601650Nc02.LJII()) != null) {
                c602430NdGLJII.LIZIZ(LLJLIL(), new AObjectS152S0100000_14(this, 148), false);
            }
            LLJL().addObserver(this);
        }
    }
}
