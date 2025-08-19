package com.ss.android.ugc.aweme.base.module.player.widget.bottombar;

import X.C0Y5K;
import X.C861380Xjx;
import X.C870700Xyz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.util.QGroupPresenterExt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoHotSearchBarModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoHotSearchBarModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.BOTTOM_BAR_SUB_MODULE;
    }

    public SearchVideoHotSearchBarModule() {
        super(0, 3);
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.BOTTOM_BAR_HOT_SEARCH.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenterExt qGroupPresenterExt = new QGroupPresenterExt();
        qGroupPresenterExt.add(new C861380Xjx());
        return qGroupPresenterExt;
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
        if (C870700Xyz.LJIIJJI(this.d, aweme, eventType)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchVideoHotSearchBarModule entryVisibility: visible， desc: ");
            sb.append(aweme.getDesc());
            Log.i("search_video_bottom_bar", StringBuilderCache.release(sb));
            return 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchVideoHotSearchBarModule entryVisibility: GONE， desc: ");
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
        if (set != null && set.contains("hot_list")) {
            C0Y5K.LIZIZ(getUiManager(), this, this.b);
        }
    }
}
