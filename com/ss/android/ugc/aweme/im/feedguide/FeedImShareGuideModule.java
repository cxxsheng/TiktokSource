package com.ss.android.ugc.aweme.im.feedguide;

import X.C1D94;
import X.C21643019gH;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.BottomActionViewPriority;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.im.feedguide.mob.FeedImShareGuideStatistics;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class FeedImShareGuideModule extends FeedBottomActionClientModule {
    public final FeedImShareGuidePresenter c = new FeedImShareGuidePresenter();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 17;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d17ef;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public QIPresenter LJJIIZI() {
        return this.c;
    }

    @Override // X.InterfaceC792730UwW
    public int priority() {
        int i = BottomActionViewPriority.LIZ;
        return 7800;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedActionPriorityModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule, com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPriorityModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        String aid;
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        QUIAction qUIActionHandleConflict = super.handleConflict(conflictModule, qModel);
        if (qUIActionHandleConflict == QUIAction.HIDE && (qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (aid = aweme.getAid()) != null) {
            FeedImShareGuidePresenter.Companion.getClass();
            C1D94.LIZ(aid, false, FeedImShareGuidePresenter.canModuleShowMap);
            Object obj = FeedImShareGuideStatistics.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(conflictModule, 10));
            Iterator<QUIModule> it = conflictModule.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getClass().getSimpleName());
            }
            FeedImShareGuideStatistics.LIZ("lower_priority", aid, null, String.valueOf(arrayList), null, getClass().getSimpleName(), 20);
        }
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append("FeedImShareGuideModule");
        sb.append(' ');
        sb.append(this);
        sb.append(" handle conflict ");
        sb.append(conflictModule);
        sb.append(" , model is ");
        sb.append(qModel);
        sb.append(" , action is ");
        sb.append(qUIActionHandleConflict);
        sb.append(' ');
        C21643019gH.LIZJ(iMLog, StringBuilderCache.release(sb));
        return qUIActionHandleConflict;
    }
}
