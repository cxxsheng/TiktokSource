package com.ss.android.ugc.aweme.feed.component;

import X.InterfaceC1659530tB6;
import Y.ACallableS0S0001100_9;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import bolts.Task;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.api.recent_gids.MaxSizeList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedHomeBackOptComponent extends AbsFeedComponent implements ActivityStack.OnAppBackGroundListener {
    public long j;
    public boolean k;
    public final MaxSizeList<String> l;

    /* renamed from: m, reason: collision with root package name */
    public int f9817m;
    public long n;
    public boolean o;
    public boolean p;
    public final Lazy q;
    public final FeedHomeBackOptComponent$handles$1 r;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedHomeBackOptComponent";
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        ActivityStack.removeAppBackGroundListener(this);
        Looper.myQueue().removeIdleHandler(this.r);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        String strCurrentShowTab;
        if (ActivityStack.getTopActivity() instanceof IMainActivity) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab(true);
            } else {
                strCurrentShowTab = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot") && !this.p) {
                this.k = true;
                this.j = System.currentTimeMillis();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.feed.component.FeedHomeBackOptComponent$handles$1] */
    public FeedHomeBackOptComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = -1L;
        this.l = new MaxSizeList<>(100);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 362));
        this.r = new MessageQueue.IdleHandler() { // from class: com.ss.android.ugc.aweme.feed.component.FeedHomeBackOptComponent$handles$1
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                LifecycleCoroutineScope lifecycleScope;
                Fragment fragment = this.LIZ.getFragment();
                if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
                    lifecycleScope.launchWhenResumed(new FeedHomeBackOptComponent$handles$1$1$1(this.LIZ, null));
                    return false;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String aid;
        super.onPageSelected(i);
        if (this.f9817m - i == 1 && this.o) {
            Task.callInBackground(new ACallableS0S0001100_9(2, this.n, 3));
        }
        this.o = false;
        this.f9817m = i;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (aid = currentAweme.getAid()) != null) {
            this.l.add(aid);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0192, code lost:
    
        if (r0 >= 1) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e0  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleResumeP(X.C1690660tzJ r12) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.component.FeedHomeBackOptComponent.handleResumeP(X.0tzJ):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        ActivityStack.addAppBackGroundListener(this);
        Looper.myQueue().addIdleHandler(this.r);
    }
}
