package com.ss.android.ugc.aweme.feed.extend;

import X.C1025120cfr;
import X.C1328480kZ9;
import X.C1348700l5l;
import X.InterfaceC1669210tQi;
import X.InterfaceC860503Hs;
import X.InterfaceC861103Hy;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class IExtendBusinessFeedAsyncPresenter<A extends InterfaceC861103Hy, E extends InterfaceC860503Hs> extends C1348700l5l {
    public final Lazy u = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 307));
    public final Lazy v = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 308));
    public final Lazy w = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 309));

    public A LJJJIL() {
        return null;
    }

    public abstract Class<A> LJJJJ();

    public abstract Class<E> LJJJJI();

    public boolean LJJJJJL(QModel qModel) {
        return true;
    }

    public List<E> LJJJJIZL() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            return C1328480kZ9.LIZ(c1025120cfr).LIZJ((Class) this.w.getValue());
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustUnbind() {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        if (LJJJJJL(this.g) && this.u.getValue() != null && (videoItemParams = this.g) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.isAdded() && c1025120cfr.getActivity() != null) {
            C1328480kZ9.LIZ(c1025120cfr).LIZ((Class) this.v.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (LJJJJJL(qModel) && this.u.getValue() != null && (qModel instanceof VideoItemParams)) {
            C1025120cfr feedItemFragment = ((VideoItemParams) qModel).feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(feedItemFragment);
            Class cls = (Class) this.v.getValue();
            InterfaceC861103Hy interfaceC861103Hy = (InterfaceC861103Hy) this.u.getValue();
            Intrinsics.checkNotNull(interfaceC861103Hy);
            interfaceC1669210tQiLIZ.LJ(cls, interfaceC861103Hy);
        }
    }
}
