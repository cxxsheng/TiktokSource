package com.ss.android.ugc.aweme.familiar.friends_story.card.holder;

import X.C931703do;
import X.C931903dq;
import android.view.View;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentRootModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.slides.Story2SlidesCaptionModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.slides.Story2SlidesPhotoModule;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2FeedSlidesRootModule extends Story2ContentRootModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2FeedSlidesRootModule";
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
        arrayList.add(new Story2SlidesPhotoModule());
        arrayList.add(new Story2SlidesCaptionModule());
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story2FeedSlidesRootModule(View view, LegacyParams legacyParams) {
        super(view, legacyParams);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
    }
}
