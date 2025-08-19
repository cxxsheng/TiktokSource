package com.bytedance.android.window.shop.innerflow.holder.element.presenter;

import X.AbstractC608220Nmb;
import X.AbstractC609060Nnx;
import X.C06TT;
import X.C0D95;
import X.C0XNL;
import X.C606080Nj9;
import X.C609040Nnv;
import X.C611380Nrh;
import X.C611440Nrn;
import X.C611450Nro;
import X.C612960NuF;
import X.C613020NuL;
import X.InterfaceC611420Nrl;
import X.InterfaceC611610Ns4;
import Y.AConsumerS101S0100000_14;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.rxjava.ECObservable;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.innerflow.ECWindowInnerFlowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowHotCommentElementPresenter extends AbstractC609060Nnx<C612960NuF> implements InterfaceC611420Nrl, View.OnClickListener {
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final C0D95 f;
    public C612960NuF g;
    public final Lazy h;
    public InterfaceC611610Ns4 i;
    public Disposable j;

    @Override // X.InterfaceC611420Nrl
    public final Rect LJJLIIIIJ() {
        return null;
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean s() {
        return true;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIFFI() {
        C611440Nrn.LIZ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJ() {
        C611440Nrn.LJII(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIIJIL() {
        C611440Nrn.LIZLLL(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIL() {
        C611440Nrn.LIZIZ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJ() {
        C611440Nrn.LIZJ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final WindowPlayAbleType LJLJJLL() {
        return WindowPlayAbleType.OTHER;
    }

    @Override // X.InterfaceC611420Nrl
    public final InterfaceC611610Ns4 LJLL() {
        return this.i;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LIZLLL() {
        LJJJLL();
        LJJLIIIJ();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean LLF() {
        C611440Nrn.LJI(this);
        return true;
    }

    @Override // X.InterfaceC611420Nrl
    public final void pausePlay() {
        LJJIJ();
        LJJIFFI();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean resumePlay() {
        LLF();
        LJJIJIL();
        return true;
    }

    @Override // X.InterfaceC611420Nrl
    public final void stopPlay() {
        LJJLIIIJILLIZJL();
        LJJIJIIJIL();
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJILLIZJL() {
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j = null;
    }

    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.c.getValue();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean isPlaying() {
        Disposable disposable = this.j;
        if (disposable == null || disposable.isDisposed()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC609060Nnx
    public final void U() {
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = null;
        ((TextView) this.d.getValue()).setText("");
        C0D95 c0d95 = this.f;
        c0d95.getClass();
        c0d95.a = CollectionsKt__CollectionsKt.emptyList();
        c0d95.notifyDataSetChanged();
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJJLL() {
        if ((this.j != null && (!r0.isDisposed())) || this.f.getItemCount() <= 1) {
            return;
        }
        this.j = ECObservable.interval(2L, TimeUnit.SECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 479), 98), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(229), 98), new Action() { // from class: X.0Nv0
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
    }

    @Override // X.InterfaceC611420Nrl
    public final void g0(C611450Nro c611450Nro) {
        this.i = c611450Nro;
    }

    @Override // X.InterfaceC611420Nrl
    public final List<InterfaceC611420Nrl> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        return CollectionsKt__CollectionsJVMKt.listOf(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            V(this, view);
        } else {
            OperateMonitor.onClick(view, ECWindowInnerFlowHotCommentElementPresenter.class.getName());
            V(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowHotCommentElementPresenter(C611380Nrh hotElementPlayerProxy) {
        super(C613020NuL.LIZ);
        Intrinsics.checkNotNullParameter(hotElementPlayerProxy, "hotElementPlayerProxy");
        hotElementPlayerProxy.a = this;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 765));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 766));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 764));
        this.f = new C0D95();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 767));
    }

    @Override // X.AbstractC609060Nnx
    public final void T(C612960NuF c612960NuF) {
        C0D95 c0d95;
        C612960NuF c612960NuF2 = c612960NuF;
        this.g = c612960NuF2;
        if (getRecyclerView().getAdapter() == null) {
            getRecyclerView().setRecycledViewPool(((ECWindowInnerFlowViewModel) ECQuickUtilKt.vmOfActivitySafe(getQContext(), ECWindowInnerFlowViewModel.class)).e.LIZJ);
            getRecyclerView().setAdapter(this.f);
            RecyclerView recyclerView = getRecyclerView();
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getView().getContext(), 1, false);
            linearLayoutManager.setItemPrefetchEnabled(true);
            linearLayoutManager.setInitialPrefetchItemCount(2);
            recyclerView.setLayoutManager(linearLayoutManager);
            new PagerSnapHelper().attachToRecyclerView(getRecyclerView());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.e.getValue(), this);
        } else {
            RecyclerView.Adapter adapter = getRecyclerView().getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.android.window.shop.innerflow.holder.element.commentlist.CommentListAdapter");
            C0D95 c0d952 = (C0D95) adapter;
            c0d952.getClass();
            c0d952.a = CollectionsKt__CollectionsKt.emptyList();
            c0d952.notifyDataSetChanged();
        }
        if (c612960NuF2 != null) {
            ((TextView) this.d.getValue()).setText(c612960NuF2.LIZIZ);
            RecyclerView.Adapter adapter2 = getRecyclerView().getAdapter();
            if ((adapter2 instanceof C0D95) && (c0d95 = (C0D95) adapter2) != null) {
                c0d95.a = c612960NuF2.LIZ;
                c0d95.notifyDataSetChanged();
            }
        }
    }

    public static void V(ECWindowInnerFlowHotCommentElementPresenter eCWindowInnerFlowHotCommentElementPresenter, View v) {
        Object objLIZ;
        eCWindowInnerFlowHotCommentElementPresenter.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C06TT.LIZ(((View) eCWindowInnerFlowHotCommentElementPresenter.e.getValue()).getId())) {
            ECWindowInnerFlowViewModel eCWindowInnerFlowViewModel = (ECWindowInnerFlowViewModel) eCWindowInnerFlowHotCommentElementPresenter.h.getValue();
            Pair[] pairArr = new Pair[1];
            C606080Nj9 c606080Nj9 = eCWindowInnerFlowHotCommentElementPresenter.b;
            if (c606080Nj9 == null || (objLIZ = c606080Nj9.LIZ(AbstractC608220Nmb.d)) == null) {
                objLIZ = "";
            }
            pairArr[0] = TuplesKt.to("product_id", objLIZ);
            C609040Nnv.LIZLLL(eCWindowInnerFlowViewModel, UGCMonitor.EVENT_COMMENT, pairArr);
            C612960NuF c612960NuF = eCWindowInnerFlowHotCommentElementPresenter.g;
            if (c612960NuF != null) {
                ECRouterService eCRouterService = ECRouterService.INSTANCE;
                QContext qContext = eCWindowInnerFlowHotCommentElementPresenter.getQContext();
                FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                    fragmentActivityFindFragmentActivity = qContext.activity();
                }
                eCRouterService.openSchema(fragmentActivityFindFragmentActivity, c612960NuF.LIZJ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + eCWindowInnerFlowHotCommentElementPresenter.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.inn5.hol.el.pre.ECWindowInnerFlowHotCommentElementPresenter", "com_bytedance_android_window_shop_innerflow_holder_element_presenter_ECWindowInnerFlowHotCommentElementPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
