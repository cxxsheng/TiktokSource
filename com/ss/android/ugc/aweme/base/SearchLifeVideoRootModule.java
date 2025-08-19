package com.ss.android.ugc.aweme.base;

import X.C860910XjC;
import X.C862230XlK;
import X.C862300XlR;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.DividerLineModule;
import com.ss.android.ugc.aweme.base.module.InteractFollowFeedPresenter;
import com.ss.android.ugc.aweme.base.module.anchor.AnchorPointModule;
import com.ss.android.ugc.aweme.base.module.comment.CommentModule;
import com.ss.android.ugc.aweme.base.module.desc.DescModule;
import com.ss.android.ugc.aweme.base.module.hangarea.HangAreaModule;
import com.ss.android.ugc.aweme.base.module.header.HeaderModule;
import com.ss.android.ugc.aweme.base.module.interaction.InteractionModule;
import com.ss.android.ugc.aweme.base.module.player.PressPresenter;
import com.ss.android.ugc.aweme.base.module.player.SearchLifeVideoModule;
import com.ss.android.ugc.aweme.base.module.recommend.SearchPopularRecommendPresenter;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchLifeVideoRootModule extends SearchBaseUIModule {
    public final View i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchLifeVideoRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new SearchVideoRootPresenter(this));
        C860910XjC c860910XjC = new C860910XjC();
        LJJ(c860910XjC);
        qGroupPresenter2.add(c860910XjC);
        qGroupPresenter2.add(new C862300XlR());
        qGroupPresenter2.add(new SearchPopularRecommendPresenter());
        InteractFollowFeedPresenter interactFollowFeedPresenter = new InteractFollowFeedPresenter();
        LJJ(interactFollowFeedPresenter);
        qGroupPresenter2.add(interactFollowFeedPresenter);
        qGroupPresenter2.add(new PressPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HeaderModule(this.i));
        arrayList.add(new DescModule(this.i, null));
        arrayList.add(new SearchLifeVideoModule(this.i));
        arrayList.add(new HangAreaModule(this.i));
        if (!C862230XlK.LIZ()) {
            arrayList.add(new AnchorPointModule(this.i, 0, 2));
        }
        arrayList.add(new InteractionModule(this.i));
        arrayList.add(new CommentModule(this.i));
        arrayList.add(new DividerLineModule(this.i));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLifeVideoRootModule(FollowFeedLayout rootView, SearchCardParams cardParams) {
        super(null, 0, null, cardParams, 7);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(cardParams, "cardParams");
        this.i = rootView;
    }
}
