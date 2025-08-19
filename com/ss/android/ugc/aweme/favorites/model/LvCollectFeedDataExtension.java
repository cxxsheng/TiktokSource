package com.ss.android.ugc.aweme.favorites.model;

import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.favorites.viewmodel.LvFeedCollectVM;
import com.ss.android.ugc.aweme.feed.helper.HighlightPlayHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LvCollectFeedDataExtension extends CommonDataExtension<FeedParam, List<? extends Aweme>> {
    public final Lazy shareVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 209));

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return getShareVM().d;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        return getShareVM().b;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        super.onDestroy();
        HighlightPlayHelper.LIZ();
    }

    private final LvFeedCollectVM getShareVM() {
        return (LvFeedCollectVM) this.shareVM$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        LvFeedCollectVM shareVM = getShareVM();
        String uid = getFeedParam().getUid();
        Intrinsics.checkNotNullExpressionValue(uid, "getUid(...)");
        String secUid = getFeedParam().getSecUid();
        Intrinsics.checkNotNullExpressionValue(secUid, "getSecUid(...)");
        return shareVM.Yk1(uid, secUid, continuation);
    }
}
