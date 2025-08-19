package com.ss.android.ugc.aweme.search.utils;

import X.C0ZDG;
import X.InterfaceC2264641Ddj;
import X.InterfaceC2387481IRj;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SearchDetailFeedDataExtension extends DetailFeedDataExtension<FeedParam, List<? extends Aweme>> {
    public ArrayList<Aweme> awemeList = new ArrayList<>();
    public InterfaceC2387481IRj detailDataProvider;

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
    }

    public final InterfaceC2387481IRj getDetailDataProvider() {
        InterfaceC2387481IRj interfaceC2387481IRj = this.detailDataProvider;
        if (interfaceC2387481IRj != null) {
            return interfaceC2387481IRj;
        }
        Intrinsics.throwUninitializedPropertyAccessException("detailDataProvider");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return getDetailDataProvider().hasMore();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        return getDetailDataProvider().isLoadingMore();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        return getDetailDataProvider().isRefreshing();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        getDetailDataProvider().LJIJJLI(new ALambdaS936S0100000_52(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        List<? extends Aweme> injectData = getInjectData();
        if (injectData != null) {
            this.awemeList.addAll(injectData);
        }
        return (List) getInjectData();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
        InterfaceC2387481IRj detailDataProvider = getDetailDataProvider();
        if (detailDataProvider != null) {
            detailDataProvider.LJJIL(new ALambdaS936S0100000_52(this, 148));
        }
    }

    public final void setDetailDataProvider(InterfaceC2387481IRj interfaceC2387481IRj) {
        Intrinsics.checkNotNullParameter(interfaceC2387481IRj, "<set-?>");
        this.detailDataProvider = interfaceC2387481IRj;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        InterfaceC2387481IRj interfaceC2387481IRj;
        Intrinsics.checkNotNullParameter(view, "view");
        WeakReference<InterfaceC2387481IRj> weakReference = C0ZDG.LIZ;
        if (weakReference != null) {
            interfaceC2387481IRj = weakReference.get();
        } else {
            interfaceC2387481IRj = null;
        }
        if (interfaceC2387481IRj == null) {
            return false;
        }
        setDetailDataProvider(interfaceC2387481IRj);
        if (!super.onInit(view) || getInjectData() == null) {
            return false;
        }
        return true;
    }
}
