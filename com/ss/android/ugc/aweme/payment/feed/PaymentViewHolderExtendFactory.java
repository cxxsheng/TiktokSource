package com.ss.android.ugc.aweme.payment.feed;

import X.C1384410m1M;
import X.InterfaceC1652660t01;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PaymentViewHolderExtendFactory implements FeedViewHolderExtendFactory {
    public static volatile PaymentViewHolderExtendFactory LIZ;

    public static PaymentViewHolderExtendFactory LIZJ() {
        if (LIZ == null) {
            synchronized (PaymentViewHolderExtendFactory.class) {
                if (LIZ == null) {
                    LIZ = new PaymentViewHolderExtendFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory
    public final boolean LIZ(int i, VideoViewHolderProducerParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory
    public final InterfaceC1652660t01 LIZIZ(final VideoViewHolderProducerParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return new C1384410m1M(param) { // from class: X.0tVk
            public final VideoViewHolderProducerParams a;
            public InterfaceC1672340tVl b;

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LIZJ() {
                InterfaceC1672340tVl interfaceC1672340tVl = this.b;
                if (interfaceC1672340tVl != null) {
                    interfaceC1672340tVl.unBind();
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onDestroy() {
                InterfaceC1672340tVl interfaceC1672340tVl = this.b;
                if (interfaceC1672340tVl != null) {
                    interfaceC1672340tVl.onDestroyView();
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onViewHolderUnSelected() {
                InterfaceC1672340tVl interfaceC1672340tVl = this.b;
                if (interfaceC1672340tVl != null) {
                    interfaceC1672340tVl.onViewHolderUnSelected();
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJIILIIL(Aweme aweme) {
                InterfaceC1672340tVl interfaceC1672340tVl = this.b;
                if (interfaceC1672340tVl != null) {
                    interfaceC1672340tVl.bind(aweme);
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onViewHolderSelected(int i) {
                InterfaceC1672340tVl interfaceC1672340tVl = this.b;
                if (interfaceC1672340tVl != null) {
                    interfaceC1672340tVl.LIZIZ();
                }
            }

            {
                Intrinsics.checkNotNullParameter(param, "param");
                this.a = param;
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final boolean LJIIIZ(int i, Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                InterfaceC1672340tVl interfaceC1672340tVl = this.b;
                if (interfaceC1672340tVl != null) {
                    interfaceC1672340tVl.bind(aweme);
                    return false;
                }
                return false;
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJIILL(C1025120cfr itemFragment, VideoItemParams videoItemParams, InterfaceC1384330m1E ability, IFeedViewHolder holder) {
                Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Intrinsics.checkNotNullParameter(ability, "ability");
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1693260u3V c1693260u3V = C1693260u3V.LIZIZ;
                VideoViewHolderProducerParams videoViewHolderProducerParams = this.a;
                this.b = c1693260u3V.LJJI(videoViewHolderProducerParams.LJ, videoItemParams, videoViewHolderProducerParams.LIZ.getContext());
            }
        };
    }
}
