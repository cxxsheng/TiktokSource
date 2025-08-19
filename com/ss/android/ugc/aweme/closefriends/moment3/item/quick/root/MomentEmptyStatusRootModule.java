package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bridge.CloseFriendsMomentPageBridgePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bridge.MomentFirstFramePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.MomentItemColorPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.emptystatus.MomentEmptyStatusPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.emptystatus.MomentPageLoadingOverlapPresenter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes24.dex */
public final class MomentEmptyStatusRootModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MomentEmptyStatusRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new CloseFriendsMomentPageBridgePresenter());
        qGroupPresenter2.add(new MomentEmptyStatusPresenter(this.a));
        qGroupPresenter2.add(new MomentItemColorPresenter());
        qGroupPresenter2.add(new MomentPageLoadingOverlapPresenter());
        qGroupPresenter2.add(new MomentFirstFramePresenter());
        qGroupPresenter2.add(new MomentSyncPresenter() { // from class: X.0mTJ
            @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
            public final boolean V() {
                return true;
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onEmptyItemClickEvent(C05C3 event) {
                FeedItemFragmentVM feedItemFragmentVM;
                QLiveData<Boolean> qLiveData;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.LIZIZ && Intrinsics.areEqual(this.j, "close_friends_moment") && (this.d.LJJ() instanceof DetailFeedParam) && (feedItemFragmentVM = this.i) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE) && hasBind()) {
                    FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
                    if (familiarFeedService.getFamiliar24StoryService().LJIL()) {
                        FragmentActivity fragmentActivityActivity = getQContext().activity();
                        fragmentActivityActivity.overridePendingTransition(R.anim.slide_in_top, R.anim.slide_out_bottom);
                        Intent intent = fragmentActivityActivity.getIntent();
                        if (intent != null) {
                            intent.putExtra("is_story_moment_detail", true);
                        }
                        Intent intent2 = fragmentActivityActivity.getIntent();
                        if (intent2 != null) {
                            intent2.putExtra("back_to", "//aweme/closefriends/moments");
                        }
                        familiarFeedService.getFamiliar24StoryService().LJIIJJI(fragmentActivityActivity, new ALambdaS860S0100000_29(this, 202));
                        IFamiliarCloseFriendsService.DefaultImpls.enterMomentPage$default(C2319041FjH.LIZIZ, getQContext().context(), new MomentPageEnterParamsBuilder(new ALambdaS913S0100000_29(this, 279)), 335544320, null, 8, null);
                    }
                }
            }
        });
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentEmptyStatusRootModule(View rootView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
