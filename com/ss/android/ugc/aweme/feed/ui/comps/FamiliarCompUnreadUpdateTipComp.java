package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C1024420cej;
import X.C1024590cf0;
import X.C1025110cfq;
import X.InterfaceC1024630cf4;
import X.InterfaceC1024800cfL;
import X.InterfaceC1659530tB6;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.innerview.toptip.UnreadHistoryTip;
import com.ss.android.ugc.aweme.familiar.innerview.toptip.update.UnreadTipsManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompUnreadUpdateTipComp;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarCompUnreadUpdateTipComp extends FamiliarAbsComp {
    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp
    public final boolean LJLJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompUnreadUpdateTipComp";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompUnreadUpdateTipComp(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        C1024590cf0 c1024590cf0Uz;
        super.onPageSelected(i);
        if (i == 0) {
            return;
        }
        final Aweme item = this.a.feedDataContext().getItem(i);
        UnreadHistoryTip unreadHistoryTipP60 = null;
        if (ABManager.getInstance().getBooleanValue(true, "enable_show_tips_after_read_all_recommend_aweme", 31744, false)) {
            InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL = C1025110cfq.LIZLLL();
            if (interfaceC1024630cf4LIZLLL != null) {
                c1024590cf0Uz = interfaceC1024630cf4LIZLLL.Uz();
            } else {
                c1024590cf0Uz = null;
            }
            if ((c1024590cf0Uz instanceof C1024590cf0) && item != null && item.isCanPlay() && Intrinsics.areEqual(item.getAid(), UnreadTipsManager.LJ) && !UnreadTipsManager.LIZ) {
                UnreadTipsManager.LIZ = true;
                c1024590cf0Uz.LJII(new InterfaceC1024800cfL() { // from class: X.0cew
                    @Override // X.InterfaceC1024800cfL
                    public final void onShow() {
                        String aid;
                        String uid;
                        User author;
                        FamiliarCompUnreadUpdateTipComp familiarCompUnreadUpdateTipComp = this.LIZ;
                        Aweme aweme = item;
                        familiarCompUnreadUpdateTipComp.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        String requestId = null;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aid);
                        if (aweme != null && (author = aweme.getAuthor()) != null) {
                            uid = author.getUid();
                        } else {
                            uid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", uid);
                        if (aweme != null) {
                            requestId = aweme.getRequestId();
                        }
                        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
                        C2254131D4m.LIZ.getClass();
                        eventMapBuilderNewBuilder.appendParam("familiar_video_index", String.valueOf(C2254131D4m.LIZLLL()));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_unplay_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompUnreadUpdateTipComp", "com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompUnreadUpdateTipComp", "mobMoreUnreadShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                    }
                });
            }
        }
        if (C1024420cej.LIZ()) {
            InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL2 = C1025110cfq.LIZLLL();
            if (interfaceC1024630cf4LIZLLL2 != null) {
                unreadHistoryTipP60 = interfaceC1024630cf4LIZLLL2.p60();
            }
            if ((unreadHistoryTipP60 instanceof UnreadHistoryTip) && item != null && item.isCanPlay() && Intrinsics.areEqual(item.getAid(), UnreadTipsManager.LJFF) && !UnreadTipsManager.LIZ) {
                UnreadTipsManager.LIZ = true;
                unreadHistoryTipP60.LJIIIZ(item);
                unreadHistoryTipP60.LJII(new InterfaceC1024800cfL() { // from class: X.0cev
                    @Override // X.InterfaceC1024800cfL
                    public final void onShow() {
                        String aid;
                        String uid;
                        User author;
                        FamiliarCompUnreadUpdateTipComp familiarCompUnreadUpdateTipComp = this.LIZ;
                        Aweme aweme = item;
                        familiarCompUnreadUpdateTipComp.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        String requestId = null;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aid);
                        if (aweme != null && (author = aweme.getAuthor()) != null) {
                            uid = author.getUid();
                        } else {
                            uid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", uid);
                        if (aweme != null) {
                            requestId = aweme.getRequestId();
                        }
                        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
                        C2254131D4m.LIZ.getClass();
                        eventMapBuilderNewBuilder.appendParam("familiar_video_index", String.valueOf(C2254131D4m.LIZLLL()));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_return_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompUnreadUpdateTipComp", "com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompUnreadUpdateTipComp", "mobBackToRecommendShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                    }
                });
            }
        }
    }
}
