package com.im.platform.aweme.feed.sharedalbum;

import X.C0LO8;
import X.C0LT0;
import X.C0LTD;
import X.C547610LSy;
import X.InterfaceC2264641Ddj;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class SharedAlbumDataExtension extends DetailFeedDataExtension<DetailFeedParam, C0LTD> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        C0LTD injectData = getInjectData();
        if (injectData != null) {
            return injectData.hasMore();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        C0LTD injectData = getInjectData();
        if (injectData != null) {
            return injectData.getAwemeList();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        C0LTD injectData = getInjectData();
        if (injectData != null) {
            return injectData.isLoading();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        C0LTD injectData = getInjectData();
        if (injectData != null) {
            injectData.loadMore();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        C0LTD injectData = getInjectData();
        if (injectData != null) {
            injectData.onDestroy();
        }
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0LTC] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        EventBusWrapper.register(this);
        C0LTD injectData = getInjectData();
        if (injectData != 0) {
            injectData.LIZ(new C0LT0() { // from class: X.0LTC
                @Override // X.C0LT0
                public final void onLoadMoreResult(List<? extends Aweme> list, boolean z) {
                    this.LIZ.getDetailPageView().onLoadMoreResult(list, z);
                }
            });
        }
        if (getInjectData() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Subscribe
    public final void onMediaDelete(C547610LSy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZ, getFeedParam().getImConversationId())) {
            return;
        }
        getDetailPageView().E71(C0LO8.LIZ(CollectionsKt__CollectionsJVMKt.listOf(String.valueOf(event.LIZIZ))));
    }
}
