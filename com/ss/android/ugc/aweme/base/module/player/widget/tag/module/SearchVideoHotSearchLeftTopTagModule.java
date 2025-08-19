package com.ss.android.ugc.aweme.base.module.player.widget.tag.module;

import X.C862700Xm5;
import X.C870700Xyz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.util.QGroupPresenterExt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoHotSearchLeftTopTagModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoHotSearchLeftTopTagModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.LEFT_TOP_TAG;
    }

    public SearchVideoHotSearchLeftTopTagModule() {
        super(0, 3);
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.LEFT_TOP_HOT_SEARCH.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenterExt qGroupPresenterExt = new QGroupPresenterExt();
        qGroupPresenterExt.add(new C862700Xm5());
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
            sb.append("SearchVideoHotSearchLeftTopTagModule entryVisibility: visible， desc: ");
            sb.append(aweme.getDesc());
            Log.i("search_video_bottom_bar", StringBuilderCache.release(sb));
            return 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchVideoHotSearchLeftTopTagModule entryVisibility: GONE， desc: ");
        sb2.append(aweme.getDesc());
        Log.i("search_video_bottom_bar", StringBuilderCache.release(sb2));
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f35);
    }
}
