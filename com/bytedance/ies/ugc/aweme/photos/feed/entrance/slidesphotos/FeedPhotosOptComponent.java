package com.bytedance.ies.ugc.aweme.photos.feed.entrance.slidesphotos;

import X.C1036510cyE;
import X.C1075890dzk;
import X.C1328480kZ9;
import X.C1656760t6d;
import X.C1656910t6s;
import X.C1657820t8L;
import X.C1664950tJq;
import X.C1673280tXH;
import X.C1690660tzJ;
import X.C19452010wl;
import X.C1973707hU;
import X.C21621719cq;
import X.C21629419e5;
import X.C851003Eb;
import X.InterfaceC1036500cyD;
import X.InterfaceC1659530tB6;
import X.InterfaceC1669210tQi;
import X.InterfaceC20106713f4;
import X.InterfaceC861103Hy;
import Y.AComparatorS72S0000000_19;
import Y.AObjectS134S0300000_33;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.mob.PlayFinishObserveParam;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CommentSlidesPhotosParams;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class FeedPhotosOptComponent extends IExtendBusinessFeedComponent<InterfaceC861103Hy, InterfaceC1036500cyD> {

    /* renamed from: m, reason: collision with root package name */
    public Aweme f7793m;
    public ICommonHorizonView n;
    public View o;
    public boolean p;
    public final Lazy q;
    public final Lazy r;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedPhotosOptComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent
    public final Class<InterfaceC861103Hy> LJL() {
        return InterfaceC861103Hy.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent
    public final Class<InterfaceC1036500cyD> LJLIL() {
        return InterfaceC1036500cyD.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1036500cyD.class, C1673280tXH.LIZ);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC20106713f4.class, (C1656910t6s) this.r.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public /* bridge */ /* synthetic */ void onInternalEvent(Object obj) {
        onInternalEvent((C21629419e5) obj);
    }

    public final void LJLJJLL(Fragment fragment) {
        PhotosService.LIZIZ.LJJLIIIJLJLI(new PlayFinishObserveParam(LJJLIIJ(), fragment, new ALambdaS917S0100000_33(this, 95), new ALambdaS864S0100000_33(this, 109), null, false));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPhotosOptComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.q = LazyKt__LazyJVMKt.lazy((FeedPhotosOptComponent$mainThread$2) new Function0<Handler>() { // from class: com.bytedance.ies.ugc.aweme.photos.feed.entrance.slidesphotos.FeedPhotosOptComponent$mainThread$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "FeedPhotosOptComponent$mainThread$2_invoke");
                return transmitHandler;
            }
        });
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(this, feedContext, 3));
    }

    public final void LJLJL(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_opt", 1);
        eventMapBuilderNewBuilder.appendParam("enter_from", getEventType());
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fail_photos_finish", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.feed.entrance.slidesphotos.FeedPhotosOptComponent", "com.bytedance.ies.ugc.aweme.photos.feed.entrance.slidesphotos.FeedPhotosOptComponent", "mobFinishFail", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        IFeedSlidesPhotosVM feedSlidesPhotosVM;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null && (feedSlidesPhotosVM = currentViewHolderP.getFeedSlidesPhotosVM()) != null && Intrinsics.areEqual(feedSlidesPhotosVM.D31().getValue(), Boolean.TRUE)) {
            feedSlidesPhotosVM.QW(false, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        IFeedSlidesPhotosVM feedSlidesPhotosVM;
        C1657820t8L c1657820t8LBh0;
        super.onPageSelected(i);
        this.f7793m = getCurrentAweme();
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        ICommonHorizonView iCommonHorizonView = null;
        if (currentViewHolder != null && (feedSlidesPhotosVM = currentViewHolder.getFeedSlidesPhotosVM()) != null && (c1657820t8LBh0 = feedSlidesPhotosVM.bh0()) != null) {
            iCommonHorizonView = (ICommonHorizonView) c1657820t8LBh0.getValue();
        }
        this.n = iCommonHorizonView;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSlidesPhotoSelectedEvent(C1656760t6d event) {
        String aid;
        IFeedViewHolder currentViewHolder;
        IFeedSlidesPhotosVM feedSlidesPhotosVM;
        C1657820t8L c1657820t8LBh0;
        Intrinsics.checkNotNullParameter(event, "event");
        ICommonHorizonView iCommonHorizonView = this.n;
        if ((iCommonHorizonView != null || ((currentViewHolder = getCurrentViewHolder()) != null && (feedSlidesPhotosVM = currentViewHolder.getFeedSlidesPhotosVM()) != null && (c1657820t8LBh0 = feedSlidesPhotosVM.bh0()) != null && (iCommonHorizonView = (ICommonHorizonView) c1657820t8LBh0.getValue()) != null)) && IPadCommonServiceDelegate.INSTANCE.LJII()) {
            String str = event.LIZIZ;
            Aweme aweme = this.f7793m;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(str, aid) && iCommonHorizonView.getCurrentPosition() != event.LIZJ) {
                View view = this.o;
                if (view != null) {
                    view.setTransitionName(null);
                }
                iCommonHorizonView.setCurrentPosition(event.LIZJ, false, 0L);
                View pinchOriginView = iCommonHorizonView.getPinchOriginView();
                this.o = pinchOriginView;
                if (pinchOriginView != null) {
                    pinchOriginView.setTransitionName("slides_share_element_image_iv");
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    public void onInternalEvent(C21629419e5 c21629419e5) {
        Integer numValueOf;
        Integer numLIZLLL;
        super.onInternalEvent(c21629419e5);
        Aweme wrappedOriginalAweme = null;
        if (c21629419e5 != null && (numValueOf = Integer.valueOf(c21629419e5.LIZ)) != null) {
            if (numValueOf.intValue() == 7) {
                Object obj = c21629419e5.LIZIZ;
                if (obj instanceof CommentSlidesPhotosParams) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.CommentSlidesPhotosParams");
                    CommentSlidesPhotosParams commentSlidesPhotosParams = (CommentSlidesPhotosParams) obj;
                    Aweme awemeLIZ = commentSlidesPhotosParams.LIZ();
                    if (awemeLIZ != null && (numLIZLLL = commentSlidesPhotosParams.LIZLLL()) != null && numLIZLLL.intValue() == 4) {
                        FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
                        String eventType = getEventType();
                        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
                        if (currentViewHolder != null) {
                            wrappedOriginalAweme = currentViewHolder.getWrappedOriginalAweme();
                        }
                        if (familiarFeedService.isFeedMixAggregatedEnabled(eventType, wrappedOriginalAweme) || (true ^ C21621719cq.LJJ(getCurrentViewHolder()))) {
                            String strLIZIZ = commentSlidesPhotosParams.LIZIZ();
                            if (strLIZIZ == null) {
                                strLIZIZ = "";
                            }
                            LJLL(awemeLIZ, strLIZIZ);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 43) {
                Object obj2 = c21629419e5.LIZIZ;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<*>");
                Object[] objArr = (Object[]) obj2;
                if (objArr.length < 2) {
                    return;
                }
                Object obj3 = objArr[0];
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                Aweme aweme = (Aweme) obj3;
                if (C19452010wl.LIZIZ.LJ().LIZJ(new C1973707hU(aweme)) || !C1664950tJq.LJII(aweme) || C21621719cq.LJJ(getCurrentViewHolder())) {
                    return;
                }
                LJLL(aweme, "danmu");
                return;
            }
            if (numValueOf.intValue() == 69) {
                if (this.a.feedPlayerContext().LIZIZ.checkIfShouldNotResumePlayP()) {
                    return;
                }
                this.a.feedPlayerContext().LJJIL(getCurrentAweme());
            } else {
                if (numValueOf.intValue() == 70) {
                    Object obj4 = c21629419e5.LIZIZ;
                    if (!(obj4 instanceof Aweme)) {
                        return;
                    }
                    LJLL((Aweme) obj4, c21629419e5.LJIIL);
                    return;
                }
                if (numValueOf.intValue() != 55) {
                    return;
                }
                Object obj5 = c21629419e5.LIZIZ;
                if (!(obj5 instanceof C1075890dzk) || !TextUtils.equals(((C1075890dzk) obj5).LIZ, "on_page_selected")) {
                    return;
                }
                this.f7793m = getCurrentAweme();
            }
        }
    }

    public final void LJLL(Aweme aweme, String str) {
        if (aweme == null || this.p) {
            return;
        }
        this.p = true;
        ((Handler) this.q.getValue()).postDelayed(new Runnable() { // from class: X.0t6r
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.p = false;
            }
        }, 1000L);
        C1036510cyE c1036510cyE = new C1036510cyE(aweme, this.a);
        c1036510cyE.LIZJ = str;
        Iterator it = CollectionsKt___CollectionsKt.sortedWith(LJLJI(), new AComparatorS72S0000000_19(15)).iterator();
        while (it.hasNext() && !((InterfaceC1036500cyD) it.next()).LJIIIZ(c1036510cyE)) {
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
        Fragment fragment = getFragment();
        if (fragment != null) {
            if (LJJLIIJ() instanceof IMainActivity) {
                QPlayVM qPlayVM = (QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class);
                qPlayVM.c.observe(fragment, new AObjectS134S0300000_33(qPlayVM, this, fragment, 0));
            } else {
                LJLJJLL(fragment);
            }
            if (Intrinsics.areEqual(getEventType(), "homepage_hot")) {
                ((QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class)).b.observe(fragment, new C851003Eb(new ALambdaS885S0100000_1(this, 33)));
            }
        }
        Fragment fragment2 = getFragment();
        if (fragment2 != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment2);
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1036500cyD.class, C1673280tXH.LIZ);
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC20106713f4.class, (C1656910t6s) this.r.getValue());
        }
    }
}
