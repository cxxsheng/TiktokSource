package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic;

import X.C039G;
import X.C098S;
import X.C0FWQ;
import X.C0O4K;
import X.C1328290kYq;
import X.C1328330kYu;
import X.C2201261Ayn;
import X.C2262381Da5;
import X.C2263631Dc6;
import X.C2263821DcP;
import X.C405120Fnn;
import X.C503100JhR;
import X.InterfaceC2263171DbM;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.friends.model.FriendStatusChangeEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.recentdelete.RestoreWorkType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class PostTabListEventComponent extends AbsPostTabComponent {
    public static final /* synthetic */ Collection e;

    static {
        ArrayList arrayList = new ArrayList(2);
        e = arrayList;
        arrayList.add(new C0O4K(201, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(202, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabListEventComponent";
    }

    @Subscribe
    public final void onFollowStatusUpdate(FollowStatus followStatus) {
        PostAwemeAdapter postAwemeAdapterLJIILIIL;
        if (isViewValid() && LJIILIIL() != null && (postAwemeAdapterLJIILIIL = LJIILIIL()) != null) {
            postAwemeAdapterLJIILIIL.LLLZIIL(followStatus);
        }
    }

    @Subscribe
    public final void onTemplateManagementEvent(C405120Fnn c405120Fnn) {
        PandaLog.LIZLLL("PostTabFragment2TAG", "onTemplateManagementEvent()");
        InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = LJIIIZ();
        if (interfaceC2263171DbMLJIIIZ != null) {
            interfaceC2263171DbMLJIIIZ.tryRefreshList();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVisitorEvent(C1328290kYq event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1328330kYu.LIZIZ.LJI(event, new ALambdaS879S0100000_48(this, 466));
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PandaLog.LIZLLL("PostTabFragment2TAG", "onAntiCrawlerEvent()");
        if (C2263821DcP.LIZIZ.LJIIJJI(event.LIZ)) {
            EventBusWrapper.cancelEventDelivery(event);
            InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = LJIIIZ();
            if (interfaceC2263171DbMLJIIIZ != null) {
                interfaceC2263171DbMLJIIIZ.tryRefreshList();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFriendStatusChangeEvent(FriendStatusChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PandaLog.LIZLLL("PostTabFragment2TAG", "onFriendStatusChangeEvent()");
        PostAwemeAdapter postAwemeAdapterLJIILIIL = LJIILIIL();
        List list = null;
        if (postAwemeAdapterLJIILIIL != null && postAwemeAdapterLJIILIIL.mItems != null) {
            PostAwemeAdapter postAwemeAdapterLJIILIIL2 = LJIILIIL();
            if (postAwemeAdapterLJIILIIL2 != null) {
                list = postAwemeAdapterLJIILIIL2.mItems;
            }
            AbsPostAwemeModel absPostAwemeModelOT = oT();
            if (absPostAwemeModelOT != null) {
                absPostAwemeModelOT.LJJJIL(event.LIZ(), event.LIZIZ(), list);
            }
            PostAwemeAdapter postAwemeAdapterLJIILIIL3 = LJIILIIL();
            if (postAwemeAdapterLJIILIIL3 != null) {
                postAwemeAdapterLJIILIIL3.setData(list);
            }
        }
    }

    @Subscribe
    public final void onRecentDeleteRestoreEvent(C0FWQ event) {
        InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LJIJJLI()) {
            return;
        }
        if ((event.LIZIZ.contains(Integer.valueOf(RestoreWorkType.POST.getValue())) || event.LIZIZ.contains(Integer.valueOf(RestoreWorkType.PRIVATE.getValue()))) && (interfaceC2263171DbMLJIIIZ = LJIIIZ()) != null) {
            interfaceC2263171DbMLJIIIZ.tryRefreshList();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRefreshPrivateAwemeEvent(C503100JhR c503100JhR) {
        Boolean boolValueOf;
        C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
        if (c2262381Da5LJIIJ != null) {
            boolValueOf = Boolean.valueOf(c2262381Da5LJIIJ.LIZJ);
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf)) {
            C2262381Da5 c2262381Da5LJIIJ2 = LJIIJ();
            if (c2262381Da5LJIIJ2 != null) {
                c2262381Da5LJIIJ2.LIZJ = true;
            }
            InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = LJIIIZ();
            if (interfaceC2263171DbMLJIIIZ != null) {
                interfaceC2263171DbMLJIIIZ.tryRefreshList();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1DbR, java.lang.Runnable] */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRefreshPrivateAwemeEvent(C2201261Ayn c2201261Ayn) {
        Boolean boolValueOf;
        Lifecycle lifecycle;
        C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
        if (c2262381Da5LJIIJ != null) {
            boolValueOf = Boolean.valueOf(c2262381Da5LJIIJ.LIZJ);
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf)) {
            C2262381Da5 c2262381Da5LJIIJ2 = LJIIJ();
            if (c2262381Da5LJIIJ2 != null) {
                c2262381Da5LJIIJ2.LIZJ = true;
            }
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "PostTabListEventComponent_onRefreshPrivateAwemeEvent_handler");
            final TransmitHandler transmitHandler2 = transmitHandler;
            final ?? r2 = new Runnable() { // from class: X.1DbR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = this.a.LJIIIZ();
                    if (interfaceC2263171DbMLJIIIZ != null) {
                        interfaceC2263171DbMLJIIIZ.tryRefreshList();
                    }
                }
            };
            transmitHandler2.postDelayed(r2, 2000L);
            Fragment fragment = this.b;
            if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0ApN
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        QmiHandler.removeCallbacks2(transmitHandler2, r2);
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        if (i == 201) {
            EventBus.getDefault().register(this);
        } else if (i == 202 && EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }
}
