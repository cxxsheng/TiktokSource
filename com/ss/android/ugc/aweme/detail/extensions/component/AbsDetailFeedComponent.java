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
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AbsDetailFeedComponent<PARAM extends FeedParam> implements IDetailFeedComponent<PARAM> {
    public final IDetailFeedContext<PARAM> a;

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void afterCreateFeedPagerAdapter(PagerAdapter pagerAdapter) {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void afterOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void afterSetAdapterData(C2002307m6 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void beforeOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void eK() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void handleAfterDetailItemDeletion() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void onActivityCreate(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void onActivityDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void onActivityPause() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void onActivityReStart() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void onActivityResume() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void onActivityStart() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void onActivityStop() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onBatchDetailFailed(Exception exc) {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onBatchDetailLoading() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onBatchDetailSuccess(List<Aweme> list) {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void onDetailFailed(Exception exc) {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void onDetailFinish(DetailFinishType finishType) {
        Intrinsics.checkNotNullParameter(finishType, "finishType");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public void onDetailSuccess(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent, X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onPull2Leave() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public boolean shouldHideComment(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public boolean shouldInterceptPull2Leave() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public IDetailFeedContext<PARAM> getDetailFeedContext() {
        return this.a;
    }

    public AbsDetailFeedComponent(IDetailFeedContext<PARAM> detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = detailFeedContext;
    }
}
