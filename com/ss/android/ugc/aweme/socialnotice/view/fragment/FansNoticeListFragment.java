package com.ss.android.ugc.aweme.socialnotice.view.fragment;

import X.C1363380lTR;
import X.C19363210iR;
import X.C19394410nT;
import X.C222400mh;
import X.C2241731Chs;
import X.C2241971CiG;
import X.C2242001CiJ;
import X.C2242281Cil;
import X.C303300zk;
import X.InterfaceC19394510nU;
import X.InterfaceC2241981CiH;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.concatadapter.ConcatAdapter;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.socialnotice.event.NewNoticePopupEventManager;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.NotificationRecyclerView;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.UnreadMsgBubbleView;
import com.ss.android.ugc.aweme.socialnotice.view.fragment.FansNoticeListFragment;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class FansNoticeListFragment extends AmeBaseFragment implements SwipeRefreshLayout.OnRefreshListener, InterfaceC19394510nU {
    public static final /* synthetic */ int s = 0;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 549));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 547));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 548));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 551));
    public final Lazy h;
    public boolean j;
    public boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12727m;
    public final Lazy n;
    public C2242001CiJ o;
    public int p;
    public final Lazy q;
    public final Lazy r;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/socialnotice/view/fragment/FansNoticeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FansNoticeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC19394510nU
    public final boolean LJJJZ() {
        return this.j;
    }

    @Override // X.InterfaceC19394510nU
    public final void LJIILLIIL() {
        if (!isViewValid()) {
            return;
        }
        onRefresh();
        this.j = false;
    }

    public final DmtStatusView getMStatusView() {
        return (DmtStatusView) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final NotificationRecyclerView uV() {
        return (NotificationRecyclerView) this.e.getValue();
    }

    public final UnreadMsgBubbleView vV() {
        return (UnreadMsgBubbleView) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC2241981CiH interfaceC2241981CiH = (InterfaceC2241981CiH) this.h.getValue();
        if (interfaceC2241981CiH != null) {
            interfaceC2241981CiH.onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        this.p = 0;
        vV().D1(NewNoticePopupEventManager.ActionType.DISAPPEAR_REFRESH);
        InterfaceC2241981CiH interfaceC2241981CiH = (InterfaceC2241981CiH) this.h.getValue();
        if (interfaceC2241981CiH != null) {
            interfaceC2241981CiH.LIZ((C2241971CiG) this.l.getValue());
        }
    }

    public FansNoticeListFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 806));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 550));
        this.f12727m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 627));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 805));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 626));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 625));
    }

    public final void wV() {
        if (!getMStatusView().isLoading() && this.k && !((Boolean) this.f12727m.getValue()).booleanValue()) {
            int i = 0;
            int[] iArr = {NoticeConstantsHelper.LJI()};
            Lazy lazy = NoticeManager.LIZ;
            int iLJI = NoticeManager.LJI(iArr);
            if (iLJI > 0) {
                C2242001CiJ c2242001CiJ = this.o;
                if (c2242001CiJ != null) {
                    i = c2242001CiJ.a;
                }
                if (this.p != iLJI && i < C303300zk.LIZ()) {
                    if (ViewExtensionsKt.LJI(vV())) {
                        vV().H1(iLJI);
                        vV().E1(NewNoticePopupEventManager.ActionType.SHOW);
                        C2242001CiJ c2242001CiJ2 = this.o;
                        if (c2242001CiJ2 != null) {
                            c2242001CiJ2.a++;
                        }
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "FansNoticeListFragment_updateUnreadMsgBubbleView");
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0QTy
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.vV().D1(NewNoticePopupEventManager.ActionType.DISAPPEAR_AUTO);
                            }
                        }, C303300zk.LIZIZ());
                    } else {
                        vV().H1(iLJI);
                    }
                    this.p = iLJI;
                }
            }
        }
    }

    @Override // X.InterfaceC19394510nU
    public final void Mw(boolean z) {
        this.j = z;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotificationIndicatorEvent(NotificationIndicator event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C19394410nT c19394410nT = (C19394410nT) this.n.getValue();
        if (c19394410nT != null) {
            c19394410nT.a.setValue(Boolean.TRUE);
        }
        wV();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ConcatAdapter concatAdapterAdapter;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context != null) {
            DmtStatusView mStatusView = getMStatusView();
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
            builder.title(R.string.__res_0x7f1184b2);
            builder.desc(R.string.__res_0x7f1184b1);
            builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
            builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 4024));
            mStatusView.setBuilder(builderCreateDefaultBuilder);
            getMStatusView().showLoading();
        }
        InterfaceC2241981CiH interfaceC2241981CiH = (InterfaceC2241981CiH) this.h.getValue();
        if (interfaceC2241981CiH != null) {
            interfaceC2241981CiH.init();
        }
        RecyclerView.ItemAnimator itemAnimator = uV().getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        RecyclerView.ItemAnimator itemAnimator2 = uV().getItemAnimator();
        if (itemAnimator2 != null) {
            C19363210iR c19363210iR = C19363210iR.LIZIZ;
            itemAnimator2.setAddDuration(c19363210iR.LJIIJ());
            itemAnimator2.setRemoveDuration(c19363210iR.LJIIJ());
        }
        Context context2 = getContext();
        if (context2 != null) {
            uV().setLayoutManager(new WrapLinearLayoutManager(context2));
        }
        NotificationRecyclerView notificationRecyclerViewUV = uV();
        InterfaceC2241981CiH interfaceC2241981CiH2 = (InterfaceC2241981CiH) this.h.getValue();
        if (interfaceC2241981CiH2 != null) {
            concatAdapterAdapter = interfaceC2241981CiH2.adapter();
        } else {
            concatAdapterAdapter = null;
        }
        notificationRecyclerViewUV.setAdapter(concatAdapterAdapter);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vV(), new ACListenerS53S0100000_16(this, 111));
        ((DoubleBallSwipeRefreshLayout) this.d.getValue()).setOnRefreshListener(this);
        Context context3 = getContext();
        if (context3 != null) {
            uV().addOnScrollListener(new C1363380lTR(context3));
        }
        FpsMonitorFactory.Companion.create("IFansNoticeListFragment").startRecyclerView(uV());
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FansNoticeListFragment_onViewCreated");
        transmitHandler.postDelayed(new Runnable() { // from class: X.1CiI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FansNoticeListFragment fansNoticeListFragment = this.a;
                fansNoticeListFragment.k = true;
                fansNoticeListFragment.wV();
            }
        }, C222400mh.LIZ);
        this.o = (C2242001CiJ) ViewModelProviders.of(this).get(C2242001CiJ.class);
        C2242281Cil.LIZLLL(C2241731Chs.LJFF(0), (String) this.r.getValue());
        if (!this.j) {
            onRefresh();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d04ef, viewGroup, false);
    }
}
