package com.ss.android.ugc.aweme.mix.refactor.extension;

import X.C1398050mNM;
import X.C1398960mOp;
import X.C1406420mar;
import X.C1693260u3V;
import X.C793202wZ;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentGroup;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownloadCenterMobComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.AbsCompilationComponent;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.GameCPInterfaceComponent;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.PaymentComponent;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.PlayletIAATaskComponent;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.RelatedCompilationPageComponent;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.SelectionDialogComponent;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CompilationInnerComponentExtension extends DetailFeedComponentExtension<CompilationPageParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public FeedComponentGroup createFeedComponent() {
        boolean z = C793202wZ.LIZ;
        if (C793202wZ.LIZ) {
            FeedComponentGroup feedComponentGroup = new FeedComponentGroup(getFeedContext());
            feedComponentGroup.LJJZ(new DownloadCenterMobComponent(getFeedContext()));
            return feedComponentGroup;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public DetailFeedComponentGroup<CompilationPageParam> createDetailFeedComponent() {
        DetailFeedComponentGroup<CompilationPageParam> detailFeedComponentGroup = new DetailFeedComponentGroup<>(getDetailFeedContext());
        detailFeedComponentGroup.addComponent(new SelectionDialogComponent(detailFeedComponentGroup.getDetailFeedContext()));
        MixVideoParam mixParam = ((CompilationPageParam) getFeedParam()).getMixParam();
        if (mixParam == null || mixParam.getOfflineType() <= 0) {
            detailFeedComponentGroup.addComponent(new RelatedCompilationPageComponent(detailFeedComponentGroup.getDetailFeedContext()));
        }
        detailFeedComponentGroup.addComponent(new C1406420mar(detailFeedComponentGroup.getDetailFeedContext()));
        detailFeedComponentGroup.addComponent(new GameCPInterfaceComponent(detailFeedComponentGroup.getDetailFeedContext()));
        final IDetailFeedContext<PARAM> detailFeedContext = detailFeedComponentGroup.getDetailFeedContext();
        detailFeedComponentGroup.addComponent(new AbsCompilationComponent(detailFeedContext) { // from class: X.0maq
            @Override // com.ss.android.ugc.aweme.mix.refactor.extension.component.AbsCompilationComponent
            public final void LIZIZ() {
                String aid;
                int i;
                Aweme awemeLIZJ = LIZJ();
                String strLIZIZ = C1699130uCy.LIZIZ(LIZLLL().Zk1());
                if (awemeLIZJ == null || (aid = awemeLIZJ.getAid()) == null) {
                    aid = "";
                }
                if (awemeLIZJ != null) {
                    i = awemeLIZJ.photosCurPos;
                } else {
                    i = 0;
                }
                EventBusWrapper.postSticky(new C861580XkH(strLIZIZ, aid, i, 0, null, null, 112));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
            }
        });
        detailFeedComponentGroup.addComponent(new PaymentComponent(detailFeedComponentGroup.getDetailFeedContext()));
        detailFeedComponentGroup.addComponent(new C1398050mNM(detailFeedComponentGroup.getDetailFeedContext()));
        if (C1693260u3V.LIZIZ.LJIILIIL()) {
            detailFeedComponentGroup.addComponent(new PlayletIAATaskComponent(detailFeedComponentGroup.getDetailFeedContext()));
        }
        detailFeedComponentGroup.addComponent(new C1398960mOp(detailFeedComponentGroup.getDetailFeedContext()));
        return detailFeedComponentGroup;
    }
}
