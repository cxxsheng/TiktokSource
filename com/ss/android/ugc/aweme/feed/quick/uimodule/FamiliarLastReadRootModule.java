package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C8244033v;
import X.C8339037m;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.common.quick.uimodule.FamiliarFeedRootModule;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class FamiliarLastReadRootModule extends FamiliarFeedRootModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FamiliarLastReadRootModule";
    }

    public FamiliarLastReadRootModule() {
        super(R.id.h_l_res_0x7f0a3907);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FamiliarLastReadModule());
        arrayList.add(new QuickSwipeGuideModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        if (C8244033v.LIZ() && (qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && C8339037m.LIZ(videoItemParams)) {
            return 8;
        }
        return super.visibility(qModel);
    }
}
