package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.keepbgplay;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class AbsBgPlayComponent extends AbsFeedComponent {
    public boolean j;

    public final boolean LJLJJLL() {
        if (BgPlayAwemeRecommendFlow.i.h && this.j) {
            return true;
        }
        return false;
    }

    public final Aweme LJLIL() {
        if (LJLJJLL()) {
            Aweme aweme = BgPlayAwemeRecommendFlow.i.g;
            if (aweme == null) {
                return getCurrentAweme();
            }
            return aweme;
        }
        return getCurrentAweme();
    }

    public final int LJLJI() {
        if (LJLJJLL()) {
            return ((ArrayList) BgPlayAwemeRecommendFlow.i.d).size();
        }
        return this.a.feedViewPagerContext().LJI();
    }

    public final void LJJZ() {
        if (LJLJJLL()) {
            this.a.feedPlayerContext().LJJIJL(LJLIL(), false, null);
        } else {
            this.a.feedPlayerContext().LJJIJL(LJLIL(), true, getCurrentViewHolder());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsBgPlayComponent(InterfaceC1659530tB6 bgPlayContext) {
        super(bgPlayContext);
        Intrinsics.checkNotNullParameter(bgPlayContext, "bgPlayContext");
    }

    public final int LJL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJLJJLL()) {
            BgPlayAwemeRecommendFlow bgPlayAwemeRecommendFlow = BgPlayAwemeRecommendFlow.i;
            bgPlayAwemeRecommendFlow.getClass();
            return ((ArrayList) bgPlayAwemeRecommendFlow.d).indexOf(aweme);
        }
        return this.a.feedViewPagerContext().LJIIIIZZ();
    }

    public final boolean LJLJL(Aweme aweme) {
        if (LJLJJLL()) {
            if (aweme != null) {
                BgPlayAwemeRecommendFlow bgPlayAwemeRecommendFlow = BgPlayAwemeRecommendFlow.i;
                bgPlayAwemeRecommendFlow.getClass();
                List<Aweme> list = bgPlayAwemeRecommendFlow.d;
                if (CollectionsKt___CollectionsKt.getOrNull(list, ((ArrayList) list).indexOf(aweme) + 1) == null) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return this.a.feedViewPagerContext().LJIIIZ();
    }

    public final boolean LJLL(int i) {
        if (LJLJJLL()) {
            BgPlayAwemeRecommendFlow bgPlayAwemeRecommendFlow = BgPlayAwemeRecommendFlow.i;
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(bgPlayAwemeRecommendFlow.d, i);
            bgPlayAwemeRecommendFlow.g = aweme;
            if (aweme != null) {
                this.a.feedPlayerContext().LJJIIJZLJL(aweme.getAid());
            }
            if (bgPlayAwemeRecommendFlow.g != null) {
                return true;
            }
            return false;
        }
        return this.a.feedViewPagerContext().LJIILJJIL(i);
    }
}
