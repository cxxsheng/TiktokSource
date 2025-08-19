package com.ss.android.ugc.aweme.base.module.player.widget.bottombar;

import X.C0Y2T;
import X.C0Y5K;
import X.C1699130uCy;
import X.C861420Xk1;
import X.C864500Xoz;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.discover.mixfeed.components.bottombar.BottomBarComponentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.quick.component.digg.util.QGroupPresenterExt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarStyleAB;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoMixEnterModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoMixEnterModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.BOTTOM_BAR_SUB_MODULE;
    }

    public SearchVideoMixEnterModule() {
        super(0, 3);
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.BOTTOM_BAR_MIX_ENTER.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenterExt qGroupPresenterExt = new QGroupPresenterExt();
        if (!SearchBottomBarStyleAB.LIZ()) {
            qGroupPresenterExt.add(new SearchVideoMixEnterPresenter());
            return qGroupPresenterExt;
        }
        qGroupPresenterExt.add(new SearchBasePresenter() { // from class: X.0Xk6
            public final AObjectS159S0100000_21 i = new AObjectS159S0100000_21(this, 114);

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
        SearchCardParams searchCardParams;
        Aweme aweme;
        boolean z = qModel instanceof SearchCardParams;
        SearchCardParams searchCardParams2 = null;
        if (z) {
            searchCardParams = (SearchCardParams) qModel;
        } else {
            searchCardParams = null;
        }
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null) {
            if (z) {
                searchCardParams2 = (SearchCardParams) qModel;
            }
            boolean z2 = true;
            if (searchCardParams2 != null && searchCardParams2.LIZIZ()) {
                return 8;
            }
            boolean zLJJII = C1699130uCy.LJJII(aweme, true);
            MixStruct mixInfo = aweme.getMixInfo();
            if (mixInfo == null || mixInfo.mixType != 5) {
                z2 = false;
            }
            if (zLJJII && !z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchVideoMixEnterModule entryVisibility: Visible， desc: ");
                sb.append(aweme.getDesc());
                Log.i("search_video_bottom_bar", StringBuilderCache.release(sb));
                return 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SearchVideoMixEnterModule entryVisibility: GONE， desc: ");
            sb2.append(aweme.getDesc());
            Log.i("search_video_bottom_bar", StringBuilderCache.release(sb2));
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIL(Aweme data, Map dirtyFields) {
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        Set set = (Set) dirtyFields.get(data);
        if (set != null && set.contains("mix_info")) {
            C0Y5K.LIZIZ(getUiManager(), this, this.b);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (SearchBottomBarStyleAB.LIZJ()) {
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
            return frameLayout;
        }
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d11a7);
    }
}
