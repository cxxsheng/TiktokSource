package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.C013U;
import X.C0YOC;
import X.C0YOZ;
import X.C0ZHL;
import X.C1074360dxH;
import X.C21403318ii;
import X.C864380Xon;
import X.C864760XpP;
import X.C865950XrK;
import X.C868340XvB;
import X.C869840Xxb;
import X.C887780YlR;
import X.C887790YlS;
import X.C897930Z4i;
import X.InterfaceC862100Xl7;
import X.InterfaceC868330XvA;
import X.InterfaceC869200XwZ;
import X.InterfaceC872300Y3t;
import X.ViewOnAttachStateChangeListenerC868360XvD;
import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder;
import com.ss.android.ugc.aweme.commercialize.setting.SearchAdMonitorSetting;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.discover.absettings.OptimizeAutoExperiment;
import com.ss.android.ugc.aweme.discover.absettings.QualityDescriptionHighlightNeedClick;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumDetailAutoPlay;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumGridDetailSilence;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumJumpStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumOuterSilence;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumTitleAction;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixCardCommentOptimize;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoCardLayoutInflateOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoViewHolderOtherOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder$generateLongPressListener$1;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectView;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.helper.uiupgrade.UiQualityCollectView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.performance.async.SearchGeneralPreRenderCommentOnBind;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes15.dex */
public class MixVideoCard extends MixBaseViewHolderCard {
    public final SearchCardParams E;
    public final Lazy F;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
    public final RecyclerView.ViewHolder LJLJLLL() {
        InterfaceC868330XvA interfaceC868330XvA;
        InterfaceC872300Y3t interfaceC872300Y3t = this.i;
        Intrinsics.checkNotNull(interfaceC872300Y3t);
        a0 a0Var = this.j;
        Intrinsics.checkNotNull(a0Var);
        C868340XvB c868340XvBLJLJJLL = LJLJJLL(interfaceC872300Y3t, a0Var, (C1074360dxH) this.F.getValue(), (SearchRecomWordModel) ViewModelProviders.of(LJJLJ().LIZIZ).get(SearchRecomWordModel.class), LJJLJ(), new ALambdaS852S0100000_21(this, 587));
        if ((c868340XvBLJLJJLL instanceof InterfaceC868330XvA) && (interfaceC868330XvA = (InterfaceC868330XvA) c868340XvBLJLJJLL) != null) {
            interfaceC868330XvA.e0(new C865950XrK(LJJLJ(), new ALambdaS852S0100000_21(this, 586), this.E));
        }
        return c868340XvBLJLJJLL;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void afterPreBind() {
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD;
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD2;
        List<Runnable> list;
        super.afterPreBind();
        if (SearchGeneralPreRenderCommentOnBind.INSTANCE.isEnable()) {
            RecyclerView.ViewHolder holder = getHolder();
            if ((holder instanceof SearchMixVideoViewHolder) && (viewOnAttachStateChangeListenerC868360XvD2 = (ViewOnAttachStateChangeListenerC868360XvD) holder) != null && (list = viewOnAttachStateChangeListenerC868360XvD2.T2) != null) {
                Iterator<Runnable> it = list.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
            }
            RecyclerView.ViewHolder holder2 = getHolder();
            if ((holder2 instanceof SearchMixVideoViewHolder) && (viewOnAttachStateChangeListenerC868360XvD = (ViewOnAttachStateChangeListenerC868360XvD) holder2) != null) {
                viewOnAttachStateChangeListenerC868360XvD.T2 = null;
            }
            if (C013U.LIZ) {
                View view = getHolder().itemView;
                Lazy lazy = SearchPerformanceHelper.LIZ;
                View itemView = getHolder().itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                view.measure(View.MeasureSpec.makeMeasureSpec(SearchPerformanceHelper.LIZ(itemView), 1073741824), 0);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final /* bridge */ /* synthetic */ void onBindUi(Object obj) throws IllegalAccessException, InstantiationException {
        onBindUi((SearchMixFeed) obj);
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onPreBind(Trigger trigger) {
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD;
        super.onPreBind(trigger);
        if (SearchGeneralPreRenderCommentOnBind.INSTANCE.isEnable()) {
            RecyclerView.ViewHolder holder = getHolder();
            if ((holder instanceof SearchMixVideoViewHolder) && (viewOnAttachStateChangeListenerC868360XvD = (ViewOnAttachStateChangeListenerC868360XvD) holder) != null) {
                viewOnAttachStateChangeListenerC868360XvD.T2 = new ArrayList();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
    /* renamed from: LJLL */
    public final void onBindUi(SearchMixFeed searchMixFeed) throws IllegalAccessException, InstantiationException {
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD;
        boolean zIsRefresh;
        a0 a0Var;
        super.onBindUi(searchMixFeed);
        if (OptimizeAutoExperiment.LIZ()) {
            RecyclerView.ViewHolder holder = getHolder();
            if ((holder instanceof SearchMixVideoViewHolder) && (viewOnAttachStateChangeListenerC868360XvD = (ViewOnAttachStateChangeListenerC868360XvD) holder) != null) {
                FeedCardHost host = getHost();
                if (host != null) {
                    zIsRefresh = host.isRefresh();
                } else {
                    zIsRefresh = false;
                }
                viewOnAttachStateChangeListenerC868360XvD.o3 = zIsRefresh;
                FeedCardHost host2 = getHost();
                if (host2 != null && host2.isRefresh() && (a0Var = this.j) != null) {
                    ScrollStateObserver mScrollStateObserver = viewOnAttachStateChangeListenerC868360XvD.G3;
                    Intrinsics.checkNotNullExpressionValue(mScrollStateObserver, "mScrollStateObserver");
                    a0Var.LJIJI(mScrollStateObserver);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
    public void LJLJJL(SearchMixFeed searchMixFeed) {
        Aweme aweme;
        String feedbackUrl;
        SearchCardUiInfo searchCardUiInfo;
        String strLIZIZ;
        Aweme aweme2;
        List<Comment> commentList;
        List<User> likeList;
        String generalCardName;
        InterfaceC869200XwZ searchCardInfo_;
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD;
        boolean zIsRefresh;
        Intrinsics.checkNotNull(getHolder(), "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.vh.FollowVideoViewHolder");
        RecyclerView.ViewHolder holder = getHolder();
        AwemeRawAd awemeRawAdLIZIZ = null;
        if ((holder instanceof SearchMixVideoViewHolder) && (viewOnAttachStateChangeListenerC868360XvD = (ViewOnAttachStateChangeListenerC868360XvD) holder) != null) {
            FeedCardHost host = getHost();
            if (host != null) {
                zIsRefresh = host.isRefresh();
            } else {
                zIsRefresh = false;
            }
            viewOnAttachStateChangeListenerC868360XvD.o3 = zIsRefresh;
        }
        SearchCardParams searchCardParams = this.E;
        if (searchMixFeed != null) {
            aweme = searchMixFeed.getAweme();
        } else {
            aweme = null;
        }
        searchCardParams.LJI(aweme);
        SearchCardParams searchCardParams2 = this.E;
        if (searchMixFeed != null) {
            feedbackUrl = searchMixFeed.getFeedbackUrl();
        } else {
            feedbackUrl = null;
        }
        C869840Xxb c869840Xxb = SearchCardUiInfo.Companion;
        if (searchMixFeed != null) {
            searchCardUiInfo = searchMixFeed.getSearchCardUiInfo();
        } else {
            searchCardUiInfo = null;
        }
        c869840Xxb.getClass();
        boolean zLIZ = C869840Xxb.LIZ(searchCardUiInfo);
        String strLIZ = C0YOC.LIZ(searchMixFeed);
        if (searchMixFeed != null && (searchCardInfo_ = searchMixFeed.getSearchCardInfo_()) != null) {
            strLIZIZ = ((C887790YlS) searchCardInfo_).LIZIZ();
        } else {
            strLIZIZ = null;
        }
        searchCardParams2.S = new C864380Xon(feedbackUrl, zLIZ, strLIZIZ, strLIZ);
        RecyclerView.ViewHolder holder2 = getHolder();
        Intrinsics.checkNotNull(holder2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.vh.FollowVideoViewHolder");
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD2 = (ViewOnAttachStateChangeListenerC868360XvD) holder2;
        if (searchMixFeed != null) {
            aweme2 = searchMixFeed.getAweme();
            commentList = searchMixFeed.getCommentList();
            likeList = searchMixFeed.getLikeList();
        } else {
            aweme2 = null;
            commentList = null;
            likeList = null;
        }
        viewOnAttachStateChangeListenerC868360XvD2.t2(aweme2, commentList, likeList, this.l);
        RecyclerView.ViewHolder holder3 = getHolder();
        Intrinsics.checkNotNull(holder3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.vh.FollowVideoViewHolder");
        C868340XvB c868340XvB = (C868340XvB) holder3;
        if (searchMixFeed == null || (generalCardName = searchMixFeed.getGeneralCardName()) == null) {
            generalCardName = "";
        }
        c868340XvB.i5 = generalCardName;
        if (searchMixFeed != null && SearchAdMonitorSetting.INSTANCE.isOpen()) {
            RecyclerView.ViewHolder holder4 = getHolder();
            if ((holder4 instanceof SearchMixAdVideoViewHolder) && holder4 != null) {
                Aweme aweme3 = searchMixFeed.getAweme();
                C21403318ii c21403318ii = new C21403318ii(0, 0, null, null, 0, 0, null, null, null, 0, 0, 0, false, 0, false, 67108863);
                c21403318ii.LJIIZILJ = C887780YlR.LIZ(searchMixFeed);
                AdEventUtil adEventUtil = AdEventUtil.INSTANCE;
                int docType = searchMixFeed.getDocType();
                Integer numValueOf = Integer.valueOf(c21403318ii.LJIIZILJ);
                Aweme aweme4 = searchMixFeed.getAweme();
                if (aweme4 != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4);
                }
                c21403318ii.LJIJ = adEventUtil.getCardName(docType, numValueOf, awemeRawAdLIZIZ, true);
                c21403318ii.LIZIZ = C0YOZ.LIZ(AwemeRawAdExtensions.LIZIZ(searchMixFeed.getAweme()));
                C0YOZ.LJIIIIZZ(aweme3, c21403318ii);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixVideoCard(CachalotContext context, ViewGroup parent, String str) {
        String strLJI;
        super(context, parent, str);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        SearchCardParams searchCardParams = new SearchCardParams(new InterfaceC862100Xl7() { // from class: X.0XrN
            @Override // X.InterfaceC862100Xl7
            public final C874120YAt LIZ() {
                return this.LIZ.LJJLL();
            }

            @Override // X.InterfaceC862100Xl7
            public final InterfaceC872300Y3t LJIJI() {
                return this.LIZ.i;
            }

            @Override // X.InterfaceC862100Xl7
            public final InterfaceC871420Y0j LJIJJ() {
                return this.LIZ.LJJZ();
            }

            @Override // X.InterfaceC862100Xl7
            public final MixItemInteractListener LJIJJLI() {
                return this.LIZ.l;
            }

            @Override // X.InterfaceC862100Xl7
            public final C0ZHL LJIL() {
                return this.LIZ.LJJLJ();
            }

            @Override // X.InterfaceC862100Xl7
            public final int getDisplayPosition() {
                return this.LIZ.getBindPosition();
            }

            @Override // X.InterfaceC862100Xl7
            public final a0 getScrollStateManager() {
                return this.LIZ.j;
            }

            @Override // X.InterfaceC862100Xl7
            public final C1074360dxH LJIJ() {
                return (C1074360dxH) this.LIZ.F.getValue();
            }

            @Override // X.InterfaceC862100Xl7
            public final Fragment fragment() {
                return this.LIZ.LJJLJ().LIZIZ;
            }

            @Override // X.InterfaceC862100Xl7
            public final AbstractC1023460cdB<?, ?> LJIIZILJ() {
                Object obj;
                Object next;
                AbstractC1023460cdB<?, ?> abstractC1023460cdBLJIIZILJ;
                Iterator<T> it = this.LIZ.LJJLJ().LIZLLL.LIZIZ().iterator();
                while (true) {
                    obj = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC862090Xl6) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC862090Xl6) {
                    obj = next;
                }
                InterfaceC862090Xl6 interfaceC862090Xl6 = (InterfaceC862090Xl6) obj;
                if (interfaceC862090Xl6 == null || (abstractC1023460cdBLJIIZILJ = interfaceC862090Xl6.LJIIZILJ()) == null) {
                    return new C411620FyH();
                }
                return abstractC1023460cdBLJIIZILJ;
            }
        });
        searchCardParams.c = 9;
        C0ZHL c0zhlLJJLJ = LJJLJ();
        searchCardParams.d = (c0zhlLJJLJ == null || (strLJI = C897930Z4i.LJI(c0zhlLJJLJ)) == null) ? "general_search" : strLJI;
        this.E = searchCardParams;
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 585));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
    /* renamed from: LJLLI, reason: merged with bridge method [inline-methods] */
    public C868340XvB LJLJJLL(final InterfaceC872300Y3t interfaceC872300Y3t, final a0 a0Var, final C1074360dxH c1074360dxH, final SearchRecomWordModel searchRecomWordModel, final C0ZHL c0zhl, final Function0 positionProvider) {
        int i;
        SearchMixVideoViewHolder searchMixVideoViewHolder;
        Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
        Lazy lazy = SearchPerformanceHelper.LIZ;
        ViewGroup viewGroup = this.z;
        if (SearchMixVideoViewHolderOtherOptimize.LIZ()) {
            i = R.layout.__res_0x7f0d117b;
        } else {
            i = R.layout.__res_0x7f0d1178;
        }
        View viewLIZJ = SearchPerformanceHelper.LIZJ(i, viewGroup);
        Intrinsics.checkNotNull(viewLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout");
        final FollowFeedLayout followFeedLayout = (FollowFeedLayout) viewLIZJ;
        if (SearchUiQualityNativeCardExperiment.LIZ()) {
            searchMixVideoViewHolder = new C864760XpP(followFeedLayout, interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel, c0zhl, positionProvider) { // from class: X.0Xl5
                public final C0ZHL V7;
                public final Function0<Integer> W7;

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.InterfaceC886250Yiy
                public final int LJIIZILJ() {
                    return V2();
                }

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
                public final int V2() {
                    return this.W7.invoke().intValue();
                }

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
                public final void onResume() {
                    super.onResume();
                    Lazy lazy2 = SearchAlbumOuterSilence.LIZ;
                    SearchAlbumOuterSilence.LIZIZ = false;
                }

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
                public final AbstractC1023460cdB<?, ?> o4() {
                    C874120YAt c874120YAt;
                    Object obj;
                    Object next;
                    AbstractC1023460cdB<?, ?> abstractC1023460cdBLJIIZILJ;
                    C0ZHL c0zhl2 = this.V7;
                    if (c0zhl2 != null && (c874120YAt = c0zhl2.LIZLLL) != null) {
                        Iterator<T> it = c874120YAt.LIZIZ().iterator();
                        while (true) {
                            obj = null;
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof InterfaceC862090Xl6) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (next instanceof InterfaceC862090Xl6) {
                            obj = next;
                        }
                        InterfaceC862090Xl6 interfaceC862090Xl6 = (InterfaceC862090Xl6) obj;
                        if (interfaceC862090Xl6 != null && (abstractC1023460cdBLJIIZILJ = interfaceC862090Xl6.LJIIZILJ()) != null) {
                            return abstractC1023460cdBLJIIZILJ;
                        }
                    }
                    return new C411620FyH();
                }

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
                public final void onPause() {
                    if (SearchAlbumStyleAB.LIZJ()) {
                        Lazy lazy2 = SearchAlbumOuterSilence.LIZ;
                        if (SearchAlbumOuterSilence.LIZ(this.b) && SearchAlbumTitleAction.LIZIZ() && SearchAlbumJumpStyleAB.LIZ() && SearchAlbumOuterSilence.LIZIZ) {
                            this.m5 = true;
                        }
                    }
                    super.onPause();
                }

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
                public final void n6() throws JSONException {
                    this.y6 = "textinfo";
                    if (SearchAlbumTitleAction.LIZIZ() && C21629519e6.LJJJIL(this.b) && !C21629519e6.LJJJLL(this.b) && !this.b.isAd() && this.b.getMixInfo() == null) {
                        K5(SearchAlbumGridDetailSilence.LIZ(), !SearchAlbumDetailAutoPlay.LIZ());
                        if (SearchAlbumStyleAB.LIZJ()) {
                            Aweme mAweme = this.b;
                            Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
                            if (SearchAlbumTitleAction.LIZ(mAweme)) {
                                c5();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    super.n6();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    new SearchMixVideoViewHolderMusic(followFeedLayout, interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel) { // from class: X.0XpP
                        public final C864720XpL U7;

                        @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1
                        public final AbstractC867200XtL M6() {
                            return new C865010Xpo();
                        }

                        @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1
                        public final int N6() {
                            int i2 = C864720XpL.LJIJJ;
                            return R.layout.__res_0x7f0d3173;
                        }

                        @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1
                        public final int O6() {
                            int i2 = C864720XpL.LJIJJ;
                            return R.id.zak;
                        }

                        @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
                        public final int a6() {
                            int i2 = C864710XpK.LJFF;
                            return R.id.zbb;
                        }

                        @Override // X.ViewOnAttachStateChangeListenerC868360XvD
                        public final void x3() {
                            this.U7.LJ();
                        }

                        @Override // X.ViewOnAttachStateChangeListenerC868360XvD
                        public final void O3() {
                            super.O3();
                            this.U7.LJFF(this.z);
                        }

                        @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.ViewOnAttachStateChangeListenerC868360XvD
                        public final void s2() {
                            super.s2();
                            this.U7.LIZ(this.u);
                        }

                        @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1
                        public final void K6() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.U7.LIZ, R.id.lk0);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(null);
                            }
                        }

                        @Override // X.ViewOnAttachStateChangeListenerC868360XvD
                        public final MovementMethod Z2() {
                            int i2 = C864710XpK.LJFF;
                            MovementMethod linkMovementMethod = LinkMovementMethod.getInstance();
                            if (!((Boolean) QualityDescriptionHighlightNeedClick.LIZ.getValue()).booleanValue()) {
                                return null;
                            }
                            return linkMovementMethod;
                        }

                        @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1
                        public final void P6() {
                            CircleImageView mAvatarView = this.k;
                            Intrinsics.checkNotNullExpressionValue(mAvatarView, "mAvatarView");
                            AvatarImageView mAvatarLiveView = this.l;
                            Intrinsics.checkNotNullExpressionValue(mAvatarLiveView, "mAvatarLiveView");
                            LiveCircleView mAvatarBorderView = this.f2485m;
                            Intrinsics.checkNotNullExpressionValue(mAvatarBorderView, "mAvatarBorderView");
                            TextView mHeadUserNameView = this.p;
                            Intrinsics.checkNotNullExpressionValue(mHeadUserNameView, "mHeadUserNameView");
                            G6(mAvatarView, mAvatarLiveView, mAvatarBorderView, mHeadUserNameView, this.o, C864440Xot.LJIIZILJ, C864440Xot.LJIJJLI, R.style.__res_0x7f1207c8, R.style.__res_0x7f120602);
                        }

                        @Override // X.ViewOnAttachStateChangeListenerC868360XvD
                        public final CollectView S2(View collectLayout, CollectHelper collectHelper) {
                            Intrinsics.checkNotNullParameter(collectLayout, "collectLayout");
                            Intrinsics.checkNotNullParameter(collectHelper, "collectHelper");
                            return new UiQualityCollectView(collectLayout, collectHelper, null);
                        }

                        @Override // X.ViewOnAttachStateChangeListenerC868360XvD
                        public final void m3(InterfaceC872300Y3t interfaceC872300Y3t2, InterfaceC872790Y5q interfaceC872790Y5q) {
                            Context context;
                            if (this.v != null) {
                                TextView textView = this.w;
                                if (C433901fi.LIZIZ(this.p1)) {
                                    textView = new TextView(getContext());
                                }
                                if (interfaceC872300Y3t2 != null) {
                                    context = interfaceC872300Y3t2.getContext();
                                } else {
                                    context = null;
                                }
                                this.V1 = new C2296741EoP(context, this.v, textView, interfaceC872790Y5q, this.a5);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
                        public final void t2(Aweme aweme, List<Comment> list, List<User> list2, InterfaceC868510XvS interfaceC868510XvS) {
                            super.t2(aweme, list, list2, interfaceC868510XvS);
                            C864720XpL c864720XpL = this.U7;
                            C865800Xr5 c865800Xr5 = this.V5;
                            c864720XpL.LIZLLL = list;
                            c864720XpL.LJII();
                            C864710XpK.LJI(c865800Xr5, aweme);
                        }

                        @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic
                        public final int[] U6(float f, int i2, int i3, Aweme aweme) {
                            int[] iArrLIZ = C865390XqQ.LIZ(aweme, SearchUiQualityUpgradeHelper.LIZIZ(i2) - (f * 2));
                            this.U7.LJIILIIL(iArrLIZ[0]);
                            return iArrLIZ;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(followFeedLayout, interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel);
                            Intrinsics.checkNotNullParameter(followFeedLayout, "originItemView");
                            View itemView = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                            this.U7 = new C864720XpL(itemView);
                            C864750XpO.LIZ(followFeedLayout);
                        }
                    };
                    Intrinsics.checkNotNullParameter(followFeedLayout, "view");
                    Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                    this.V7 = c0zhl;
                    this.W7 = positionProvider;
                }
            };
        } else {
            searchMixVideoViewHolder = new SearchMixVideoViewHolderMusic(followFeedLayout, interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel, c0zhl, positionProvider) { // from class: X.0Xl9
                public final C0ZHL U7;
                public final Function0<Integer> V7;

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.InterfaceC886250Yiy
                public final int LJIIZILJ() {
                    return V2();
                }

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder
                public final SearchMixCommonVideoViewHolder$generateLongPressListener$1 k5() {
                    return new SearchMixCommonVideoViewHolder$generateLongPressListener$1(this);
                }

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
                public final int V2() {
                    return this.V7.invoke().intValue();
                }

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
                public final AbstractC1023460cdB<?, ?> o4() {
                    C874120YAt c874120YAt;
                    Object obj;
                    Object next;
                    AbstractC1023460cdB<?, ?> abstractC1023460cdBLJIIZILJ;
                    C0ZHL c0zhl2 = this.U7;
                    if (c0zhl2 != null && (c874120YAt = c0zhl2.LIZLLL) != null) {
                        Iterator<T> it = c874120YAt.LIZIZ().iterator();
                        while (true) {
                            obj = null;
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof InterfaceC862090Xl6) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (next instanceof InterfaceC862090Xl6) {
                            obj = next;
                        }
                        InterfaceC862090Xl6 interfaceC862090Xl6 = (InterfaceC862090Xl6) obj;
                        if (interfaceC862090Xl6 != null && (abstractC1023460cdBLJIIZILJ = interfaceC862090Xl6.LJIIZILJ()) != null) {
                            return abstractC1023460cdBLJIIZILJ;
                        }
                    }
                    return new C411620FyH();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(followFeedLayout, interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel);
                    Intrinsics.checkNotNullParameter(followFeedLayout, "view");
                    Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                    this.U7 = c0zhl;
                    this.V7 = positionProvider;
                }
            };
        }
        searchMixVideoViewHolder.X4 = this.k;
        if (!SearchMixVideoCardLayoutInflateOptimize.LIZ() || getContext().LJIIIZ) {
            searchMixVideoViewHolder.f2481J.LJI(1, SearchMixCardCommentOptimize.INSTANCE.getEnableCommentExp());
        }
        searchMixVideoViewHolder.O5 = LJJLJ().LIZIZ;
        return searchMixVideoViewHolder;
    }
}
