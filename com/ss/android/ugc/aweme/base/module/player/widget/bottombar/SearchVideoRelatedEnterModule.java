package com.ss.android.ugc.aweme.base.module.player.widget.bottombar;

import X.C1699130uCy;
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
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.quick.component.digg.util.QGroupPresenterExt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoRelatedEnterModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoRelatedEnterModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.BOTTOM_BAR_SUB_MODULE;
    }

    public SearchVideoRelatedEnterModule() {
        super(0, 3);
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.BOTTOM_BAR_RELATED_ENTER.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenterExt qGroupPresenterExt = new QGroupPresenterExt();
        qGroupPresenterExt.add(new SearchVideoRelatedEnterPresenter());
        return qGroupPresenterExt;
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
            if (zLJJII && z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchVideoRelatedEnterModule entryVisibility: Visible， desc: ");
                sb.append(aweme.getDesc());
                Log.i("search_video_bottom_bar", StringBuilderCache.release(sb));
                return 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SearchVideoRelatedEnterModule entryVisibility: GONE， desc: ");
            sb2.append(aweme.getDesc());
            Log.i("search_video_bottom_bar", StringBuilderCache.release(sb2));
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d11a9);
    }
}
