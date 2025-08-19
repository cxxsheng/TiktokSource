package com.ss.android.ugc.aweme.follow.double_column;

import X.AbstractC1672280tVf;
import X.C1672240tVb;
import X.C1672260tVd;
import X.InterfaceC1659530tB6;
import X.InterfaceC1672270tVe;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FollowColumnDataProxyComponent extends AbsFeedComponent {
    public C1672240tVb j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FollowColumnDataProxyComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowColumnDataProxyComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void showLoadMoreError(Exception err) {
        InterfaceC1672270tVe interfaceC1672270tVe;
        Intrinsics.checkNotNullParameter(err, "err");
        AbstractC1672280tVf abstractC1672280tVfLIZ = C1672260tVd.LIZ(getEventType());
        if (abstractC1672280tVfLIZ != null && (interfaceC1672270tVe = abstractC1672280tVfLIZ.LIZ) != null) {
            interfaceC1672270tVe.LIZ(err);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        InterfaceC1672270tVe interfaceC1672270tVe;
        Intrinsics.checkNotNullParameter(list, "list");
        AbstractC1672280tVf abstractC1672280tVfLIZ = C1672260tVd.LIZ(getEventType());
        if (abstractC1672280tVfLIZ != null && (interfaceC1672270tVe = abstractC1672280tVfLIZ.LIZ) != null) {
            interfaceC1672270tVe.onLoadMoreResult(list, z);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0tVb] */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        this.j = new AbstractC1672280tVf() { // from class: X.0tVb
            @Override // X.AbstractC1672280tVf
            public final List<Aweme> LIZLLL() {
                return this.LIZJ.a.feedDataContext().v3();
            }

            @Override // X.AbstractC1672280tVf
            public final void LIZJ() {
                C140Z c140z;
                Fragment fragmentP = this.LIZJ.a.getFragmentP();
                if ((fragmentP instanceof C140Z) && (c140z = (C140Z) fragmentP) != null) {
                    c140z.VE();
                }
            }

            @Override // X.AbstractC1672280tVf
            public final void LIZIZ() {
                VideoViewHolder videoViewHolder;
                C927850a8y c927850a8y;
                View videoView;
                IFeedViewHolder currentViewHolderP = this.LIZJ.a.getCurrentViewHolderP();
                if ((currentViewHolderP instanceof VideoViewHolder) && (videoViewHolder = (VideoViewHolder) currentViewHolderP) != null && (c927850a8y = videoViewHolder.H3) != null && (videoView = c927850a8y.getVideoView()) != null) {
                    videoView.setScaleX(1.0f);
                    videoView.setScaleY(1.0f);
                    videoView.setPivotX(videoView.getWidth() / 2.0f);
                    videoView.setPivotY(videoView.getHeight() / 2.0f);
                    videoView.setTranslationX(0.0f);
                    videoView.setTranslationY(0.0f);
                }
            }

            @Override // X.AbstractC1672280tVf
            public final void LIZ(Aweme aweme) {
                this.LIZJ.a.feedViewPagerContext().LJIILJJIL(CollectionsKt___CollectionsKt.indexOf((List<? extends Aweme>) this.LIZJ.a.feedDataContext().v3(), aweme));
                this.LIZJ.a.getFeedParamP().setPreviousPage("global_model");
            }
        };
        C1672240tVb c1672240tVb = this.j;
        if (c1672240tVb != null) {
            String eventType = getEventType();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            AbstractC1672280tVf.LIZIZ.put(eventType, new WeakReference<>(c1672240tVb));
        }
    }
}
