package com.ss.android.ugc.aweme.feed.alien_card.template.component.social;

import X.AbstractC1676830td0;
import X.C1023090cca;
import X.C1676990tdG;
import X.C2052507uC;
import X.C866403Jz;
import X.InterfaceC1659530tB6;
import X.InterfaceC1676670tck;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.social.AbsSocialCardLifeComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class AbsSocialCardLifeComponent extends AbstractC1676830td0 {
    public final InterfaceC1659530tB6 b;
    public int c;
    public final List<Aweme> d;

    public abstract Aweme LIZ();

    public abstract void LIZIZ();

    public abstract String LIZJ();

    public abstract int LIZLLL();

    public abstract String LJ();

    public AbsSocialCardLifeComponent(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.b = feedContext;
        this.c = -1;
        this.d = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsSocialCardLifeComponent_");
        sb.append(LIZJ());
        RelationLog.i(StringBuilderCache.release(sb), str);
    }

    @Override // X.AbstractC1676830td0
    public void onRecommendRefreshResult(C1023090cca refreshInfo) {
        Integer num;
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
        super.onRecommendRefreshResult(refreshInfo);
        Integer num2 = refreshInfo.LIZIZ;
        if ((num2 != null && num2.intValue() == 1) || ((num = refreshInfo.LIZIZ) != null && num.intValue() == 2)) {
            this.c = 0;
        } else {
            this.c++;
        }
        ((ArrayList) this.d).clear();
        List<? extends Aweme> list = refreshInfo.LIZ;
        if (list != null) {
            ((ArrayList) this.d).addAll(list);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecommendRefreshResult: indexOfBatch=");
        sb.append(this.c);
        sb.append(", currentBatchAwemeList.size=");
        sb.append(((ArrayList) this.d).size());
        log(StringBuilderCache.release(sb));
    }

    public final void LJFF(List<? extends Aweme> allList) {
        int i;
        Aweme awemeLIZ;
        Intrinsics.checkNotNullParameter(allList, "allList");
        Iterator it = ((ArrayList) this.d).iterator();
        loop0: while (true) {
            i = -1;
            if (!it.hasNext()) {
                break;
            }
            Aweme aweme = (Aweme) it.next();
            for (int size = allList.size() - 1; -1 < size; size--) {
                if (Intrinsics.areEqual(aweme.getAid(), allList.get(size).getAid())) {
                    i = size;
                    break loop0;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryInsert: allList.size=");
        sb.append(allList.size());
        sb.append(", currentBatchStartIndex=");
        sb.append(i);
        log(StringBuilderCache.release(sb));
        if (i < 0 || i >= allList.size() || !Intrinsics.areEqual(RelationService.INSTANCE.getRecFeedSocialCardShowController().LIZ(this.c, allList.subList(i, allList.size())), LJ()) || (awemeLIZ = LIZ()) == null) {
            return;
        }
        AlienCardTemplateManager.LIZ.LJIJI(LIZJ(), awemeLIZ, Math.min(LIZLLL() + i, allList.size()), this.b, null, null);
    }

    public final void fetchCard(final C1676990tdG param, final Function1<? super Aweme, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        AlienCardTemplateManager.LIZ.LJIIIIZZ(LIZJ(), this.b, null, new InterfaceC1676670tck() { // from class: X.0tdD
            @Override // X.InterfaceC1676670tck
            public final void LIZ(C1110170et2 result) {
                List<Aweme> awemeList;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(result, "result");
                AlienCardFetchResponse alienCardFetchResponse = result.LIZJ;
                if (alienCardFetchResponse != null && (awemeList = alienCardFetchResponse.getAwemeList()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemeList)) != null) {
                    this.LIZ.checkAwemeValid(aweme, param);
                    onSuccess.invoke(aweme);
                } else {
                    this.LIZ.log("fetch card, aweme is invalid!");
                    EnsureManager.ensureNotReachHere("fetch card, aweme is invalid!");
                }
            }

            @Override // X.InterfaceC1676670tck
            public final void LIZIZ(C1110170et2 result) {
                Intrinsics.checkNotNullParameter(result, "result");
                AbsSocialCardLifeComponent absSocialCardLifeComponent = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetch card failed, state=");
                sb.append(result.LIZ);
                sb.append(", message=");
                sb.append(result.LIZIZ);
                absSocialCardLifeComponent.log(StringBuilderCache.release(sb));
            }
        });
    }

    @Override // X.AbstractC1676830td0
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Fragment fragmentP = this.b.getFragmentP();
        if (fragmentP != null) {
            ((C2052507uC) ViewModelProviders.of(fragmentP).get(C2052507uC.class)).a.observe(fragmentP, new C866403Jz(new ALambdaS917S0100000_33(this, 259)));
        }
    }

    public final void checkAwemeValid(Aweme aweme, C1676990tdG c1676990tdG) {
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        if (feedEventCardInfo == null) {
            feedEventCardInfo = new FeedEventCardInfo();
            feedEventCardInfo.businessId = c1676990tdG.LIZ;
            feedEventCardInfo.isFeedCardTemplate = true;
            FeedCardTemplateInfo feedCardTemplateInfo = new FeedCardTemplateInfo();
            feedCardTemplateInfo.leftSlideType = c1676990tdG.LIZJ;
            FeedCardEventTrackInfo feedCardEventTrackInfo = new FeedCardEventTrackInfo();
            feedCardEventTrackInfo.transType = c1676990tdG.LIZIZ;
            feedCardTemplateInfo.eventTrack = feedCardEventTrackInfo;
            feedEventCardInfo.feedCardTemplate = feedCardTemplateInfo;
        } else {
            if (!Intrinsics.areEqual(feedEventCardInfo.businessId, c1676990tdG.LIZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("businessId=");
                sb.append(feedEventCardInfo.businessId);
                sb.append(", param.businessId=");
                sb.append(c1676990tdG.LIZ);
                sb.append(", error!");
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                feedEventCardInfo.businessId = c1676990tdG.LIZ;
            }
            if (!feedEventCardInfo.isFeedCardTemplate) {
                EnsureManager.ensureNotReachHere("isFeedCardTemplate is false, error!");
                feedEventCardInfo.isFeedCardTemplate = true;
            }
            FeedCardTemplateInfo feedCardTemplateInfo2 = feedEventCardInfo.feedCardTemplate;
            if (feedCardTemplateInfo2 == null) {
                feedCardTemplateInfo2 = new FeedCardTemplateInfo();
                feedCardTemplateInfo2.leftSlideType = c1676990tdG.LIZJ;
                FeedCardEventTrackInfo feedCardEventTrackInfo2 = new FeedCardEventTrackInfo();
                feedCardEventTrackInfo2.transType = c1676990tdG.LIZIZ;
                feedCardTemplateInfo2.eventTrack = feedCardEventTrackInfo2;
            } else {
                feedCardTemplateInfo2.leftSlideType = c1676990tdG.LIZJ;
                FeedCardEventTrackInfo feedCardEventTrackInfo3 = feedCardTemplateInfo2.eventTrack;
                if (feedCardEventTrackInfo3 == null) {
                    feedCardEventTrackInfo3 = new FeedCardEventTrackInfo();
                    feedCardEventTrackInfo3.transType = c1676990tdG.LIZIZ;
                } else {
                    feedCardEventTrackInfo3.transType = c1676990tdG.LIZIZ;
                }
                feedCardTemplateInfo2.eventTrack = feedCardEventTrackInfo3;
            }
            feedEventCardInfo.feedCardTemplate = feedCardTemplateInfo2;
        }
        aweme.feedEventCardInfo = feedEventCardInfo;
    }
}
