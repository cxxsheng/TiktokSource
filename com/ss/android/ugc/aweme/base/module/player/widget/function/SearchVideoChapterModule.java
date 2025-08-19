package com.ss.android.ugc.aweme.base.module.player.widget.function;

import X.C850710XIs;
import X.C861030XjO;
import X.C870700Xyz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoChapterModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoChapterModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.ANCHOR_NORMAL_SUB_MODULE;
    }

    public SearchVideoChapterModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C861030XjO();
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.VIDEO_CHAPTER_ENTER.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        if (qModel instanceof SearchCardParams) {
            searchCardParams = (SearchCardParams) qModel;
        } else {
            searchCardParams = null;
        }
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null) {
            return 8;
        }
        if (C870700Xyz.LJIIZILJ(aweme)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchVideoChapterModule entryVisibility: Visible， desc: ");
            sb.append(aweme.getDesc());
            Log.i("search_video_bottom_bar_above", StringBuilderCache.release(sb));
            return 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchVideoChapterModule entryVisibility: GONE， desc: ");
        sb2.append(aweme.getDesc());
        Log.i("search_video_bottom_bar_above", StringBuilderCache.release(sb2));
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f3a);
        ViewGroup.LayoutParams layoutParams2 = viewLJIIZILJ.getLayoutParams();
        if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
            layoutParams = new FrameLayout.LayoutParams(viewLJIIZILJ.getLayoutParams());
        }
        layoutParams.topMargin = (int) C850710XIs.LIZIZ(8);
        layoutParams.height = (int) C850710XIs.LIZIZ(45);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, layoutParams);
        return viewLJIIZILJ;
    }
}
