package com.ss.android.ugc.aweme.poi.anchor;

import X.C0LND;
import X.C1043940dAD;
import X.C1083730eCO;
import X.C1140260ffZ;
import X.C16AX;
import X.InterfaceC1659530tB6;
import Y.ACallableS412S0100000_25;
import android.os.Bundle;
import bolts.Task;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes19.dex */
public final class PoiAnchorComponent extends AbsFeedComponent {
    public Function0<Unit> j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PoiAnchorComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        Function0<Unit> function0 = this.j;
        if (function0 != null) {
            function0.invoke();
        }
        this.j = null;
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiAnchorComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        Task.callInBackground(new ACallableS412S0100000_25(this, 14));
    }

    @Subscribe
    public final void onLiveStatusEvent(RoomStatusEvent roomStatusEvent) {
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        QLiveData<C16AX> qLiveData;
        if (roomStatusEvent != null && (currentViewHolderP = this.a.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.H4) != null) {
            qLiveData.postValue(new C1140260ffZ(roomStatusEvent));
        }
    }

    @Subscribe
    public final void onEvent(C0LND event) {
        FeedItemFragmentVM feedVM;
        QLiveData<C16AX> qLiveData;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.H4) != null) {
            System.currentTimeMillis();
            Aweme aweme = event.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            qLiveData.postValue(new C16AX(1, aid));
        }
    }

    @Subscribe
    public final void onEvent(C1043940dAD event) {
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        QLiveData<C16AX> qLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 0 && (currentViewHolderP = this.a.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.H4) != null) {
            System.currentTimeMillis();
            qLiveData.postValue(new C16AX(2, event.LIZIZ));
        }
    }

    @Subscribe
    public final void onEvent(C1083730eCO event) {
        FeedItemFragmentVM feedVM;
        QLiveData<C16AX> qLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.H4) != null) {
            System.currentTimeMillis();
            qLiveData.postValue(new C16AX(1, event.LIZ));
        }
    }
}
