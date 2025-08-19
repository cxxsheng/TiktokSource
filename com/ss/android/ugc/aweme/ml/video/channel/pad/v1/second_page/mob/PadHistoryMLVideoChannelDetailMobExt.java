package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.mob;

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
public final class PadHistoryMLVideoChannelDetailMobExt extends DetailFeedMobExtension<DetailFeedParam> implements AnalysisStayTimeFragmentComponent.IEvent {
    public final Lazy enterAid$delegate = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 640));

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
    public PadHistoryMLVideoChannelDetailMobExt stayTimeEvent() {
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
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (Intrinsics.areEqual(str, "previous_page")) {
                value = "mediumvideo_history_watch_page";
            }
            detailParamProvider.LJI(value, str);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void provideViewHolderParams(X.C03B7 r6, com.ss.android.ugc.aweme.feed.model.Aweme r7, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r8) {
        /*
            r5 = this;
            java.lang.String r0 = "trackParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "homepage_mediumvideo_detail"
            java.util.Map r0 = com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt.LJFF(r7, r0)
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r4 = r0.iterator()
        L1a:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L41
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r3 = r0.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r0.getValue()
            java.lang.String r0 = "previous_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L3a
            java.lang.String r2 = "mediumvideo_history_watch_page"
        L3a:
            java.lang.String r1 = "default"
            r0 = 1
            r6.LIZJ(r2, r3, r0, r1)
            goto L1a
        L41:
            java.lang.String r2 = "relation_tag"
            r4 = 0
            if (r7 == 0) goto L9e
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.getAuthor()
            if (r0 == 0) goto L9e
            int r0 = r0.getFollowStatus()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L54:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            r3 = 0
            java.lang.String r0 = "default"
            r6.LIZJ(r1, r2, r3, r0)
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r5.getFeedParam()
            java.util.HashMap r0 = r0.getExtra()
            java.lang.String r1 = "action_type"
            if (r0 == 0) goto L88
            java.lang.Object r2 = r0.get(r1)
            if (r2 == 0) goto L88
            if (r7 == 0) goto L76
            java.lang.String r4 = r7.getAid()
        L76:
            java.lang.String r0 = r5.getEnterAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L88
        L80:
            java.lang.String r1 = "action_type"
            java.lang.String r0 = "default"
            r6.LIZJ(r2, r1, r3, r0)
            return
        L88:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r5.getFeedParam()
            java.util.HashMap r0 = r0.getExtra()
            if (r0 == 0) goto L95
            r0.remove(r1)
        L95:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r5.getFeedParam()
            java.lang.String r2 = r0.getEnterMethodValue()
            goto L80
        L9e:
            r0 = r4
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.mob.PadHistoryMLVideoChannelDetailMobExt.provideViewHolderParams(X.03B7, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
