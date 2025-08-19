package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.datamanager;

import X.C14EH;
import X.C14EI;
import X.C1AS2;
import X.InterfaceC1659530tB6;
import X.InterfaceC1791130wbM;
import android.os.Bundle;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.FeedTabGuideManager;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.datamanager.FeedTabGuideDataManager;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedTabGuideComponent extends AbsFeedComponent {
    public final C14EI j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedTabGuideComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        FeedTabGuideManager feedTabGuideManager = FeedTabGuideManager.LIZ;
        C14EI listener = this.j;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) FeedTabGuideManager.LJ).remove(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.14EI] */
    public FeedTabGuideComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new C14EH() { // from class: X.14EI
            @Override // X.C14EH
            public final void LIZ(C1027790ckA data) {
                Intrinsics.checkNotNullParameter(data, "data");
                C1AS2 c1as2 = C1AS2.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onButtonFirstShow eventType ");
                sb.append(this.LIZ.getEventType());
                sb.append(", data ");
                sb.append(data);
                c1as2.LIZLLL("FeedTabGuideComponent", StringBuilderCache.release(sb));
                InterfaceC1791130wbM interfaceC1791130wbM = FeedTabGuideDataManager.LIZ;
                FeedTabGuideDataManager.LIZIZ(feedContext.feedDataContext().v3(), feedContext.feedDataContext().getCurrentPosition(), this.LIZ.getEventType(), FeedTabGuideManager.GuideType.BUTTON);
                FeedTabGuideDataManager.LIZJ();
            }

            @Override // X.C14EH
            public final void LIZIZ(C1027790ckA data) {
                Intrinsics.checkNotNullParameter(data, "data");
                C1AS2 c1as2 = C1AS2.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLabelFirstShow eventType ");
                sb.append(this.LIZ.getEventType());
                sb.append(", data ");
                sb.append(data);
                c1as2.LIZLLL("FeedTabGuideComponent", StringBuilderCache.release(sb));
                InterfaceC1791130wbM interfaceC1791130wbM = FeedTabGuideDataManager.LIZ;
                FeedTabGuideDataManager.LIZIZ(feedContext.feedDataContext().v3(), feedContext.feedDataContext().getCurrentPosition(), this.LIZ.getEventType(), FeedTabGuideManager.GuideType.LABEL);
                FeedTabGuideDataManager.LIZJ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        List<Aweme> listV3 = this.a.feedDataContext().v3();
        String eventType = this.a.getFeedParamP().getEventType();
        InterfaceC1791130wbM interfaceC1791130wbM = FeedTabGuideDataManager.LIZ;
        Intrinsics.checkNotNull(eventType);
        FeedTabGuideDataManager.LIZIZ(listV3, i, eventType, null);
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preLoadAwemeTabGuideInfo eventType ");
        sb.append(eventType);
        sb.append(", position ");
        sb.append(i);
        sb.append(", size ");
        sb.append(listV3.size());
        sb.append(", curAweme ");
        sb.append(CollectionsKt___CollectionsKt.getOrNull(listV3, i));
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1as2.getClass();
            PLog.LJFF("FeedTabGuideComponent", strRelease);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        FeedTabGuideManager feedTabGuideManager = FeedTabGuideManager.LIZ;
        C14EI listener = this.j;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) FeedTabGuideManager.LJ).add(listener);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!z) {
            return;
        }
        int currentPosition = this.a.feedDataContext().getCurrentPosition();
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        InterfaceC1791130wbM interfaceC1791130wbM = FeedTabGuideDataManager.LIZ;
        FeedTabGuideDataManager.LIZIZ(list, currentPosition, getEventType(), null);
        FeedTabGuideDataManager.LIZJ();
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleRefreshResult hasMore ");
        sb.append(z);
        sb.append(", position ");
        sb.append(currentPosition);
        sb.append(", size ");
        sb.append(list.size());
        sb.append(", curAweme ");
        sb.append(currentItem);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1as2.getClass();
            PLog.LJFF("FeedTabGuideComponent", strRelease);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!z) {
            return;
        }
        int currentPosition = this.a.feedDataContext().getCurrentPosition();
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        InterfaceC1791130wbM interfaceC1791130wbM = FeedTabGuideDataManager.LIZ;
        FeedTabGuideDataManager.LIZIZ(list, currentPosition, getEventType(), null);
        FeedTabGuideDataManager.LIZJ();
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleLoadMore hasMore ");
        sb.append(z);
        sb.append(", position ");
        sb.append(currentPosition);
        sb.append(", size ");
        sb.append(list.size());
        sb.append(", curAweme ");
        sb.append(currentItem);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1as2.getClass();
            PLog.LJFF("FeedTabGuideComponent", strRelease);
        }
    }
}
