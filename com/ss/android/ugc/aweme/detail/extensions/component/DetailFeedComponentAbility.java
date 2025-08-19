package com.ss.android.ugc.aweme.detail.extensions.component;

import X.C2002307m6;
import X.C21629419e5;
import X.InterfaceC546070LNa;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentsRoot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DetailFeedComponentAbility implements InterfaceC546070LNa {
    public final DetailFeedContext a;
    public final Lazy b;
    public final ArrayList<IDetailFeedComponent<?>> c;
    public final Lazy d;
    public final Lazy e;

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final IDetailFeedContext getDetailFeedContext() {
        return this.a;
    }

    public final DetailFeedComponentGroup<?> LIZ() {
        return (DetailFeedComponentGroup) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final boolean shouldInterceptPull2Leave() {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            return detailFeedComponentGroupLIZ.shouldInterceptPull2Leave();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void eK() {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.eK();
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().eK();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void handleAfterDetailItemDeletion() {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.handleAfterDetailItemDeletion();
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().handleAfterDetailItemDeletion();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityDestroy() {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onActivityDestroy();
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onActivityDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityPause() {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onActivityPause();
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onActivityPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityReStart() {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onActivityReStart();
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onActivityReStart();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityResume() {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onActivityResume();
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onActivityResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityStart() {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onActivityStart();
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onActivityStart();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityStop() {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onActivityStop();
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onActivityStop();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onBatchDetailLoading() {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onBatchDetailLoading();
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onBatchDetailLoading();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onPull2Leave() {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onPull2Leave();
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onPull2Leave();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterCreateFeedPagerAdapter(PagerAdapter pagerAdapter) {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.afterCreateFeedPagerAdapter(pagerAdapter);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().afterCreateFeedPagerAdapter(pagerAdapter);
        }
    }

    @Override // X.InterfaceC546070LNa
    public final void gt(FeedComponentsRoot root) {
        Intrinsics.checkNotNullParameter(root, "root");
        AbsFeedComponent absFeedComponent = (AbsFeedComponent) this.e.getValue();
        if (absFeedComponent != null) {
            root.LJJZ(absFeedComponent);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityCreate(Bundle bundle) {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onActivityCreate(bundle);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onActivityCreate(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onBatchDetailFailed(Exception exc) {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onBatchDetailFailed(exc);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onBatchDetailFailed(exc);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onBatchDetailSuccess(List<Aweme> list) {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onBatchDetailSuccess(list);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onBatchDetailSuccess(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onDetailFailed(Exception exc) {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onDetailFailed(exc);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onDetailFailed(exc);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onDetailSuccess(Aweme aweme) {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onDetailSuccess(aweme);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onDetailSuccess(aweme);
        }
    }

    @Override // X.InterfaceC546070LNa, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent, X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onInternalEvent(c21629419e5);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onInternalEvent(c21629419e5);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onWindowFocusChanged(boolean z) {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onWindowFocusChanged(z);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onWindowFocusChanged(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void setUserVisibleHint(boolean z) {
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.setUserVisibleHint(z);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().setUserVisibleHint(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        try {
            FeedComponentGroup feedComponentGroup = (FeedComponentGroup) this.e.getValue();
            if (feedComponentGroup != null) {
                feedComponentGroup.afterSaveInstanceState(outState);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ext5.com3.det44", "afsains1sta1", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "feedComponent获取报错");
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterSetAdapterData(C2002307m6 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.afterSetAdapterData(params);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().afterSetAdapterData(params);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onConfigurationChanged(newConfig);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onConfigurationChanged(newConfig);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onDetailFinish(DetailFinishType finishType) {
        Intrinsics.checkNotNullParameter(finishType, "finishType");
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onDetailFinish(finishType);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onDetailFinish(finishType);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.onSaveInstanceState(outState);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onSaveInstanceState(outState);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final boolean shouldHideComment(Aweme aweme) {
        boolean zShouldHideComment;
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            zShouldHideComment = detailFeedComponentGroupLIZ.shouldHideComment(aweme);
        } else {
            zShouldHideComment = false;
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            IDetailFeedComponent<?> next = it.next();
            if (!zShouldHideComment && !next.shouldHideComment(aweme)) {
                zShouldHideComment = false;
            } else {
                zShouldHideComment = true;
            }
        }
        return zShouldHideComment;
    }

    public DetailFeedComponentAbility(FragmentActivity detailActivity, DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailActivity, "detailActivity");
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = detailFeedContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(detailActivity, detailFeedContext, 8));
        this.c = new ArrayList<>();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 173));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 174));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.afterOnViewCreated(view, bundle);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().afterOnViewCreated(view, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void beforeOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        DetailFeedComponentGroup<?> detailFeedComponentGroupLIZ = LIZ();
        if (detailFeedComponentGroupLIZ != null) {
            detailFeedComponentGroupLIZ.beforeOnViewCreated(view, bundle);
        }
        Iterator<IDetailFeedComponent<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().beforeOnViewCreated(view, bundle);
        }
    }
}
