package com.ss.android.ugc.aweme.base.module.player.widget.tag.module;

import O.O;
import X.C0Y4Z;
import X.C1748690vUu;
import X.C870700Xyz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoHotSearchTagModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoHotSearchTagModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.BOTTOM_BAR_SUB_MODULE;
    }

    public SearchVideoHotSearchTagModule() {
        super(0, 3);
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.BOTTOM_BAR_HOT_SEARCH.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsJVMKt.listOf(new SearchVideoHotSearchLeftTopTagModule());
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        List<CoCreatorStruct> list;
        List<VideoTag> videoTags;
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
            if (searchCardParams2 != null && searchCardParams2.LIZIZ()) {
                return 8;
            }
            int iLJFF = C0Y4Z.LJFF(aweme);
            if (1 <= iLJFF && iLJFF < 3) {
                return 8;
            }
            Video video = aweme.getVideo();
            if (video != null && (videoTags = video.getVideoTags()) != null && C1748690vUu.LIZIZ(videoTags)) {
                return 8;
            }
            CooperationInfoStruct cooperationInfoStruct = aweme.cooperationInfo;
            if (cooperationInfoStruct != null && (list = cooperationInfoStruct.coCreators) != null && !list.isEmpty()) {
                return 8;
            }
            String eventType = ((SearchCardParams) qModel).getEventType();
            if (eventType == null) {
                eventType = "";
            }
            if (C870700Xyz.LJIIJJI(this.d, aweme, eventType)) {
                Log.i("search_video_bottom_bar", O.C("SearchVideoHotSearchTagModule entryVisibility: visible， desc: ", aweme.getDesc()));
                return 0;
            }
            Log.i("search_video_bottom_bar", O.C("SearchVideoHotSearchTagModule entryVisibility: GONE， desc: ", aweme.getDesc()));
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-2, -2));
        return frameLayout;
    }
}
