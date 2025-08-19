package com.ss.android.ugc.aweme.aggregation.component;

import X.AbstractC21647719h2;
import X.C08CP;
import X.C1655110t3y;
import X.C1681480tkV;
import X.C1969907gs;
import X.C2002107m4;
import X.C2081007yn;
import X.C21629419e5;
import X.C21629519e6;
import X.C556160Lkp;
import X.C778070UXi;
import X.InterfaceC1657860t8P;
import X.InterfaceC1658660t9h;
import X.InterfaceC1659530tB6;
import X.InterfaceC1969607gp;
import X.InterfaceC20129413ij;
import X.RunnableC1654320t2h;
import Y.AObjectS170S0100000_33;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.helper.MeteorVideoPlayStrategyHelper;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.friends.model.FriendStatusChangeEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public class FeedStoryComponent extends AbsFeedComponent implements InterfaceC20129413ij {
    public InterfaceC1657860t8P j;
    public final TransmitHandler k;
    public RunnableC1654320t2h l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS170S0100000_33 f8530m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedStoryComponent";
    }

    public final IFeedViewHolder LJJZ() {
        IFeedViewHolder iFeedViewHolderLJI = this.a.feedStoryContext().LJI();
        if (!(iFeedViewHolderLJI instanceof IFeedViewHolder)) {
            return null;
        }
        return iFeedViewHolderLJI;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        C556160Lkp.LIZ.LJIILJJIL(this.f8530m);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        C556160Lkp.LIZ.LJIILJJIL(this.f8530m);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public /* bridge */ /* synthetic */ void onInternalEvent(Object obj) {
        onInternalEvent((C21629419e5) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedStoryComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedStoryComponent_<init>_mHandler");
        this.k = transmitHandler;
        this.f8530m = new AObjectS170S0100000_33(this, 46);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChangeStoryToNormalEvent(C1969907gs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        if (!TextUtils.equals(null, getEventType())) {
            return;
        }
        if (this.j == null) {
            C2081007yn c2081007yn = new C2081007yn();
            c2081007yn.LIZJ = null;
            EventBusWrapper.post(c2081007yn);
            return;
        }
        throw null;
    }

    @Subscribe
    public final void onFollowStatusEvent(FollowStatus followStatus) {
        boolean z;
        if (followStatus == null || !AggregatedPlayerRefactorExperiment.LJFF()) {
            return;
        }
        if (!TextUtils.equals(getEventType(), "homepage_hot") && !TextUtils.equals(getEventType(), "homepage_follow")) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1657860t8P interfaceC1657860t8P = this.j;
        if (interfaceC1657860t8P != null) {
            interfaceC1657860t8P.kS0(followStatus, z);
        }
        if (followStatus.getFollowStatus() == 0) {
            String userId = followStatus.getUserId();
            Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
            LJL(-1, userId);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        if (this.a.feedStoryContext().LJII()) {
            if (!EventBusWrapper.isRegistered(this)) {
                EventBusWrapper.register(this);
            }
            InterfaceC1657860t8P interfaceC1657860t8P = this.j;
            if (interfaceC1657860t8P != null) {
                Aweme awemeLJ = this.a.feedStoryContext().LJ();
                if (awemeLJ != null) {
                    awemeLJ.getAid();
                }
                interfaceC1657860t8P.Fr0();
                return;
            }
            return;
        }
        InterfaceC1657860t8P interfaceC1657860t8P2 = this.j;
        if (interfaceC1657860t8P2 == null) {
            return;
        }
        interfaceC1657860t8P2.Fr0();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFriendStatusChangeEvent(FriendStatusChangeEvent event) {
        String uid;
        List<Aweme> listMG;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!AggregatedPlayerRefactorExperiment.LJFF()) {
            return;
        }
        for (Aweme aweme : this.a.feedDataContext().v3()) {
            if (C21629519e6.LJJLIIIJLJLI(aweme)) {
                User author = aweme.getAuthor();
                if (author != null) {
                    uid = author.getUid();
                } else {
                    uid = null;
                }
                if (Intrinsics.areEqual(uid, event.LIZIZ())) {
                    User author2 = aweme.getAuthor();
                    if (author2 != null) {
                        author2.newFriendType = event.LIZ();
                    }
                    InterfaceC1657860t8P interfaceC1657860t8P = this.j;
                    if (interfaceC1657860t8P != null && (listMG = interfaceC1657860t8P.MG(aweme)) != null) {
                        Iterator<T> it = listMG.iterator();
                        while (it.hasNext()) {
                            User author3 = ((Aweme) it.next()).getAuthor();
                            if (author3 != null) {
                                author3.newFriendType = event.LIZ();
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0253  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onInternalEvent(X.C21629419e5 r17) {
        /*
            Method dump skipped, instructions count: 810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.component.FeedStoryComponent.onInternalEvent(X.19e5):void");
    }

    @Override // X.InterfaceC20129413ij
    public final void LIZJ(long j, String str) {
        InterfaceC1657860t8P interfaceC1657860t8P;
        if (AggregatedPlayerRefactorExperiment.LJFF() && (interfaceC1657860t8P = this.j) != null) {
            interfaceC1657860t8P.onPlayTimeEvent(str, j);
        }
    }

    public final void LJL(int i, String str) {
        InterfaceC1657860t8P interfaceC1657860t8P;
        if ((TextUtils.equals(getEventType(), "homepage_hot") || TextUtils.equals(getEventType(), "homepage_follow")) && (interfaceC1657860t8P = this.j) != null) {
            interfaceC1657860t8P.D80(i, str);
        }
    }

    public final void LJLIL(IFeedViewHolder iFeedViewHolder, Aweme aweme) {
        int i;
        ArrayList<String> arrayList = C778070UXi.LIZ;
        C778070UXi.LIZIZ = aweme;
        String strLJJIJL = this.a.feedPlayerContext().LJJIJL(aweme, false, iFeedViewHolder);
        InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
        int i2 = !TextUtils.equals(strLJJIJL, "20") ? 1 : 0;
        if (aweme != null && aweme.isImage()) {
            i = 1;
        } else {
            i = 0;
        }
        interfaceC1658660t9hLJIJJLI.LIZIZ(i2, i);
        if (!C21629519e6.LJIILJJIL(aweme) && aweme != null && aweme.isCanPlay()) {
            InterfaceC1969607gp interfaceC1969607gp = this.a.feedPlayerContext().LIZIZ.mPlayerController;
            if (interfaceC1969607gp != null) {
                ((PlayerControllerV2) interfaceC1969607gp).LJJIJIIJI();
            }
            this.a.feedPlayerContext().LIZ.LJJIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null && fragment.getActivity() != null) {
            InterfaceC1657860t8P interfaceC1657860t8PLJIIL = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, getEventType());
            this.j = interfaceC1657860t8PLJIIL;
            if (interfaceC1657860t8PLJIIL != null) {
                interfaceC1657860t8PLJIIL.Qm0(fragment, new AObjectS170S0100000_33(this, 47));
            }
            if (AggregatedPlayerRefactorExperiment.LJFF()) {
                IUserService iUserService = C556160Lkp.LIZ;
                iUserService.LJJIIJ(C08CP.LIZ(new ALambdaS897S0100000_13(fragment, 61)), this.f8530m);
                iUserService.LJFF(C08CP.LIZ(new ALambdaS897S0100000_13(fragment, 62)), new AObjectS170S0100000_33(this, 48));
                this.a.feedMobContext().LJI(this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.0t2h, java.lang.Runnable] */
    public final void LJLJI(final Aweme aweme, final IFeedViewHolder iFeedViewHolder, C1655110t3y c1655110t3y) {
        BaseListFragmentPanel baseListFragmentPanel;
        AbstractC21647719h2 scrollSwitchStateManagerP;
        MeteorVideoPlayStrategyHelper.LIZ.getClass();
        MeteorVideoPlayStrategyHelper.LIZJ(aweme);
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null) {
            if (baseListFragmentPanel.getUserVisibleHint()) {
                baseListFragmentPanel.onStoryPageSelectVisible(aweme);
                C2002107m4.cl1(LJJLIIJ(), aweme);
                IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(LJJLIIJ(), getEventType());
                if (pinchViewModel != null && pinchViewModel.Eg1() && (scrollSwitchStateManagerP = this.a.getScrollSwitchStateManagerP(LJJLIIJ())) != null) {
                    scrollSwitchStateManagerP.Ol1("FeedStoryComponent#tryPlayStory", false);
                }
            }
            if (iFeedViewHolder != null && iFeedViewHolder.getViewHolderType() == 10) {
                return;
            }
            EventBusWrapper.post(new C1681480tkV(this.a.getPageTypeP(), aweme, baseListFragmentPanel, getEventType()));
            long j = c1655110t3y.LJI;
            if (j > 0) {
                RunnableC1654320t2h runnableC1654320t2h = this.l;
                if (runnableC1654320t2h != null) {
                    QmiHandler.removeCallbacks2(this.k, runnableC1654320t2h);
                }
                if (C778070UXi.LIZIZ == aweme) {
                    this.a.feedPlayerContext().LJIIJ().stopPlay();
                    LJLIL(iFeedViewHolder, aweme);
                    return;
                } else {
                    ?? r3 = new Runnable() { // from class: X.0t2h
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a.feedPlayerContext().LJIIJ().stopPlay();
                            this.a.LJLIL(iFeedViewHolder, aweme);
                        }
                    };
                    this.k.postDelayed(r3, j);
                    this.l = r3;
                    return;
                }
            }
            LJLIL(iFeedViewHolder, aweme);
        }
    }
}
