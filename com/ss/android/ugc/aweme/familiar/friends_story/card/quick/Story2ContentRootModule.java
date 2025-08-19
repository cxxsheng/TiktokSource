package com.ss.android.ugc.aweme.familiar.friends_story.card.quick;

import X.C19452010wl;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.poi.Story2FeedCustomPoiModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.poi.Story2FeedPoiModule;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.Story2CustomPoiUISwitch;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.uimodule.RecommendMateVideoButtonWaterFallModule;
import com.ss.android.ugc.aweme.feed.uimodule.RecommendMateVideoRelationTagWaterFallModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public abstract class Story2ContentRootModule extends QUIModule {
    public final View a;

    public abstract List<QIPresenter> LJIIZILJ();

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new Story2FocusPresenter());
        qGroupPresenter2.add(new Story2StatsReportPresenter());
        qGroupPresenter2.addAll(LJIIZILJ());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Story2FeedAvatarModule());
        arrayList.add(new Story2FeedNameModule());
        if (((Boolean) Story2CustomPoiUISwitch.LIZ.getValue()).booleanValue()) {
            arrayList.add(new Story2FeedCustomPoiModule());
        } else {
            arrayList.add(new Story2FeedPoiModule());
        }
        arrayList.add(new Story2FeedInteractionModule(this.a));
        RelationService relationService = RelationService.INSTANCE;
        RecommendMateVideoButtonWaterFallModule recommendMateVideoButtonWaterFallModuleLJIILIIL = relationService.feedService().LJIILIIL();
        if (recommendMateVideoButtonWaterFallModuleLJIILIIL != null) {
            arrayList.add(recommendMateVideoButtonWaterFallModuleLJIILIIL);
        }
        RecommendMateVideoRelationTagWaterFallModule recommendMateVideoRelationTagWaterFallModuleLJIIJ = relationService.feedService().LJIIJ();
        if (recommendMateVideoRelationTagWaterFallModuleLJIIJ != null) {
            arrayList.add(recommendMateVideoRelationTagWaterFallModuleLJIIJ);
        }
        arrayList.add(C19452010wl.LIZIZ.LJI().getDiggCommentListModule(R.id.y86));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story2ContentRootModule(View quickRoot, LegacyParams legacyParams) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.a = quickRoot;
    }
}
