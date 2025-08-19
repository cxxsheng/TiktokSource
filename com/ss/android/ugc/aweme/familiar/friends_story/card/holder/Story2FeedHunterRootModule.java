package com.ss.android.ugc.aweme.familiar.friends_story.card.holder;

import android.view.View;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentRootModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.lynx.Story2FeedHunterModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.lynx.Story2HunterBottomDividerPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.Story2VideoCaptionModule;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2FeedHunterRootModule extends Story2ContentRootModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2FeedHunterRootModule";
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentRootModule
    public final List<QIPresenter> LJIIZILJ() {
        return CollectionsKt__CollectionsKt.mutableListOf(new Story2HunterBottomDividerPresenter());
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentRootModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.subModules());
        arrayList.add(new Story2FeedHunterModule());
        arrayList.add(new Story2VideoCaptionModule());
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story2FeedHunterRootModule(View view, LegacyParams legacyParams) {
        super(view, legacyParams);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
    }
}
