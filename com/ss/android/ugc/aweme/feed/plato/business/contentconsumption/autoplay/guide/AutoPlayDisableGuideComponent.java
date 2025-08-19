package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.guide;

import X.C1093450eS4;
import X.C1397810mMy;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayOptExperiment;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AutoPlayDisableGuideComponent extends AbsFeedComponent {
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9930m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9931t;
    public final Lazy u;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AutoPlayDisableGuideComponent";
    }

    public final AutoPlayViewModel LJL() {
        return C1093450eS4.LIZ(LJJLIIJ());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        QLiveData<Boolean> qLiveDataYk1;
        LJJZ();
        AutoPlayViewModel autoPlayViewModelLJL = LJL();
        if (autoPlayViewModelLJL != null && (qLiveDataYk1 = autoPlayViewModelLJL.Yk1()) != null) {
            qLiveDataYk1.removeObserver((Observer) this.f9931t.getValue());
        }
    }

    public final void LJJZ() {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        AutoPlayViewModel autoPlayViewModelLJL = LJL();
        if (autoPlayViewModelLJL != null && (qLiveData2 = autoPlayViewModelLJL.c) != null) {
            qLiveData2.removeObserver((Observer) this.s.getValue());
        }
        AutoPlayViewModel autoPlayViewModelLJL2 = LJL();
        if (autoPlayViewModelLJL2 != null && (qLiveData = autoPlayViewModelLJL2.e) != null) {
            qLiveData.removeObserver((Observer) this.u.getValue());
        }
    }

    public final void LJLIL() {
        QLiveData<Boolean> qLiveDataYk1;
        this.p = true;
        if (AutoPlayOptExperiment.LIZ()) {
            this.a.feedPlayerContext().removeObserverForever((C1397810mMy) this.r.getValue());
        }
        AutoPlayViewModel autoPlayViewModelLJL = LJL();
        if (autoPlayViewModelLJL != null && (qLiveDataYk1 = autoPlayViewModelLJL.Yk1()) != null) {
            qLiveDataYk1.observe(LJJLIIJ(), (Observer) this.f9931t.getValue(), true);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        if (i != 0) {
            if (i == 1) {
                this.f9930m = true;
                return;
            }
            return;
        }
        this.f9930m = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPlayDisableGuideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = -1;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 351));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 323));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(feedContext, 251));
        this.f9931t = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 350));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 352));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r7) {
        /*
            r6 = this;
            super.onPageSelected(r7)
            boolean r0 = r6.o
            if (r0 != 0) goto L20
            com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel r0 = r6.LJL()
            r3 = 0
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData r0 = r0.Yk1()
            if (r0 == 0) goto L21
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L21
        L20:
            return
        L21:
            int r0 = r6.j
            r4 = 1
            if (r7 >= r0) goto Ld4
            r6.n = r3
            int r0 = r6.k
            int r0 = r0 + 1
            r6.k = r0
            r1 = 2
            if (r0 >= r1) goto L39
            int r0 = r6.l
            int r0 = r0 + 1
            r6.l = r0
            if (r0 < r1) goto L9e
        L39:
            boolean r0 = r6.p
            if (r0 == 0) goto L9e
            kotlin.Lazy r0 = r6.q
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager r1 = (com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager) r1
            r5 = 0
            if (r1 == 0) goto L4f
            r0 = 1
            boolean r0 = r1.isSharePanelShowing(r0)
            if (r0 != 0) goto L9e
        L4f:
            kotlin.Lazy r0 = r6.q
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager r1 = (com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager) r1
            if (r1 == 0) goto L60
            r0 = 1
            boolean r0 = r1.isCommentPanelShowing(r0)
            if (r0 != 0) goto L9e
        L60:
            kotlin.Lazy r0 = r6.q
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager r1 = (com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager) r1
            if (r1 == 0) goto L71
            r0 = 1
            boolean r0 = r1.isLongPressLayerShowing(r0)
            if (r0 != 0) goto L9e
        L71:
            androidx.fragment.app.FragmentActivity r0 = r6.LJJLIIJ()
            boolean r0 = X.C19VK.LIZJ(r0)
            if (r0 != 0) goto L9e
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r6.getCurrentAweme()
            X.0tB6 r1 = r6.a
            if (r2 == 0) goto Ld2
            java.lang.String r0 = r2.getAid()
        L87:
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r1.getViewHolderByAwemeId(r0)
            if (r0 != 0) goto Lc4
            r1 = r5
        L8e:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9e
            if (r2 == 0) goto La1
            boolean r0 = r2.isLive()
            if (r0 != r4) goto La1
        L9e:
            r6.j = r7
            return
        La1:
            boolean r0 = X.C13E4.LIZJ(r2, r5)
            if (r0 != 0) goto L9e
            r6.k = r3
            r6.l = r3
            X.112K r3 = X.C112J.LIZJ
            androidx.fragment.app.FragmentActivity r2 = r6.LJJLIIJ()
            androidx.fragment.app.FragmentActivity r1 = r6.LJJLIIJ()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.112J r1 = X.C112K.LIZ(r3, r2, r1)
            com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.guide.AutoPlayDisableGuideTrigger r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.guide.AutoPlayDisableGuideTrigger.LIZ
            com.bytedance.ies.popviewmanager.PopViewManager.LJIIJJI(r1, r0)
            goto L9e
        Lc4:
            com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView r0 = r0.getFeedPlayerView()
            if (r0 == 0) goto Ld0
            r0 = 1
        Lcb:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            goto L8e
        Ld0:
            r0 = 0
            goto Lcb
        Ld2:
            r0 = r5
            goto L87
        Ld4:
            if (r7 <= r0) goto L9e
            boolean r0 = r6.f9930m
            if (r0 != 0) goto Lde
            boolean r0 = r6.n
            if (r0 == 0) goto Le0
        Lde:
            r6.l = r3
        Le0:
            r6.n = r4
            r6.k = r3
            goto L9e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.guide.AutoPlayDisableGuideComponent.onPageSelected(int):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (AutoPlayOptExperiment.LIZ()) {
            this.a.feedPlayerContext().observerForever((C1397810mMy) this.r.getValue());
        } else {
            LJLIL();
        }
    }
}
