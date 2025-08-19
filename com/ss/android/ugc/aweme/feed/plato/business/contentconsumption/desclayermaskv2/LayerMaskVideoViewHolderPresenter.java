package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2;

import X.C1025120cfr;
import X.C1229340hzF;
import X.C1229530hzY;
import X.C1328290kYq;
import X.C1328330kYu;
import X.C1328480kZ9;
import X.C2250231Cva;
import X.C2250241Cvb;
import X.C514080Jz9;
import X.C556160Lkp;
import X.InterfaceC1031800cqd;
import Y.AObjectS165S0100000_28;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV2;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppEnlargeAuthorArea;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppEnlargeDescArea;
import com.ss.android.ugc.aweme.feed.mensa.MensaEventFunction;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.LayerMaskVideoViewHolderPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class LayerMaskVideoViewHolderPresenter extends FeedKtAsyncPresenter {
    public FeedItemFragmentVM q;
    public C1229530hzY r;

    /* renamed from: t, reason: collision with root package name */
    public C2250231Cva f9945t;
    public final C1229340hzF s = new InterfaceC1031800cqd() { // from class: X.0hzF
        @Override // X.InterfaceC1031800cqd
        public final void LJJIIJZLJL(Aweme aweme) {
        }

        @Override // X.InterfaceC1031800cqd
        public final MensaEventFunction getFunction() {
            return MensaEventFunction.VIDEO_MORE;
        }

        @Override // X.InterfaceC1031800cqd
        public final boolean LIZIZ() {
            if (!((Boolean) DppEnlargeAuthorArea.LIZ.getValue()).booleanValue() && !((Boolean) DppEnlargeDescArea.LIZ.getValue()).booleanValue()) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC1031800cqd
        public final boolean LJFF(Aweme aweme) {
            return DetailPagePanelProxy.LJIIJ(aweme, this.LIZ.LJJIZ());
        }

        @Override // X.InterfaceC1031800cqd
        public final boolean LJJIJLIJ(Aweme aweme) {
            return DetailPagePanelProxy.LJIIIZ(aweme, this.LIZ.LJJIZ().getEventType());
        }

        @Override // X.InterfaceC1031800cqd
        public final void LJIILLIIL(Aweme aweme) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            LJJJJL("click_blank", string);
        }

        @Override // X.InterfaceC1031800cqd
        public final boolean LJJI(Aweme aweme) {
            if (aweme == null) {
                return false;
            }
            if (!DetailPagePanelProxy.LJIIIZ(aweme, this.LIZ.LJJIZ().getEventType()) && !DetailPagePanelProxy.LJIIJ(aweme, this.LIZ.LJJIZ())) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC1031800cqd
        public final void LJJJI(Aweme aweme, String processId) {
            Intrinsics.checkNotNullParameter(processId, "processId");
            LJJJJL("click_caption", processId);
        }

        public final void LJJJJL(final String str, final String str2) {
            final Aweme aweme = this.LIZ.LJJIZ().getAweme();
            if (aweme == null) {
                return;
            }
            FragmentActivity fragmentActivityActivity = this.LIZ.getQContext().activity();
            VideoItemParams videoItemParamsLJJIZ = this.LIZ.LJJIZ();
            C857510Xdi c857510Xdi = new C857510Xdi();
            c857510Xdi.LIZIZ = str2;
            c857510Xdi.LIZJ = MensaEventFunction.VIDEO_MORE.getValue();
            DetailPagePanelProxy.LJIIIIZZ(fragmentActivityActivity, videoItemParamsLJJIZ, str, c857510Xdi);
            final LayerMaskVideoViewHolderPresenter layerMaskVideoViewHolderPresenter = this.LIZ;
            Task.call(new Callable() { // from class: X.0dyv
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Boolean value;
                    Object obj;
                    QLiveData<Boolean> qLiveData;
                    Pair[] pairArr = new Pair[8];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(layerMaskVideoViewHolderPresenter.LJJIZ().getEventType());
                    pairArr[0] = TuplesKt.to("enter_from", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("");
                    sb2.append(aweme.getAid());
                    pairArr[1] = TuplesKt.to("group_id", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("");
                    sb3.append(aweme.getAuthorUid());
                    pairArr[2] = TuplesKt.to("author_id", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("");
                    sb4.append(str);
                    pairArr[3] = TuplesKt.to("click_method", StringBuilderCache.release(sb4));
                    pairArr[4] = TuplesKt.to("process_id", str2);
                    C1229530hzY c1229530hzY = layerMaskVideoViewHolderPresenter.r;
                    if (c1229530hzY != null && (qLiveData = c1229530hzY.e) != null) {
                        value = qLiveData.getValue();
                    } else {
                        value = null;
                    }
                    boolean zLIZIZ = C098S.LIZIZ(value);
                    String str3 = ProfileManager.VERSION;
                    if (!zLIZIZ) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    pairArr[5] = TuplesKt.to("is_fold", obj);
                    if (!aweme.isAd()) {
                        str3 = "0";
                    }
                    pairArr[6] = TuplesKt.to("if_ad", str3);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("");
                    sb5.append(C1667410tNo.LIZJ(aweme));
                    pairArr[7] = TuplesKt.to("item_play_time", StringBuilderCache.release(sb5));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title_click", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.LayerMaskVideoViewHolderPresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.LayerMaskVideoViewHolderPresenter$hotAreaExtendEvent$1$jumpToDetailPagePanel$2", "call", "()V", "0");
                    return Unit.INSTANCE;
                }
            }, MobClickHelper.getExecutorService());
        }
    };
    public final AObjectS165S0100000_28 u = new AObjectS165S0100000_28(this, 47);

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        if (ViewLeakFixV2.LIZ()) {
            LJJJJLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        getQuery().LJJ(new ALambdaS859S0100000_28(this, 236));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        if (ViewLeakFixV2.LIZ()) {
            getQuery().LJJ(new ALambdaS859S0100000_28(this, 235));
        }
    }

    public final void LJJJJLL() {
        C556160Lkp.LIZ.LIZIZ(this.u);
        if (ViewLeakFixV3.LIZ()) {
            C2250231Cva c2250231Cva = this.f9945t;
            if (c2250231Cva != null) {
                c2250231Cva.LIZ();
            }
            this.f9945t = null;
            return;
        }
        EventBusWrapper.unregister(this);
    }

    public final void LJJJJLI() {
        C556160Lkp.LIZ.LJJIII(this.u);
        if (ViewLeakFixV3.LIZ()) {
            C2250231Cva c2250231Cva = this.f9945t;
            if (c2250231Cva != null) {
                c2250231Cva.LIZ();
            }
            this.f9945t = C2250241Cvb.LIZ(this, LJJIZ().feedItemFragment);
            return;
        }
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        C1025120cfr c1025120cfr = LJJIZ().feedItemFragment;
        if (c1025120cfr != null) {
            C1328480kZ9.LIZ(c1025120cfr).LIZIZ(InterfaceC1031800cqd.class, this.s);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVisitorEvent(C1328290kYq event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1328330kYu.LIZIZ.LJI(event, new ALambdaS859S0100000_28(this, 237));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.r = (C1229530hzY) ViewModelProviders.of(fragment).get(C1229530hzY.class);
        this.q = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (!ViewLeakFixV2.LIZ()) {
            LJJJJLI();
        }
        final C1025120cfr c1025120cfr = (C1025120cfr) fragment;
        fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0kZ7
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                c1025120cfr.getLifecycle().removeObserver(this);
                this.LJJJJLL();
            }
        });
        if (ViewLeakFixV3.LIZ() && (feedItemFragmentVM = this.q) != null && (mutableLiveDataYk1 = feedItemFragmentVM.Yk1()) != null) {
            mutableLiveDataYk1.observe(fragment, new C514080Jz9(new ALambdaS912S0100000_28(this, 114)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
