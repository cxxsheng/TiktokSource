package com.ss.android.ugc.aweme.detail.extensions.component;

import X.C2002307m6;
import X.C21629419e5;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class DetailFeedComponentGroup<PARAM extends FeedParam> implements IDetailFeedComponent<PARAM> {
    public final IDetailFeedContext<PARAM> a;
    public final ArrayList<IDetailFeedComponent<PARAM>> b;

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public IDetailFeedContext<PARAM> getDetailFeedContext() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void eK() {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().eK();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void handleAfterDetailItemDeletion() {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().handleAfterDetailItemDeletion();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityDestroy() {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onActivityDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityPause() {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onActivityPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityReStart() {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onActivityReStart();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityResume() {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onActivityResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityStart() {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onActivityStart();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityStop() {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onActivityStop();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onBatchDetailLoading() {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onBatchDetailLoading();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onPull2Leave() {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPull2Leave();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final boolean shouldInterceptPull2Leave() {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            if (it.next().shouldInterceptPull2Leave()) {
                return true;
            }
        }
        return false;
    }

    public final void addComponent(IDetailFeedComponent<PARAM> component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.b.add(component);
    }

    public DetailFeedComponentGroup(IDetailFeedContext<PARAM> detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = detailFeedContext;
        this.b = new ArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterCreateFeedPagerAdapter(PagerAdapter pagerAdapter) {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().afterCreateFeedPagerAdapter(pagerAdapter);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().afterSaveInstanceState(outState);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterSetAdapterData(C2002307m6 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().afterSetAdapterData(params);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityCreate(Bundle bundle) {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onActivityCreate(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onBatchDetailFailed(Exception exc) {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onBatchDetailFailed(exc);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onBatchDetailSuccess(List<Aweme> list) {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onBatchDetailSuccess(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onConfigurationChanged(newConfig);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onDetailFailed(Exception exc) {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onDetailFailed(exc);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onDetailFinish(DetailFinishType finishType) {
        Intrinsics.checkNotNullParameter(finishType, "finishType");
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onDetailFinish(finishType);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onDetailSuccess(Aweme aweme) {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onDetailSuccess(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent, X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onInternalEvent(c21629419e5);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onSaveInstanceState(outState);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onWindowFocusChanged(boolean z) {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onWindowFocusChanged(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void setUserVisibleHint(boolean z) {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().setUserVisibleHint(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final boolean shouldHideComment(Aweme aweme) {
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                IDetailFeedComponent<PARAM> next = it.next();
                if (z || next.shouldHideComment(aweme)) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().afterOnViewCreated(view, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void beforeOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<IDetailFeedComponent<PARAM>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().beforeOnViewCreated(view, bundle);
        }
    }
}
