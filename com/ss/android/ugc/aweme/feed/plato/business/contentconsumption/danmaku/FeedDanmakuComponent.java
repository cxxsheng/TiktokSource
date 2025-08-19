package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku;

import X.C1690660tzJ;
import X.C949103gc;
import X.InterfaceC1659530tB6;
import android.graphics.Rect;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedDanmakuComponent extends AbsFeedComponent {
    public final Rect j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedDanmakuComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void VL() {
        QLiveData<Integer> qLiveData;
        int i;
        FeedViewPagerContext feedViewPagerContext = this.a.feedViewPagerContext();
        Rect rect = this.j;
        feedViewPagerContext.getClass();
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (feedViewPagerContext.LIZ()) {
            feedViewPagerContext.a.getViewPager().getGlobalVisibleRect(rect);
        }
        C949103gc c949103gc = (C949103gc) this.k.getValue();
        if (c949103gc != null && (qLiveData = c949103gc.a) != null && (i = this.j.top) >= 0) {
            qLiveData.postValue(Integer.valueOf(i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedDanmakuComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new Rect();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(feedContext, 217));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        iDanmakuServiceLIZ.r0(this, false);
        C949103gc c949103gc = (C949103gc) this.k.getValue();
        if (c949103gc != null && (qLiveData = c949103gc.c) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        iDanmakuServiceLIZ.r0(this, true);
        C949103gc c949103gc = (C949103gc) this.k.getValue();
        if (c949103gc != null && (qLiveData = c949103gc.c) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
    }
}
