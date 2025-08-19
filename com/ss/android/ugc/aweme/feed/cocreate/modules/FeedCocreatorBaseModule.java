package com.ss.android.ugc.aweme.feed.cocreate.modules;

import X.C1318760kJT;
import X.C791230Uu6;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes13.dex */
public abstract class FeedCocreatorBaseModule extends QUIModule {
    public static final /* synthetic */ int a = 0;

    public FeedCocreatorBaseModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        C1318760kJT c1318760kJT;
        int iLIZ = C791230Uu6.LIZ(qModel);
        if (iLIZ != 0 && (qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            c1318760kJT.bl1(Boolean.FALSE, "key_co_creator_group_show_or_hide");
        }
        return iLIZ;
    }
}
