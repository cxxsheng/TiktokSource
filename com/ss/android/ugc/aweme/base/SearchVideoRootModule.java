package com.ss.android.ugc.aweme.base;

import X.AnonymousClass0136;
import X.C018T;
import X.C1181120gjT;
import X.C860910XjC;
import X.C861880Xkl;
import X.C861960Xkt;
import X.C862240XlL;
import X.C862270XlO;
import X.C862300XlR;
import X.C863060Xmf;
import X.C864500Xoz;
import X.C864840XpX;
import X.C938603ev;
import X.InterfaceC864560Xp5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.DividerLineModule;
import com.ss.android.ugc.aweme.base.module.InteractComponentFollowFeedPresenter;
import com.ss.android.ugc.aweme.base.module.InteractFollowFeedPresenter;
import com.ss.android.ugc.aweme.base.module.ScrollStatePresenter;
import com.ss.android.ugc.aweme.base.module.anchor.AnchorPointModule;
import com.ss.android.ugc.aweme.base.module.author.shortanswer.ShortAnswerBottomAuthorModule;
import com.ss.android.ugc.aweme.base.module.comment.CommentModule;
import com.ss.android.ugc.aweme.base.module.desc.DescModule;
import com.ss.android.ugc.aweme.base.module.desc.component.SearchTextParagraphModule;
import com.ss.android.ugc.aweme.base.module.graphictextevaluation.GraphicTextEvaluationModule;
import com.ss.android.ugc.aweme.base.module.hangarea.HangAreaModule;
import com.ss.android.ugc.aweme.base.module.header.HeaderModule;
import com.ss.android.ugc.aweme.base.module.header.component.video.VideoHeaderModule;
import com.ss.android.ugc.aweme.base.module.interaction.InteractionModule;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchNewPhotoAlbumModule;
import com.ss.android.ugc.aweme.base.module.photoalbum2.GeneralSearchSoAlbumExp;
import com.ss.android.ugc.aweme.base.module.photoalbum2.SearchPhotoAlbum2RootModule;
import com.ss.android.ugc.aweme.base.module.player.PressPresenter;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoModule;
import com.ss.android.ugc.aweme.base.module.player.newplayer.SPlayerModule;
import com.ss.android.ugc.aweme.base.module.recommend.SearchPopularRecommendPresenter;
import com.ss.android.ugc.aweme.base.module.selection.header.SelectionHeaderModule;
import com.ss.android.ugc.aweme.base.module.selection.header.SelectionTopicModule;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerNative;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleV2MobBugfix;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.components.interaction.interaction_group.InteractionGroupComponentModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.GraduallyRenderUIModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes15.dex */
public class SearchVideoRootModule extends SearchBaseUIModule implements GraduallyRenderUIModule {
    public final View i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoRootModule";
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
        qGroupPresenter2.add(new PressPresenter());
        if (!SearchIterationCodeSettings.LIZIZ("fix_search_mob_video_show")) {
            qGroupPresenter2.add(new C861960Xkt());
        }
        if (SearchAlbumStyleV2MobBugfix.LIZ()) {
            ScrollStatePresenter scrollStatePresenter = new ScrollStatePresenter();
            LJJ(scrollStatePresenter);
            qGroupPresenter2.add(scrollStatePresenter);
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        View view = this.i;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        Integer numValueOf = null;
        if (C862270XlO.LIZ) {
            arrayList.add(new VideoHeaderModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C863060Xmf>() { // from class: X.0XmW
                @Override // X.InterfaceC864560Xp5
                public final C863060Xmf LIZ(SearchCardParams searchCardParams) {
                    SearchCardParams searchCardParams2;
                    Aweme aweme;
                    ShortAnswer shortAnswerLIZLLL;
                    final SearchCardParams sourceModel = searchCardParams;
                    Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                    if (sourceModel instanceof SearchCardParams) {
                        searchCardParams2 = sourceModel;
                    } else {
                        searchCardParams2 = null;
                    }
                    boolean z = true;
                    if (searchCardParams2 != null && (aweme = searchCardParams2.f8617m) != null && (shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme)) != null && shortAnswerLIZLLL.getDisplayType() == 1) {
                        z = false;
                    }
                    return new C863060Xmf(z, new InterfaceC863020Xmb() { // from class: X.0XmX
                        @Override // X.InterfaceC863020Xmb
                        public final void LIZ(C863010Xma event) throws JSONException {
                            User author;
                            Intrinsics.checkNotNullParameter(event, "event");
                            MixItemInteractListener mixItemInteractListenerLJIJJLI = sourceModel.a.LJIJJLI();
                            if (mixItemInteractListenerLJIJJLI != null) {
                                View view2 = event.LIZ;
                                View view3 = event.LIZIZ;
                                Aweme aweme2 = sourceModel.f8617m;
                                if (aweme2 != null) {
                                    author = aweme2.getAuthor();
                                } else {
                                    author = null;
                                }
                                mixItemInteractListenerLJIJJLI.LJI(view2, view3, aweme2, author);
                            }
                        }
                    }, new InterfaceC863030Xmc() { // from class: X.0XmY
                        @Override // X.InterfaceC863030Xmc
                        public final void LIZ(C1988007jn event) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            FollowStatisticsServiceImpl.LJJI().LJI(sourceModel.f8617m);
                        }
                    }, new InterfaceC863040Xmd() { // from class: X.0XmT
                        @Override // X.InterfaceC863040Xmd
                        public final void LIZ(C862950XmU event) {
                            User author;
                            Intrinsics.checkNotNullParameter(event, "event");
                            MixItemInteractListener mixItemInteractListenerLJIJJLI = sourceModel.a.LJIJJLI();
                            if (mixItemInteractListenerLJIJJLI != null) {
                                View view2 = event.LIZ;
                                View view3 = event.LIZIZ;
                                Aweme aweme2 = sourceModel.f8617m;
                                if (aweme2 != null) {
                                    author = aweme2.getAuthor();
                                } else {
                                    author = null;
                                }
                                mixItemInteractListenerLJIJJLI.LJIILIIL(view2, view3, aweme2, author);
                            }
                        }
                    });
                }
            }, null), view));
        } else {
            arrayList.add(new HeaderModule(view));
        }
        arrayList.add(new SelectionHeaderModule(view));
        arrayList.add(new SelectionTopicModule(view));
        arrayList.add(new GraphicTextEvaluationModule(view, null));
        if (C862270XlO.LIZIZ) {
            numValueOf = Integer.valueOf((int) C938603ev.LIZ(6));
        }
        if (AnonymousClass0136.LIZ) {
            C1181120gjT.LIZ("SearchVideoRootModule", "[subModules] videoTextParagraphComponentEnable");
            arrayList.add(new SearchTextParagraphModule(new C861880Xkl(numValueOf), view));
        } else {
            C1181120gjT.LIZ("SearchVideoRootModule", "[subModules] DescModule");
            arrayList.add(new DescModule(view, numValueOf));
        }
        if (SearchAlbumStyleAB.LIZ()) {
            arrayList.add(new SearchNewPhotoAlbumModule(view));
        }
        if (GeneralSearchSoAlbumExp.LIZ()) {
            C1181120gjT.LIZ("SearchPhotoAlbumModule2", "[SearchVideoRootModule subModules] add SearchPhotoAlbumModule2");
            arrayList.add(new SearchPhotoAlbum2RootModule(view, this.b));
        }
        if (GeneralSearchVideoPlayerNative.LIZ()) {
            arrayList.add(new SPlayerModule(view, this.b));
        } else {
            arrayList.add(new SearchVideoModule(view, this.b));
        }
        arrayList.add(new HangAreaModule(view));
        if (!SearchUiQualityNativeCardExperiment.LIZ()) {
            arrayList.add(new AnchorPointModule(view, 0, 2));
        }
        arrayList.add(new ShortAnswerBottomAuthorModule(view));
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
    public SearchVideoRootModule(View rootView, SearchCardParams cardParams) {
        super(null, 0, null, cardParams, 7);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(cardParams, "cardParams");
        this.i = rootView;
    }
}
