package com.ss.android.ugc.aweme.dislike.presenter;

import X.C1898540zOb;
import X.C1898550zOc;
import X.C192240102p;
import X.C21625019dN;
import X.C788780Uq9;
import X.C817430VvG;
import X.C948703gY;
import Y.AObserverS272S0100000_44;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dislike.ui.DislikeLottieAnimationView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.zoominsizemanager.DislikeUISizeManager;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes40.dex */
public final class FeedDislikePresenter extends FeedDislikeBasePresenter {
    public FeedItemFragmentVM w;
    public boolean y;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 274));
    public final String x = "dislike_button";

    @Override // com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeBasePresenter
    public final void LJJJLL(Context context, CharSequence charSequence, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeBasePresenter
    public final String LJJJJLL() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        EventBusWrapper.unregister(this);
    }

    public final DislikeLottieAnimationView LJJL() {
        return (DislikeLottieAnimationView) this.v.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        if (!getQuery().LJIIZILJ()) {
            return;
        }
        LJJLI("dislike_show", this.x);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJIZL(int i) {
        getQuery().LJJ(new ALambdaS875S0100000_44(this, 275));
    }

    @Subscribe
    public final void onAwemeRevocableDislikeEvent(C948703gY event) {
        DislikeLottieAnimationView dislikeLottieAnimationViewLJJL;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZ && (dislikeLottieAnimationViewLJJL = LJJL()) != null) {
            dislikeLottieAnimationViewLJJL.cancelAnimation();
            dislikeLottieAnimationViewLJJL.setProgress(0.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        QLiveData<C788780Uq9> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.w = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.A4) != null) {
            qLiveData.observe(fragment, new AObserverS272S0100000_44(this, 13));
        }
    }

    @Subscribe
    public final void onDislikeUpdate(C21625019dN data) {
        String aid;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!Intrinsics.areEqual(data.LIZIZ, "dislike_button")) {
            String str = data.LIZ;
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            String aid2 = null;
            if (awemeLJJIJLIJ != null) {
                aid = awemeLJJIJLIJ.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("交互区dislike接收事件, aweme ");
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null) {
                    aid2 = awemeLJJIJLIJ2.getAid();
                }
                sb.append(aid2);
                StringBuilderCache.release(sb);
                getQuery().LJJ(new ALambdaS569S0200000_44(this, data, 32));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        String strLIZIZ;
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        DislikeLottieAnimationView dislikeLottieAnimationViewLJJL = LJJL();
        if (dislikeLottieAnimationViewLJJL != null) {
            Aweme aweme = null;
            if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
                aweme = videoItemParams.getAweme();
            }
            dislikeLottieAnimationViewLJJL.setIconEnable(Boolean.valueOf(C192240102p.LIZ(aweme)));
        }
        C1898550zOc c1898550zOc = C1898540zOb.LIZ;
        if (c1898550zOc.LIZJ()) {
            strLIZIZ = c1898550zOc.LIZIZ();
        } else {
            strLIZIZ = "不喜欢";
        }
        getQuery().LJIIJ(R.id.f8__res_0x7f0a2c3b).LJJIII(strLIZIZ);
        getQuery().LJIIJ(R.id.f8__res_0x7f0a2c3b).LJJIJ(C817430VvG.LIZIZ(Float.valueOf(DislikeUISizeManager.Companion.LIZ())), 1);
        getQuery().LJJ(new ALambdaS569S0200000_44(this, view, 31));
    }

    public final void LJJLI(String str, String str2) {
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String eventType = LJJIZ().getEventType();
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        Aweme aweme = LJJIZ().getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("author_id", LJJIZ().getAweme().getAuthorUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dislike.presenter.FeedDislikePresenter", "com.ss.android.ugc.aweme.dislike.presenter.FeedDislikePresenter", "logEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
