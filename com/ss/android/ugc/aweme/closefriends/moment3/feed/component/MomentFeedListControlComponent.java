package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C08CP;
import X.C103Q;
import X.C1232420i4D;
import X.C1402460mUT;
import X.C1402880mV9;
import X.C1404670mY2;
import X.C19362310iI;
import X.C1DCZ;
import X.C2127808Fd;
import X.C382230Ery;
import X.C556160Lkp;
import X.C852103Em;
import X.C958530awS;
import X.InterfaceC1400690mRc;
import X.InterfaceC1405270mZ0;
import X.InterfaceC1659530tB6;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentRecallTextExp;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes24.dex */
public final class MomentFeedListControlComponent extends MomentBaseFeedComponent implements InterfaceC1405270mZ0 {
    public final AObjectS166S0100000_29 o;
    public final AObjectS166S0100000_29 p;
    public final AObjectS166S0100000_29 q;
    public final AObjectS166S0100000_29 r;
    public final AObjectS166S0100000_29 s;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentFeedListControlComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        this.n.LIZ().LJ();
        EventBusWrapper.unregister(this);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LIZIZ(this.o);
        iUserService.LJI(this.p);
        iUserService.LJIILL(this.r);
        iUserService.LJIILLIIL(this.s);
        iUserService.LJJJLL(this.q);
        super.onDestroyView();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotSeeEvent(C958530awS event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.n.LIZ().LIZLLL(event.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFeedListControlComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = new AObjectS166S0100000_29(this, 60);
        this.p = new AObjectS166S0100000_29(this, 59);
        this.q = new AObjectS166S0100000_29(this, 61);
        this.r = new AObjectS166S0100000_29(this, 63);
        this.s = new AObjectS166S0100000_29(this, 62);
    }

    @Subscribe
    public final void onBlockUserBaseEvent(C1232420i4D event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ != 2) {
            return;
        }
        if (1 == event.LIZJ) {
            this.a.feedDataContext().LJIILIIL(event.LIZ, "none");
            this.n.LIZ().LIZLLL(event.LIZ);
            return;
        }
        this.n.LIZ().LIZ(event.LIZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendChangeEvent(C1402460mUT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (CloseFriendsRelationService.LIZIZ.LIZLLL()) {
            return;
        }
        Iterator<T> it = event.LIZIZ.iterator();
        while (it.hasNext()) {
            LJIILJJIL().s0().LIZ((String) it.next(), new C1404670mY2(false, true, false, 29));
        }
    }

    @Override // X.InterfaceC1405270mZ0
    public final void LJJIJIL(Set<String> aid) {
        String strLJIIJJI;
        Intrinsics.checkNotNullParameter(aid, "aid");
        IFeedDataContext iFeedDataContextFeedDataContext = this.a.feedDataContext();
        C2127808Fd c2127808Fd = new C2127808Fd();
        c2127808Fd.LIZ.LIZJ = LJJLIL();
        InterfaceC1400690mRc interfaceC1400690mRcLJJZ = LJJZ();
        if (interfaceC1400690mRcLJJZ != null) {
            strLJIIJJI = interfaceC1400690mRcLJJZ.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        DeleteParams deleteParams = c2127808Fd.LIZ;
        deleteParams.LIZLLL = strLJIIJJI;
        deleteParams.LIZ = 1;
        deleteParams.LIZIZ = 4;
        c2127808Fd.LIZ.LJFF = CollectionsKt___CollectionsKt.toHashSet(aid);
        DeleteParams deleteParamsLIZ = c2127808Fd.LIZ();
        Intrinsics.checkNotNullExpressionValue(deleteParamsLIZ, "build(...)");
        iFeedDataContextFeedDataContext.LIZ(deleteParamsLIZ, "none");
        Context context = getContext();
        if (context == null) {
            return;
        }
        DuxToast.showText(context, (String) MomentRecallTextExp.LIZ.getValue());
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        QArchLiveData<String> qArchLiveData;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        EventBusWrapper.register(this);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(C08CP.LIZ(new ALambdaS913S0100000_29(this, 145)), this.o);
        iUserService.LJIJI(C08CP.LIZ(new ALambdaS913S0100000_29(this, 150)), this.p);
        iUserService.LJII(C08CP.LIZ(new ALambdaS913S0100000_29(this, 149)), this.r);
        iUserService.LJFF(C08CP.LIZ(new ALambdaS913S0100000_29(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)), this.s);
        iUserService.LJIIZILJ(C08CP.LIZ(new ALambdaS913S0100000_29(this, 146)), this.q);
        LifecycleOwner lifecycleOwner2 = lifecycleOwner();
        C1402880mV9 c1402880mV9LJJLI = LJJLI();
        if (c1402880mV9LJJLI != null && (qArchLiveData = c1402880mV9LJJLI.g) != null) {
            qArchLiveData.observe(lifecycleOwner2, new C852103Em(new ALambdaS913S0100000_29(this, 151)));
        }
        LifecycleOwner lifecycleOwner3 = lifecycleOwner();
        if (CloseFriendsRelationService.LIZIZ.LIZLLL()) {
            CloseFriendsDataService.INSTANCE.LIZJ(C382230Ery.LIZ(new ALambdaS922S0100000_38(lifecycleOwner3, 196)), new ALambdaS913S0100000_29(this, 144));
        }
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            C1DCZ.LIZIZ.LIZIZ().LIZ().LIZ(new C103Q(lifecycleOwner(), "moment_observe"), new ALambdaS913S0100000_29(this, 148));
        }
    }
}
