package com.ss.android.ugc.aweme.base.module.player.widget.bottombar;

import X.AbstractC864200XoV;
import X.C0Y2T;
import X.C0Y5K;
import X.C861420Xk1;
import X.C864500Xoz;
import X.C870700Xyz;
import Y.AObjectS159S0100000_21;
import Y.AObjectS77S0200000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.discover.mixfeed.components.bottombar.BottomBarComponentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.component.digg.util.QGroupPresenterExt;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.flowfeed.vh.quick.FeedBottomVideoGroupModuleForSearch;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playlet.experiment.SearchPlayletOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarStyleAB;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoPlayletBarModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoPlayletBarModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.BOTTOM_BAR_SUB_MODULE;
    }

    public SearchVideoPlayletBarModule() {
        super(0, 3);
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.BOTTOM_BAR_PLAYLET_SEARCH.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenterExt qGroupPresenterExt = new QGroupPresenterExt();
        if (!SearchBottomBarStyleAB.LIZ()) {
            qGroupPresenterExt.add(new AbstractC864200XoV() { // from class: X.0Xjy
                public QUIManager i;
                public AObjectS77S0200000_21 j;

                @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                public final void onUnBind() {
                    FragmentActivity fragmentActivity;
                    super.onUnBind();
                    if (SearchPlayletOptExperiment.INSTANCE.getConfig().getNeedContinuePlay()) {
                        Context context = getView().getContext();
                        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(fragmentActivity).get(FeedItemFragmentVM.class);
                            AObjectS77S0200000_21 aObjectS77S0200000_21 = this.j;
                            if (aObjectS77S0200000_21 != null) {
                                feedItemFragmentVM.getPlayletBarClickLiveData().removeObserver(aObjectS77S0200000_21);
                            }
                            this.j = null;
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
                public final void Y(SearchCardParams model) {
                    FragmentActivity fragmentActivity;
                    ViewGroup viewGroup;
                    Intrinsics.checkNotNullParameter(model, "model");
                    if (this.i == null) {
                        QUIManager qUIManager = new QUIManager();
                        FeedBottomVideoGroupModuleForSearch feedBottomVideoGroupModuleForSearch = new FeedBottomVideoGroupModuleForSearch(null);
                        Context context = getView().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        qUIManager.init(feedBottomVideoGroupModuleForSearch, context);
                        View view = getView();
                        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                            viewGroup.addView(qUIManager.rootView());
                        }
                        this.i = qUIManager;
                    }
                    QUIManager qUIManager2 = this.i;
                    if (qUIManager2 != null) {
                        VideoItemParams videoItemParams = new VideoItemParams();
                        videoItemParams.LJLIIIL(model.getEventType());
                        videoItemParams.LJJLIIIJJI(model.f8617m);
                        videoItemParams.isInFlowFeed = true;
                        qUIManager2.bind(FeedBottomVideoGroupModuleForSearch.class, videoItemParams);
                    }
                    if (SearchPlayletOptExperiment.INSTANCE.getConfig().getNeedContinuePlay()) {
                        Context context2 = getView().getContext();
                        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(fragmentActivity).get(FeedItemFragmentVM.class);
                            AObjectS77S0200000_21 aObjectS77S0200000_21 = new AObjectS77S0200000_21(this, model, 1);
                            this.j = aObjectS77S0200000_21;
                            feedItemFragmentVM.getPlayletBarClickLiveData().observe(fragmentActivity, aObjectS77S0200000_21);
                        }
                    }
                }
            });
            return qGroupPresenterExt;
        }
        qGroupPresenterExt.add(new SearchBasePresenter() { // from class: X.0Xk2
            public final AObjectS159S0100000_21 i = new AObjectS159S0100000_21(this, 115);

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void X() {
                QLiveData<Unit> qLiveData;
                super.X();
                C861490Xk8 c861490Xk8 = (C861490Xk8) getQContext().vmOfManager(C861490Xk8.class);
                if (c861490Xk8 != null && (qLiveData = c861490Xk8.e) != null) {
                    qLiveData.observe(getQContext().lifecycleOwner(), this.i);
                }
            }
        });
        return qGroupPresenterExt;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        if (SearchBottomBarStyleAB.LIZJ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new BottomBarComponentModule(new C864500Xoz(new C0Y2T(), new C861420Xk1())));
        }
        return super.subModules();
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        Aweme aweme;
        SearchCardParams searchCardParams;
        boolean z = qModel instanceof SearchCardParams;
        SearchCardParams searchCardParams2 = null;
        if (z) {
            searchCardParams2 = (SearchCardParams) qModel;
        }
        if (searchCardParams2 == null || (aweme = searchCardParams2.f8617m) == null || (z && (searchCardParams = (SearchCardParams) qModel) != null && searchCardParams.LIZIZ())) {
            return 8;
        }
        String eventType = ((SearchCardParams) qModel).getEventType();
        if (eventType == null) {
            eventType = "";
        }
        if (C870700Xyz.LJIIL(aweme, eventType)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchVideoPlayletBarModule entryVisibility: visible， desc: ");
            sb.append(aweme.getDesc());
            Log.i("search_video_bottom_bar", StringBuilderCache.release(sb));
            return 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchVideoPlayletBarModule entryVisibility: GONE， desc: ");
        sb2.append(aweme.getDesc());
        Log.i("search_video_bottom_bar", StringBuilderCache.release(sb2));
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIL(Aweme data, Map dirtyFields) {
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        Set set = (Set) dirtyFields.get(data);
        if (set != null && set.contains("series_info")) {
            C0Y5K.LIZIZ(getUiManager(), this, this.b);
        }
    }
}
