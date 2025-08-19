package com.ss.android.ugc.aweme.base.module.player.cover;

import X.C0Y4Z;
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
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PaidCoverModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "cover";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PaidCoverModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.VIDEO_COVER_SUB_MODULE;
    }

    public PaidCoverModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new PaidCoverPresenter();
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.VIDEO_COVER_PAID.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        if ((qModel instanceof SearchCardParams) && (searchCardParams = (SearchCardParams) qModel) != null && (aweme = searchCardParams.f8617m) != null) {
            if (C0Y4Z.LIZJ(aweme)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PaidCoverModule entryVisibility: visible， desc: ");
                sb.append(aweme.getDesc());
                Log.i("search_video_cover", StringBuilderCache.release(sb));
                return 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PaidCoverModule entryVisibility: gone， desc: ");
            sb2.append(aweme.getDesc());
            Log.i("search_video_cover", StringBuilderCache.release(sb2));
            return 8;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d3110);
    }
}
