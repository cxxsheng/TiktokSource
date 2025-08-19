package com.ss.android.ugc.aweme.feed.plato.business.experience.contentexperience;

import X.C1283360jON;
import X.C1690660tzJ;
import X.C20234013zb;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.experiment.FeedOnBackPressedContentOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes36.dex */
public final class FeedOnBackOptComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedOnBackOptComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedOnBackOptComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFeedBackPressedEvent(C20234013zb event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!((Boolean) FeedOnBackPressedContentOpt.LIZJ.getValue()).booleanValue()) {
            return;
        }
        int currentPosition = this.a.feedDataContext().getCurrentPosition();
        List<Aweme> listV3 = this.a.feedDataContext().v3();
        if (FeedOnBackPressedContentOpt.LIZ().LIZIZ() + currentPosition + 1 >= listV3.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listV3.subList(FeedOnBackPressedContentOpt.LIZ().LIZIZ() + currentPosition + 1, listV3.size()));
        int iLIZLLL = FeedOnBackPressedContentOpt.LIZ().LIZLLL();
        if (iLIZLLL != 1) {
            if (iLIZLLL == 2) {
                List<Aweme> listSubList = ((ICommonFeedService) C1283360jON.LIZ(ICommonFeedService.class)).LIZLLL().sortList(arrayList).subList(0, FeedOnBackPressedContentOpt.LIZ().LIZ());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(listSubList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!listSubList.contains(next)) {
                        arrayList2.add(next);
                    }
                }
                this.a.feedDataContext().LJIIIZ(currentPosition + FeedOnBackPressedContentOpt.LIZ().LIZIZ() + 1, listV3.size(), "feed_back", arrayList2);
            }
        } else {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            int i = 0;
            while (arrayList3.size() < FeedOnBackPressedContentOpt.LIZ().LIZ() && i < arrayList.size()) {
                Aweme aweme = (Aweme) arrayList.get(i);
                if (!aweme.isAd() && !aweme.isLive()) {
                    arrayList3.add(aweme);
                } else {
                    arrayList4.add(aweme);
                }
                i++;
            }
            arrayList3.addAll(arrayList4);
            if (i < arrayList.size()) {
                arrayList3.addAll(arrayList.subList(i, arrayList.size()));
            }
            this.a.feedDataContext().LJIIIZ(currentPosition + FeedOnBackPressedContentOpt.LIZ().LIZIZ() + 1, listV3.size(), "feed_back", arrayList3);
        }
        this.a.feedViewPagerContext().moveViewPagerToNext(false);
    }
}
