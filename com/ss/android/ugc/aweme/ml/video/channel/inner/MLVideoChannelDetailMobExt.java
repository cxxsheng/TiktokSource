package com.ss.android.ugc.aweme.ml.video.channel.inner;

import X.C21331418Td;
import X.InterfaceC566440M3j;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MLVideoChannelDetailMobExt extends DetailFeedMobExtension<DetailFeedParam> implements AnalysisStayTimeFragmentComponent.IEvent {
    public final Lazy enterAid$delegate = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 634));

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void onTimeStart() {
    }

    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void onTimeStop() {
    }

    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void sendEvent(long j) {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public MLVideoChannelDetailMobExt stayTimeEvent() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public /* bridge */ /* synthetic */ AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        stayTimeEvent();
        return this;
    }

    public final String getEnterAid() {
        return (String) this.enterAid$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean appendParamForPanelEvent(String panelEventName, InterfaceC566440M3j detailParamProvider) {
        Intrinsics.checkNotNullParameter(panelEventName, "panelEventName");
        Intrinsics.checkNotNullParameter(detailParamProvider, "detailParamProvider");
        Aweme currentItem = getFeedContext().feedDataContext().getCurrentItem();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendParamForPanelEvent ");
        sb.append(panelEventName);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        for (Map.Entry entry : ((LinkedHashMap) MLVideoCommonMobExtentionsKt.LJFF(currentItem, "homepage_mediumvideo_detail")).entrySet()) {
            detailParamProvider.LJI(entry.getValue(), (String) entry.getKey());
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0122  */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v28, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void provideViewHolderParams(X.C03B7 r9, com.ss.android.ugc.aweme.feed.model.Aweme r10, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r11) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailMobExt.provideViewHolderParams(X.03B7, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
