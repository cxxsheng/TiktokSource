package com.ss.android.ugc.aweme.familiar.friends_story.card.holder;

import X.C931703do;
import X.C931903dq;
import android.view.View;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentRootModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.Story2VideoCaptionModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.Story2VideoModule;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2VideoRootModule extends Story2ContentRootModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2VideoRootModule";
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentRootModule
    public final List<QIPresenter> LJIIZILJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C931903dq());
        arrayList.add(new C931703do());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentRootModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.subModules());
        arrayList.add(new Story2VideoModule());
        arrayList.add(new Story2VideoCaptionModule());
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story2VideoRootModule(View quickRoot, LegacyParams legacyParams) {
        super(quickRoot, legacyParams);
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
    }
}
