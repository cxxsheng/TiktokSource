package com.ss.android.ugc.aweme.longvideo;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes45.dex */
public abstract class AbsLVVerticalUIModule extends QUIModule {
    public AbsLVVerticalUIModule(int i) {
        super(i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            if (((VideoItemParams) qModel).isFeedLongVideoCardInLandscape) {
                return 8;
            }
            return 0;
        }
        return super.visibility(qModel);
    }
}
