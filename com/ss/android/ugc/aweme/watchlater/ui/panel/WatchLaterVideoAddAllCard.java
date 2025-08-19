package com.ss.android.ugc.aweme.watchlater.ui.panel;

import X.C1499105n8;
import X.C1499305nA;
import X.C565010Lz6;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class WatchLaterVideoAddAllCard extends AbsCard {
    public final FragmentActivity d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 484));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 485));

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d44e4;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
    }

    public WatchLaterVideoAddAllCard(FragmentActivity fragmentActivity) {
        this.d = fragmentActivity;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        C565010Lz6 c565010Lz6;
        if (c2Model instanceof C565010Lz6) {
            c565010Lz6 = (C565010Lz6) c2Model;
        } else {
            c565010Lz6 = null;
        }
        if (c565010Lz6 == null || c565010Lz6.c != 4) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final void onClick(C2Model c2Model, C2ItemViewHolder holder) {
        List<Aweme> listZk1;
        NextLiveData<C1499305nA> nextLiveData;
        Intrinsics.checkNotNullParameter(holder, "holder");
        WatchLaterRecommendVM watchLaterRecommendVM = (WatchLaterRecommendVM) this.f.getValue();
        if (watchLaterRecommendVM != null && (listZk1 = watchLaterRecommendVM.Zk1()) != null) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listZk1, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS354S0000000_2.get$arr$(185), 30, null);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "watch_later_list");
            eventMapBuilderNewBuilder.appendParam("group_id_list", strJoinToString$default);
            eventMapBuilderNewBuilder.appendParam("group_id_cnt", listZk1.size());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_later_recommend_addall", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoAddAllCard", "com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoAddAllCard", "addAllRecommendData", "(Ljava/util/List;)V", "0");
            C1499105n8 c1499105n8 = (C1499105n8) this.e.getValue();
            if (c1499105n8 != null && (nextLiveData = c1499105n8.f1189m) != null) {
                nextLiveData.setValue(new C1499305nA(false, listZk1));
            }
        }
    }
}
