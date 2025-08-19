package com.ss.android.ugc.aweme.feed.guide;

import X.C1655810t56;
import X.C1656170t5g;
import X.C20218513x6;
import X.C408270Fss;
import X.InterfaceC1656190t5i;
import X.InterfaceC1659530tB6;
import X.InterfaceC2208541BPd;
import Y.AObjectS141S0100000_1;
import Y.AObjectS170S0100000_33;
import Y.AObjectS62S0110000_1;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.alog.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.FollowFeedTabPinTopExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FollowTabPinTopGuideComponent extends AbsFeedComponent {
    public int j;
    public int k;
    public FeedItemFragmentVM l;

    /* renamed from: m, reason: collision with root package name */
    public C1655810t56 f9883m;
    public final AObjectS62S0110000_1 n;
    public final AObjectS141S0100000_1 o;
    public final AObjectS141S0100000_1 p;
    public final AObjectS170S0100000_33 q;
    public final AObjectS170S0100000_33 r;
    public final C1656170t5g s;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FollowTabPinTopGuideComponent";
    }

    public final void LJJZ() {
        long jH61;
        InterfaceC1656190t5i homepageStayTimeAbility = EzHomePage.getHomepageStayTimeAbility();
        if (homepageStayTimeAbility != null) {
            jH61 = homepageStayTimeAbility.h61("homepage_follow");
        } else {
            jH61 = 0;
        }
        FollowFeedTabPinTopExp.LIZ.getClass();
        if (jH61 >= ((C408270Fss) FollowFeedTabPinTopExp.LIZJ.getValue()).LIZIZ() * 1000) {
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0t5f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
                    if (pinTopAbility != null) {
                        this.a.getClass();
                        FollowFeedTabPinTopExp.LIZ.getClass();
                        Lazy lazy = FollowFeedTabPinTopExp.LIZJ;
                        if (((C408270Fss) lazy.getValue()).LIZJ() != 1 && ((C408270Fss) lazy.getValue()).LIZJ() != 2) {
                            str = "";
                        } else {
                            str = "follow_pin_top_snack_bar";
                        }
                        pinTopAbility.XP(str, "homepage_follow", this.a.s, null, null);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.k = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0t5g] */
    public FollowTabPinTopGuideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.n = new AObjectS62S0110000_1(this, 1);
        this.o = new AObjectS141S0100000_1(this, 31);
        this.p = new AObjectS141S0100000_1(this, 30);
        this.q = new AObjectS170S0100000_33(this, 168);
        this.r = new AObjectS170S0100000_33(this, 167);
        this.s = new InterfaceC2208541BPd() { // from class: X.0t5g
            @Override // X.InterfaceC2208541BPd
            public final void onSuccess() {
                Log.d("FollowTabPinTopGuide", "pin FollowTab top success");
            }

            @Override // X.InterfaceC2208541BPd
            public final void LJ(PinTopFailedReason reason, String str) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pin FollowTab top onFailed, reason = ");
                sb.append(reason);
                sb.append(", strategyType = ");
                sb.append(str);
                Log.d("FollowTabPinTopGuide", StringBuilderCache.release(sb));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        Integer numValueOf;
        if (this.j != i && i == 0) {
            int iLJJLIL = LJJLIL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("curIndex = ");
            sb.append(iLJJLIL);
            sb.append(", lastIdleIndex = ");
            sb.append(this.k);
            Log.d("FollowTabPinTopGuide", StringBuilderCache.release(sb));
            if (iLJJLIL != this.k) {
                String str = C20218513x6.LIZ;
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme == null || (numValueOf = Integer.valueOf(currentAweme.getAwemeType())) == null || numValueOf.intValue() != 5001) {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0t5h
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FragmentActivity nullableActivity = this.a.getNullableActivity();
                            if (nullableActivity != null && Intrinsics.areEqual(C782140UfR.LIZ(nullableActivity).k.getValue(), Boolean.FALSE)) {
                                this.a.LJJZ();
                            }
                        }
                    });
                }
            }
            this.k = iLJJLIL;
        }
        this.j = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r6) {
        /*
            r5 = this;
            super.onPageSelected(r6)
            boolean r0 = com.ss.android.ugc.aweme.experiment.FollowFeedTabPinTopExp.LIZ()
            r2 = 0
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r5.l
            if (r0 != 0) goto L9f
            X.0t56 r0 = r5.f9883m
            if (r0 != 0) goto La8
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r5.getCurrentViewHolder()
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r0.getFeedVM()
        L1c:
            r5.l = r0
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r5.getCurrentViewHolder()
            if (r0 == 0) goto L9a
            X.0t56 r0 = r0.getFeedFamiliarVM()
        L28:
            r5.f9883m = r0
        L2a:
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r5.getCurrentViewHolder()
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r0.getFeedVM()
        L34:
            r5.l = r0
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r5.getCurrentViewHolder()
            if (r0 == 0) goto L96
            X.0t56 r0 = r0.getFeedFamiliarVM()
        L40:
            r5.f9883m = r0
        L42:
            boolean r0 = com.ss.android.ugc.aweme.experiment.FollowFeedTabPinTopExp.LIZ()
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r5.getCurrentViewHolder()
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r4 = r0.getFeedVM()
        L52:
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r5.getCurrentViewHolder()
            if (r0 == 0) goto L5c
            X.0t56 r2 = r0.getFeedFamiliarVM()
        L5c:
            androidx.fragment.app.Fragment r3 = r5.getFragment()
            if (r3 == 0) goto L93
            if (r4 == 0) goto L7f
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<kotlin.Pair<java.lang.Float, java.lang.String>> r1 = r4.v2
            if (r1 == 0) goto L6d
            Y.AObjectS62S0110000_1 r0 = r5.n
            r1.observe(r3, r0)
        L6d:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r1 = r4.p
            if (r1 == 0) goto L76
            Y.AObjectS141S0100000_1 r0 = r5.o
            r1.observe(r3, r0)
        L76:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r1 = r4.P3
            if (r1 == 0) goto L7f
            Y.AObjectS141S0100000_1 r0 = r5.p
            r1.observe(r3, r0)
        L7f:
            if (r2 == 0) goto L93
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<X.0dzk> r1 = r2.s
            if (r1 == 0) goto L8a
            Y.AObjectS170S0100000_33 r0 = r5.q
            r1.observe(r3, r0)
        L8a:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<X.0dzk> r1 = r2.b
            if (r1 == 0) goto L93
            Y.AObjectS170S0100000_33 r0 = r5.r
            r1.observe(r3, r0)
        L93:
            return
        L94:
            r4 = r2
            goto L52
        L96:
            r0 = r2
            goto L40
        L98:
            r0 = r2
            goto L34
        L9a:
            r0 = r2
            goto L28
        L9c:
            r0 = r2
            goto L1c
        L9f:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<kotlin.Pair<java.lang.Float, java.lang.String>> r1 = r0.v2
            if (r1 == 0) goto La8
            Y.AObjectS62S0110000_1 r0 = r5.n
            r1.removeObserver(r0)
        La8:
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r5.l
            if (r0 == 0) goto Lb5
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r1 = r0.p
            if (r1 == 0) goto Lb5
            Y.AObjectS141S0100000_1 r0 = r5.o
            r1.removeObserver(r0)
        Lb5:
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r5.l
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r1 = r0.P3
            if (r1 == 0) goto Lc2
            Y.AObjectS141S0100000_1 r0 = r5.p
            r1.removeObserver(r0)
        Lc2:
            X.0t56 r0 = r5.f9883m
            if (r0 == 0) goto Lcf
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<X.0dzk> r1 = r0.s
            if (r1 == 0) goto Lcf
            Y.AObjectS170S0100000_33 r0 = r5.q
            r1.removeObserver(r0)
        Lcf:
            X.0t56 r0 = r5.f9883m
            if (r0 == 0) goto L2a
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<X.0dzk> r1 = r0.b
            if (r1 == 0) goto L2a
            Y.AObjectS170S0100000_33 r0 = r5.r
            r1.removeObserver(r0)
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.guide.FollowTabPinTopGuideComponent.onPageSelected(int):void");
    }
}
