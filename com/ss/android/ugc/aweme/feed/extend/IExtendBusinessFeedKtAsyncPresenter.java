package com.ss.android.ugc.aweme.feed.extend;

import X.C1025120cfr;
import X.C1328480kZ9;
import X.InterfaceC1669210tQi;
import X.InterfaceC860503Hs;
import X.InterfaceC861103Hy;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class IExtendBusinessFeedKtAsyncPresenter<A extends InterfaceC861103Hy, E extends InterfaceC860503Hs> extends FeedKtAsyncPresenter {
    public final Lazy q = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 308));
    public final Lazy r = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 309));
    public final Lazy s = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 310));

    public A LJJJJLI() {
        return null;
    }

    public abstract Class<A> LJJJJLL();

    public abstract Class<E> LJJJJZ();

    public final List<E> LJJJLIIL() {
        if (isVideoItemParamInitialized() && LJJIZ().feedItemFragment != null) {
            C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            return C1328480kZ9.LIZ(feedItemFragment).LIZJ((Class) this.s.getValue());
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustUnbind() {
        if (this.q.getValue() != null && isVideoItemParamInitialized() && LJJIZ().feedItemFragment != null) {
            C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            C1328480kZ9.LIZ(feedItemFragment).LIZ((Class) this.r.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (this.q.getValue() != null && isVideoItemParamInitialized() && LJJIZ().feedItemFragment != null) {
            C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(feedItemFragment);
            Class cls = (Class) this.r.getValue();
            InterfaceC861103Hy interfaceC861103Hy = (InterfaceC861103Hy) this.q.getValue();
            Intrinsics.checkNotNull(interfaceC861103Hy);
            interfaceC1669210tQiLIZ.LJ(cls, interfaceC861103Hy);
        }
    }
}
