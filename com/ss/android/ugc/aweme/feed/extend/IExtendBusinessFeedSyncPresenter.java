package com.ss.android.ugc.aweme.feed.extend;

import X.C1025120cfr;
import X.C1328480kZ9;
import X.C818150VwQ;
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
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class IExtendBusinessFeedSyncPresenter<A extends InterfaceC861103Hy, E extends InterfaceC860503Hs> extends C818150VwQ {
    public final Lazy a = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 311));
    public final Lazy b = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 312));
    public final Lazy c = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 313));

    public A T() {
        return null;
    }

    public abstract Class<A> U();

    public abstract Class<E> W();

    private final Class<E> V() {
        return (Class) this.c.getValue();
    }

    public final List<E> X() {
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && videoItemParams.feedItemFragment != null && V() != null) {
            C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(feedItemFragment);
            Class<E> clsV = V();
            Intrinsics.checkNotNull(clsV);
            return interfaceC1669210tQiLIZ.LIZJ(clsV);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustUnbind() {
        VideoItemParams videoItemParams;
        super.mustUnbind();
        if (this.a.getValue() != null && this.b.getValue() != null && (videoItemParams = this.videoItemParams) != null) {
            C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(feedItemFragment);
            Class<A> cls = (Class) this.b.getValue();
            Intrinsics.checkNotNull(cls);
            interfaceC1669210tQiLIZ.LIZ(cls);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        super.mustBind(qModel, qUIManager);
        if (this.a.getValue() != null && this.b.getValue() != null && (videoItemParams = this.videoItemParams) != null) {
            C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(feedItemFragment);
            Class cls = (Class) this.b.getValue();
            Intrinsics.checkNotNull(cls);
            InterfaceC861103Hy interfaceC861103Hy = (InterfaceC861103Hy) this.a.getValue();
            Intrinsics.checkNotNull(interfaceC861103Hy);
            interfaceC1669210tQiLIZ.LJ(cls, interfaceC861103Hy);
        }
    }
}
