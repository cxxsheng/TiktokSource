package com.ss.android.ugc.aweme.feed.double_column;

import X.AbstractC1672280tVf;
import X.C1231970i3U;
import X.C1672250tVc;
import X.C1672260tVd;
import X.C1679860tht;
import X.InterfaceC1659530tB6;
import X.InterfaceC1672270tVe;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ColumnDataProxyRegisterComponent extends AbsFeedComponent {
    public C1672250tVc j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ColumnDataProxyRegisterComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        String aid;
        super.onResume();
        if (C1679860tht.LIZJ != null) {
            IFeedDataContext iFeedDataContextFeedDataContext = this.a.feedDataContext();
            Aweme aweme = C1679860tht.LIZJ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            int awemePosition = iFeedDataContextFeedDataContext.getAwemePosition(aid);
            if (awemePosition >= 0 && awemePosition < this.a.feedDataContext().getItemCount()) {
                this.a.feedViewPagerContext().LJIILJJIL(awemePosition);
            }
            C1679860tht.LIZJ = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColumnDataProxyRegisterComponent(InterfaceC1659530tB6 feedContext) {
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

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0tVc] */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (!Intrinsics.areEqual(this.a.getClass().getSimpleName(), C1231970i3U.class.getSimpleName())) {
            return;
        }
        this.j = new AbstractC1672280tVf() { // from class: X.0tVc
            @Override // X.AbstractC1672280tVf
            public final List<Aweme> LIZLLL() {
                return this.LIZJ.a.feedDataContext().v3();
            }

            @Override // X.AbstractC1672280tVf
            public final void LIZJ() {
                InterfaceC1676750tcs interfaceC1676750tcs;
                ActivityResultCaller fragmentP = this.LIZJ.a.getFragmentP();
                if ((fragmentP instanceof InterfaceC1676750tcs) && (interfaceC1676750tcs = (InterfaceC1676750tcs) fragmentP) != null) {
                    interfaceC1676750tcs.rE();
                }
            }

            @Override // X.AbstractC1672280tVf
            public final void LIZIZ() {
                VideoViewHolder videoViewHolder;
                VideoViewHolder videoViewHolder2;
                View viewLJJJJZI;
                C927850a8y c927850a8y;
                View videoView;
                IFeedViewHolder currentViewHolderP = this.LIZJ.a.getCurrentViewHolderP();
                if (currentViewHolderP instanceof VideoViewHolder) {
                    videoViewHolder = (VideoViewHolder) currentViewHolderP;
                } else {
                    videoViewHolder = null;
                }
                if (videoViewHolder != null && (c927850a8y = videoViewHolder.H3) != null && (videoView = c927850a8y.getVideoView()) != null) {
                    videoView.setScaleX(1.0f);
                    videoView.setScaleY(1.0f);
                    videoView.setPivotX(videoView.getWidth() / 2.0f);
                    videoView.setPivotY(videoView.getHeight() / 2.0f);
                    videoView.setTranslationX(0.0f);
                    videoView.setTranslationY(0.0f);
                }
                IFeedViewHolder currentViewHolderP2 = this.LIZJ.a.getCurrentViewHolderP();
                if ((currentViewHolderP2 instanceof VideoViewHolder) && (videoViewHolder2 = (VideoViewHolder) currentViewHolderP2) != null && (viewLJJJJZI = videoViewHolder2.LJJJJZI(R.id.ifd)) != null) {
                    viewLJJJJZI.setScaleX(1.0f);
                    viewLJJJJZI.setScaleY(1.0f);
                    viewLJJJJZI.setPivotX(viewLJJJJZI.getWidth() / 2.0f);
                    viewLJJJJZI.setPivotY(viewLJJJJZI.getHeight() / 2.0f);
                    viewLJJJJZI.setTranslationX(0.0f);
                    viewLJJJJZI.setTranslationY(0.0f);
                }
            }

            @Override // X.AbstractC1672280tVf
            public final void LIZ(Aweme aweme) {
                String aid;
                this.LIZJ.a.feedViewPagerContext().LJIILJJIL(CollectionsKt___CollectionsKt.indexOf((List<? extends Aweme>) this.LIZJ.a.feedDataContext().v3(), aweme));
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                C1679860tht.LJ = aid;
            }
        };
        C1672250tVc c1672250tVc = this.j;
        if (c1672250tVc != null) {
            String eventType = getEventType();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            AbstractC1672280tVf.LIZIZ.put(eventType, new WeakReference<>(c1672250tVc));
        }
    }
}
