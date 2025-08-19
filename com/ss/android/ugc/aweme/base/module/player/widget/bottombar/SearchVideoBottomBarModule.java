package com.ss.android.ugc.aweme.base.module.player.widget.bottombar;

import X.C0Y5K;
import X.C863580XnV;
import X.C865830Xr8;
import X.InterfaceC863380XnB;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.quick.component.digg.util.QGroupPresenterExt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarStyleAB;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoBottomBarModule extends SearchPriorityModule {
    public final List<QUIModule> i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoBottomBarModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.BOTTOM_BAR;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QGroupPresenterExt();
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.BOTTOM_BAR_ENTER.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        List<QUIModule> list = this.i;
        if (list == null) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new SearchPriorityModule[]{new SearchVideoMixEnterModule(), new SearchVideoPlayletBarModule(), new SearchVideoRelatedEnterModule(), new SearchVideoHotSearchBarModule(), new SearchVideoReadingEnterModule()});
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        SearchCardParams searchCardParams;
        C863580XnV c863580XnV;
        boolean z = qModel instanceof SearchCardParams;
        SearchCardParams searchCardParams2 = null;
        if (z && (searchCardParams = (SearchCardParams) qModel) != null && searchCardParams.f8617m != null && !SearchBottomBarStyleAB.LIZLLL() && !SearchBottomBarStyleAB.LJ()) {
            Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.module.player.newplayer.config.SPlayerConfigProvider");
            C865830Xr8 config = ((InterfaceC863380XnB) qModel).getConfig();
            if (config == null || (c863580XnV = config.LIZ) == null || c863580XnV.LIZ == null) {
                if (z) {
                    searchCardParams2 = (SearchCardParams) qModel;
                }
                if (searchCardParams2 == null || !searchCardParams2.k) {
                    return 0;
                }
                return 8;
            }
            return 8;
        }
        return 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchVideoBottomBarModule(int i, List<? extends QUIModule> list) {
        super(i, 2);
        this.i = list;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        frameLayout.setId(R.id.xh5);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoBottomBarModule.onCreateView()");
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIL(Aweme data, Map dirtyFields) {
        Set set;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        Set set2 = null;
        if (data.getStatus() == null) {
            set = null;
        } else {
            AwemeStatus status = data.getStatus();
            Intrinsics.checkNotNull(status);
            set = (Set) dirtyFields.get(status);
        }
        if (data.getSearchExtraStruct() != null) {
            SearchExtraStruct searchExtraStruct = data.getSearchExtraStruct();
            Intrinsics.checkNotNull(searchExtraStruct);
            set2 = (Set) dirtyFields.get(searchExtraStruct);
        }
        if (set2 != null && (set2.contains("searchShopStruct") || set2.contains("viewControlStruct"))) {
            z = true;
        } else {
            z = false;
        }
        if (set != null && set.contains("anchor_info")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2 || (set != null && set.contains("mix_info"))) {
            C0Y5K.LIZIZ(getUiManager(), this, this.b);
        }
    }
}
