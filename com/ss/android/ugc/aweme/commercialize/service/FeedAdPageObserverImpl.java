package com.ss.android.ugc.aweme.commercialize.service;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadStage;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdPageObserverService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

/* loaded from: classes35.dex */
public final class FeedAdPageObserverImpl implements IFeedAdPageObserverService {
    public static volatile FeedAdPageObserverImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(429));

    public static FeedAdPageObserverImpl LJ() {
        if (LIZIZ == null) {
            synchronized (FeedAdPageObserverImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedAdPageObserverImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static void LJII(FeedAdPageObserverImpl feedAdPageObserverImpl, String str) {
        feedAdPageObserverImpl.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[HIT] ");
        sb.append(str);
        StringBuilderCache.release(sb);
    }

    public final boolean LJI(IFeedAdComponentPreloadProvider iFeedAdComponentPreloadProvider, int i, FeedAdComponentPreloadStage feedAdComponentPreloadStage) {
        if (iFeedAdComponentPreloadProvider.condition().LIZ == feedAdComponentPreloadStage && iFeedAdComponentPreloadProvider.condition().LIZIZ == i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Preload condition is ");
            sb.append(iFeedAdComponentPreloadProvider.condition());
            LJII(this, StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdPageObserverService
    public final void LIZ(int i, FragmentActivity fragmentActivity, Aweme aweme, boolean z) {
        LJFF(fragmentActivity, aweme, i, z, FeedAdComponentPreloadStage.STAGE_IDLE);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdPageObserverService
    public final void LIZIZ(int i, FragmentActivity fragmentActivity, Aweme aweme, boolean z) {
        LJFF(fragmentActivity, aweme, i, z, FeedAdComponentPreloadStage.STAGE_RENDER_READY);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdPageObserverService
    public final void LIZJ(int i, FragmentActivity fragmentActivity, Aweme aweme, boolean z) {
        LJFF(fragmentActivity, aweme, i, z, FeedAdComponentPreloadStage.STAGE_SELECTED);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdPageObserverService
    public final void LIZLLL(int i, FragmentActivity fragmentActivity, Aweme aweme, boolean z) {
        LJFF(fragmentActivity, aweme, i, z, FeedAdComponentPreloadStage.STAGE_BIND);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final androidx.fragment.app.FragmentActivity r23, final com.ss.android.ugc.aweme.feed.model.Aweme r24, final int r25, final boolean r26, final com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadStage r27) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.service.FeedAdPageObserverImpl.LJFF(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.feed.model.Aweme, int, boolean, com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadStage):void");
    }
}
