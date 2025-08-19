package com.ss.android.ugc.aweme.base.module.player.widget.function;

import X.C0Y50;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchAiRefineExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAIRefineTagModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchAIRefineTagModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C0Y50();
    }

    public SearchAIRefineTagModule() {
        super(null, 0, null, null, 15);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        String generalAbstract;
        if ((qModel instanceof SearchCardParams) && (searchCardParams = (SearchCardParams) qModel) != null && (aweme = searchCardParams.f8617m) != null) {
            if (((Boolean) GeneralSearchAiRefineExp.LIZLLL.getValue()).booleanValue() && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (generalAbstract = searchExtraStruct.getGeneralAbstract()) != null && ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(generalAbstract)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[entryVisibility] Visible ");
                sb.append(aweme.getDesc());
                Log.d("SearchAIRefineTagModule", StringBuilderCache.release(sb));
                return 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[entryVisibility] GONE ");
            sb2.append(aweme.getDesc());
            Log.i("SearchAIRefineTagModule", StringBuilderCache.release(sb2));
            return 8;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f15);
    }
}
