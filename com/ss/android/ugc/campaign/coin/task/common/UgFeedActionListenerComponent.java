package com.ss.android.ugc.campaign.coin.task.common;

import X.C1021403sH;
import X.C1021503sI;
import X.C1025120cfr;
import X.C1328480kZ9;
import X.C1341050ktQ;
import X.C788780Uq9;
import X.InterfaceC1077550e2Q;
import X.InterfaceC1350650l8u;
import X.InterfaceC1659530tB6;
import X.InterfaceC1669210tQi;
import Y.AObjectS141S0100000_1;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.QtnDisplayConfig;
import com.ss.android.ugc.campaign.api.coin.bean.Questionnaire;
import com.ss.android.ugc.campaign.coin.alienation.pendant_satisfaction_collect.PendantSatisfactionCollectBusinessOwner;
import com.ss.android.ugc.campaign.coin.exp.PendantBubbleShowFilterNVideo;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UgFeedActionListenerComponent extends AbsFeedComponent {
    public boolean j;
    public final Lazy k;
    public final AObjectS141S0100000_1 l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS141S0100000_1 f13774m;
    public final C1021403sH n;
    public final C1021503sI o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "UgFeedActionListenerComponent";
    }

    public final InterfaceC1669210tQi LJJZ() {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            return C1328480kZ9.LIZ(c1025120cfr);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.03sH] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.03sI] */
    public UgFeedActionListenerComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = true;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(937));
        this.l = new AObjectS141S0100000_1(this, 70);
        this.f13774m = new AObjectS141S0100000_1(this, 69);
        this.n = new InterfaceC1077550e2Q() { // from class: X.03sH
            @Override // X.InterfaceC1077550e2Q
            public boolean interceptClick(View view) {
                return false;
            }

            @Override // X.InterfaceC1077550e2Q
            public boolean interceptLongClick(View view) {
                return false;
            }

            @Override // X.InterfaceC1077550e2Q
            public void onClickAfterShowCommentList() {
            }

            @Override // X.InterfaceC1077550e2Q, X.InterfaceC547400LSd
            public Map<String, Integer> providePriorityInfo() {
                return new LinkedHashMap();
            }

            @Override // X.InterfaceC1077550e2Q, X.InterfaceC547400LSd
            public Map<String, String> providePrioritySceneInfo() {
                return new LinkedHashMap();
            }

            @Override // X.InterfaceC1077550e2Q
            public void onClickBeforeShowCommentList() {
                PendantSatisfactionCollectBusinessOwner pendantSatisfactionCollectBusinessOwner = (PendantSatisfactionCollectBusinessOwner) this.LIZ.k.getValue();
                if (pendantSatisfactionCollectBusinessOwner != null) {
                    pendantSatisfactionCollectBusinessOwner.LIZIZ();
                }
            }
        };
        this.o = new InterfaceC1350650l8u() { // from class: X.03sI
            @Override // X.InterfaceC1350650l8u
            public boolean interceptClick(View view) {
                return false;
            }

            @Override // X.InterfaceC1350650l8u
            public boolean interceptLongClick(View view) {
                return false;
            }

            @Override // X.InterfaceC1350650l8u, X.InterfaceC547400LSd
            public Map<String, Integer> providePriorityInfo() {
                return new LinkedHashMap();
            }

            @Override // X.InterfaceC1350650l8u, X.InterfaceC547400LSd
            public Map<String, String> providePrioritySceneInfo() {
                return new LinkedHashMap();
            }

            @Override // X.InterfaceC1350650l8u
            public void onClick() {
                PendantSatisfactionCollectBusinessOwner pendantSatisfactionCollectBusinessOwner = (PendantSatisfactionCollectBusinessOwner) this.LIZ.k.getValue();
                if (pendantSatisfactionCollectBusinessOwner != null) {
                    pendantSatisfactionCollectBusinessOwner.LIZIZ();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void ce(IFeedViewHolder iFeedViewHolder) {
        FeedItemFragmentVM feedVM;
        QLiveData<Pair<C1341050ktQ, Boolean>> qLiveData;
        QLiveData<C788780Uq9> qLiveData2;
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            feedVM = currentViewHolder.getFeedVM();
        } else {
            feedVM = null;
        }
        if (getFragment() != null) {
            if (feedVM != null && (qLiveData2 = feedVM.A4) != null) {
                qLiveData2.removeObserver(this.l);
            }
            InterfaceC1669210tQi interfaceC1669210tQiLJJZ = LJJZ();
            if (interfaceC1669210tQiLJJZ != null) {
                interfaceC1669210tQiLJJZ.LIZLLL(InterfaceC1077550e2Q.class, this.n);
            }
            if (feedVM != null && (qLiveData = feedVM.C4) != null) {
                qLiveData.removeObserver(this.f13774m);
            }
            InterfaceC1669210tQi interfaceC1669210tQiLJJZ2 = LJJZ();
            if (interfaceC1669210tQiLJJZ2 != null) {
                interfaceC1669210tQiLJJZ2.LIZLLL(InterfaceC1350650l8u.class, this.o);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void Hq(IFeedViewHolder feedViewHolder, int i) {
        FeedItemFragmentVM feedVM;
        CoinPendantConf coinPendantConf;
        Questionnaire questionnaire;
        QtnDisplayConfig qtnDisplayConfig;
        Questionnaire questionnaire2;
        QtnDisplayConfig qtnDisplayConfig2;
        int iIntValue;
        QLiveData<Pair<C1341050ktQ, Boolean>> qLiveData;
        QLiveData<C788780Uq9> qLiveData2;
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        Integer secondsWithoutVideoOps = null;
        if (currentViewHolder != null) {
            feedVM = currentViewHolder.getFeedVM();
        } else {
            feedVM = null;
        }
        Fragment fragment = getFragment();
        if (fragment != null) {
            if (feedVM != null && (qLiveData2 = feedVM.A4) != null) {
                qLiveData2.observe(fragment, this.l);
            }
            InterfaceC1669210tQi interfaceC1669210tQiLJJZ = LJJZ();
            if (interfaceC1669210tQiLJJZ != null) {
                interfaceC1669210tQiLJJZ.LIZIZ(InterfaceC1077550e2Q.class, this.n);
            }
            if (feedVM != null && (qLiveData = feedVM.C4) != null) {
                qLiveData.observe(fragment, this.f13774m);
            }
            InterfaceC1669210tQi interfaceC1669210tQiLJJZ2 = LJJZ();
            if (interfaceC1669210tQiLJJZ2 != null) {
                interfaceC1669210tQiLJJZ2.LIZIZ(InterfaceC1350650l8u.class, this.o);
            }
        }
        if (this.j) {
            this.j = false;
            return;
        }
        PendantSatisfactionCollectBusinessOwner pendantSatisfactionCollectBusinessOwner = (PendantSatisfactionCollectBusinessOwner) this.k.getValue();
        if (pendantSatisfactionCollectBusinessOwner != null) {
            if (pendantSatisfactionCollectBusinessOwner.LJFF < ((Number) PendantBubbleShowFilterNVideo.LIZ.getValue()).intValue()) {
                pendantSatisfactionCollectBusinessOwner.LJFF++;
                return;
            }
            if (pendantSatisfactionCollectBusinessOwner.LIZLLL || (coinPendantConf = pendantSatisfactionCollectBusinessOwner.LIZJ) == null || (questionnaire = coinPendantConf.getQuestionnaire()) == null || (qtnDisplayConfig = questionnaire.getQtnDisplayConfig()) == null) {
                return;
            }
            Integer daysWithoutQtnDisplay = qtnDisplayConfig.getDaysWithoutQtnDisplay();
            if (pendantSatisfactionCollectBusinessOwner.LJ == -1) {
                pendantSatisfactionCollectBusinessOwner.LJ = pendantSatisfactionCollectBusinessOwner.LJIIIIZZ.getLong("bubble_last_showed_times", 0L);
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canShow, bubbleLastShowedTimes=");
                sb.append(pendantSatisfactionCollectBusinessOwner.LJ);
                sb.append(", daysWithoutQtnDisplay=");
                sb.append(daysWithoutQtnDisplay);
                campaignLogger.i("PendantSatisfactionCollectBusinessOwner", StringBuilderCache.release(sb));
            }
            if (pendantSatisfactionCollectBusinessOwner.LJ > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - pendantSatisfactionCollectBusinessOwner.LJ;
                if (daysWithoutQtnDisplay != null) {
                    iIntValue = daysWithoutQtnDisplay.intValue();
                } else {
                    iIntValue = 5;
                }
                if (jCurrentTimeMillis < iIntValue * 86400000) {
                    return;
                }
            }
            CoinPendantConf coinPendantConf2 = pendantSatisfactionCollectBusinessOwner.LIZJ;
            if (coinPendantConf2 != null && (questionnaire2 = coinPendantConf2.getQuestionnaire()) != null && (qtnDisplayConfig2 = questionnaire2.getQtnDisplayConfig()) != null) {
                secondsWithoutVideoOps = qtnDisplayConfig2.getSecondsWithoutVideoOps();
            }
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryShowBubble, delayShowTimes=");
            sb2.append(secondsWithoutVideoOps);
            campaignLogger2.i("PendantSatisfactionCollectBusinessOwner", StringBuilderCache.release(sb2));
            if (secondsWithoutVideoOps == null || secondsWithoutVideoOps.intValue() <= 0) {
                secondsWithoutVideoOps = 3;
            }
            pendantSatisfactionCollectBusinessOwner.LIZIZ();
            pendantSatisfactionCollectBusinessOwner.LJIIIZ.postDelayed(pendantSatisfactionCollectBusinessOwner.LJIIJ, secondsWithoutVideoOps.intValue() * 1000);
            pendantSatisfactionCollectBusinessOwner.LJI = true;
        }
    }
}
