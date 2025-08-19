package com.ss.android.ugc.aweme.base.module.player.widget.bottombar;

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
import com.ss.android.ugc.aweme.flowfeed.utils.ReadingBarHelper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoReadingEnterModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoReadingEnterModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.BOTTOM_BAR_SUB_MODULE;
    }

    public SearchVideoReadingEnterModule() {
        super(0, 3);
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.BOTTOM_BAR_READING_ENTER.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenterExt qGroupPresenterExt = new QGroupPresenterExt();
        qGroupPresenterExt.add(new SearchVideoReadingEnterPresenter());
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
        if (ReadingBarHelper.LIZIZ(aweme, Boolean.TRUE, eventType)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchVideoReadingEnterModule entryVisibility: Visible， desc: ");
            sb.append(aweme.getDesc());
            Log.i("search_video_bottom_bar", StringBuilderCache.release(sb));
            return 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchVideoReadingEnterModule entryVisibility: GONE， desc: ");
        sb2.append(aweme.getDesc());
        Log.i("search_video_bottom_bar", StringBuilderCache.release(sb2));
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d11a8);
    }
}
