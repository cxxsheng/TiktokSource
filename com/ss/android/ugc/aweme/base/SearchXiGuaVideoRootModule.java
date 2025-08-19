package com.ss.android.ugc.aweme.base;

import X.C018T;
import X.C165100dS;
import X.C223500ms;
import X.C860910XjC;
import X.C861880Xkl;
import X.C861960Xkt;
import X.C862240XlL;
import X.C862270XlO;
import X.C862300XlR;
import X.C862910XmQ;
import X.C864500Xoz;
import X.C864840XpX;
import X.C938603ev;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.DividerLineModule;
import com.ss.android.ugc.aweme.base.module.InteractComponentFollowFeedPresenter;
import com.ss.android.ugc.aweme.base.module.InteractFollowFeedPresenter;
import com.ss.android.ugc.aweme.base.module.comment.CommentModule;
import com.ss.android.ugc.aweme.base.module.desc.DescModule;
import com.ss.android.ugc.aweme.base.module.desc.component.SearchTextParagraphModule;
import com.ss.android.ugc.aweme.base.module.header.HeaderModule;
import com.ss.android.ugc.aweme.base.module.header.component.xigua.XiGuaHeaderModule;
import com.ss.android.ugc.aweme.base.module.interaction.InteractionModule;
import com.ss.android.ugc.aweme.base.module.player.PressPresenter;
import com.ss.android.ugc.aweme.base.module.player.SearchXiguaVideoModule;
import com.ss.android.ugc.aweme.base.module.player.newplayer.SPlayerModule;
import com.ss.android.ugc.aweme.base.module.recommend.SearchPopularRecommendPresenter;
import com.ss.android.ugc.aweme.base.module.xigua.XiGuaEventPresenter;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerNative;
import com.ss.android.ugc.aweme.discover.mixfeed.components.interaction.interaction_group.InteractionGroupComponentModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.GraduallyRenderUIModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchXiGuaVideoRootModule extends SearchBaseUIModule implements GraduallyRenderUIModule {
    public final View i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchXiGuaVideoRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.GraduallyRenderUIModule
    public final boolean shouldGraduallyRender() {
        return this.i instanceof GraduallyRenderCard;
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
        if (C018T.LIZ) {
            InteractComponentFollowFeedPresenter interactComponentFollowFeedPresenter = new InteractComponentFollowFeedPresenter();
            LJJ(interactComponentFollowFeedPresenter);
            qGroupPresenter2.add(interactComponentFollowFeedPresenter);
        } else {
            InteractFollowFeedPresenter interactFollowFeedPresenter = new InteractFollowFeedPresenter();
            LJJ(interactFollowFeedPresenter);
            qGroupPresenter2.add(interactFollowFeedPresenter);
        }
        if (!SearchIterationCodeSettings.LIZIZ("fix_search_mob_video_show")) {
            qGroupPresenter2.add(new C861960Xkt());
        }
        qGroupPresenter2.add(new PressPresenter());
        qGroupPresenter2.add(new XiGuaEventPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        View view = this.i;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        Integer numValueOf = null;
        if (C165100dS.LIZ) {
            arrayList.add(new XiGuaHeaderModule(new C864500Xoz(new C862910XmQ(), null), view));
        } else {
            arrayList.add(new HeaderModule(view));
        }
        if (C862270XlO.LIZJ) {
            numValueOf = Integer.valueOf((int) C938603ev.LIZ(6));
        }
        if (C223500ms.LIZ) {
            arrayList.add(new SearchTextParagraphModule(new C861880Xkl(numValueOf), view));
        } else {
            arrayList.add(new DescModule(view, numValueOf));
        }
        if (GeneralSearchVideoPlayerNative.LIZ()) {
            arrayList.add(new SPlayerModule(view, this.b));
        } else {
            arrayList.add(new SearchXiguaVideoModule(view, this.b));
        }
        if (C018T.LIZ) {
            arrayList.add(new InteractionGroupComponentModule(new C864500Xoz(new C862240XlL(), new C864840XpX()), view));
        } else {
            arrayList.add(new InteractionModule(view));
        }
        arrayList.add(new CommentModule(view));
        arrayList.add(new DividerLineModule(view));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchXiGuaVideoRootModule(View rootView, SearchCardParams cardParams) {
        super(null, 0, null, cardParams, 7);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(cardParams, "cardParams");
        this.i = rootView;
    }
}
