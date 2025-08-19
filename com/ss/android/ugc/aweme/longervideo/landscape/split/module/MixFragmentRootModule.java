package com.ss.android.ugc.aweme.longervideo.landscape.split.module;

import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.ml.video.ab.LandscapeMixSegmentExperiment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class MixFragmentRootModule extends SplitFragmentRootModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MixFragmentRootModule";
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.module.SplitFragmentRootModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.module.SplitFragmentRootModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SplitMixTitleModule());
        arrayList.add(new SplitMixListModule());
        if (LandscapeMixSegmentExperiment.LIZ()) {
            arrayList.add(new LandscapeSplitMixTabModule());
            arrayList.add(new SplitMixBottomModuleV2());
            return arrayList;
        }
        arrayList.add(new SplitMixBottomModule());
        return arrayList;
    }
}
