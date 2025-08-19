package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C0O4K;
import X.C140P;
import X.C19925412qv;
import X.InterfaceC1971307h6;
import X.InterfaceC20137713k4;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedAidCacheRecallReportComponent;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowFeedAidCacheRecallReportComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection g;
    public final C19925412qv d = new InterfaceC1971307h6() { // from class: X.12qv
        @Override // X.InterfaceC1971307h6
        public final void LLLLLJLJLL(Set<String> aidSet) {
            C20234613zh feedContext;
            IFeedDataContext iFeedDataContextFeedDataContext;
            Aweme currentItem;
            String aid;
            FollowFeedDataContextImpl dataContext;
            FollowFeedList followFeedListLIZJ;
            List<FollowFeed> items;
            String aid2;
            FollowFeedDataContextImpl dataContext2;
            FollowFeedList followFeedListLIZJ2;
            List<FollowFeed> items2;
            Intrinsics.checkNotNullParameter(aidSet, "aidSet");
            InterfaceC20137713k4 interfaceC20137713k4GZ0 = this.a.gZ0();
            if (interfaceC20137713k4GZ0 != null && (feedContext = interfaceC20137713k4GZ0.getFeedContext()) != null && (iFeedDataContextFeedDataContext = feedContext.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null && (aid = currentItem.getAid()) != null && aidSet.contains(aid)) {
                InterfaceC20137713k4 interfaceC20137713k4GZ02 = this.a.gZ0();
                boolean z = true;
                if (interfaceC20137713k4GZ02 != null && (dataContext = interfaceC20137713k4GZ02.getDataContext()) != null && (followFeedListLIZJ = dataContext.LIZJ()) != null && (items = followFeedListLIZJ.getItems()) != null) {
                    if ((items instanceof Collection) && items.isEmpty()) {
                        return;
                    }
                    for (FollowFeed followFeed : items) {
                        if (followFeed.isAidLocal()) {
                            Aweme aweme = followFeed.getAweme();
                            if (aweme != null) {
                                aid2 = aweme.getAid();
                            } else {
                                aid2 = null;
                            }
                            if (Intrinsics.areEqual(aid2, aid)) {
                                InterfaceC20137713k4 interfaceC20137713k4GZ03 = this.a.gZ0();
                                if (interfaceC20137713k4GZ03 == null || (dataContext2 = interfaceC20137713k4GZ03.getDataContext()) == null || (followFeedListLIZJ2 = dataContext2.LIZJ()) == null || (items2 = followFeedListLIZJ2.getItems()) == null || items2.size() < 2) {
                                    z = false;
                                }
                                C1106460en3.LIZ("feed", aid, z);
                                TrackerAttributionWrapper.LIZLLL("follow_aid_local_play_check_cut", "com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedAidCacheRecallReportComponent", "com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedAidCacheRecallReportComponent$feedRecallCallBack$1", "onAidSet", "(Ljava/util/Set;)V", "0");
                                final FollowFeedAidCacheRecallReportComponent followFeedAidCacheRecallReportComponent = this.a;
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.12qw
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        followFeedAidCacheRecallReportComponent.LJIIZILJ();
                                    }
                                });
                                return;
                            }
                        }
                    }
                }
            }
        }
    };
    public boolean e;
    public Disposable f;

    static {
        ArrayList arrayList = new ArrayList(2);
        g = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, FollowPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowFeedAidCacheRecallReportComponent";
    }

    public final void LJIIZILJ() {
        if (!this.e) {
            return;
        }
        this.e = false;
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        C19925412qv c19925412qv = this.d;
        feedRecallHelper.getClass();
        FeedRecallHelper.LJIIIZ(c19925412qv);
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = null;
    }

    public final InterfaceC20137713k4 gZ0() {
        C140P c140p = (C140P) LJIIJ(C140P.class);
        if (c140p != null) {
            return c140p.gZ0();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r5, android.os.Bundle r6, X.C039G r7) {
        /*
            r4 = this;
            r0 = 101(0x65, float:1.42E-43)
            if (r5 != r0) goto L50
            boolean r0 = r4.e
            if (r0 != 0) goto L4d
            r0 = 1
            r4.e = r0
            com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper r1 = com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper.LIZ
            X.12qv r0 = r4.d
            r1.getClass()
            com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper.LJII(r0)
            X.13k4 r0 = r4.gZ0()
            if (r0 == 0) goto L4e
            X.13v6 r0 = r0.LIZJ()
            if (r0 == 0) goto L4e
            io.reactivex.subjects.PublishSubject r2 = r0.LIZLLL()
            if (r2 == 0) goto L4e
            com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedAidCacheRecallReportComponent$registerRecallCallback$1 r1 = new com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedAidCacheRecallReportComponent$registerRecallCallback$1
            r1.<init>()
            com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedAidCacheRecallReportComponent$registerRecallCallback$1 r1 = (com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedAidCacheRecallReportComponent$registerRecallCallback$1) r1
            X.13KJ r0 = new X.13KJ
            r0.<init>(r1)
            io.reactivex.Observable r3 = r2.filter(r0)
            if (r3 == 0) goto L4e
            kotlin.jvm.internal.ALambdaS924S0100000_40 r2 = new kotlin.jvm.internal.ALambdaS924S0100000_40
            r0 = 80
            r2.<init>(r4, r0)
            Y.AConsumerS127S0100000_40 r1 = new Y.AConsumerS127S0100000_40
            r0 = 32
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
        L4b:
            r4.f = r0
        L4d:
            return
        L4e:
            r0 = 0
            goto L4b
        L50:
            r0 = 102(0x66, float:1.43E-43)
            if (r5 != r0) goto L57
            r4.LJIIZILJ()
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedAidCacheRecallReportComponent.LJIILL(int, android.os.Bundle, X.039G):void");
    }
}
