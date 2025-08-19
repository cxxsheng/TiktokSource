package com.ss.android.ugc.aweme.ad.feed.detailfeed.game.extension;

import X.C20341214bn;
import X.C21572719Ny;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class GameDrawAdDataExtension extends CommonDataExtension<AdDetailFeedParam, List<? extends Aweme>> {
    public static final C21572719Ny Companion = new Object() { // from class: X.19Ny
    };

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ad.feed.detailfeed.game.extension.GameDrawAdDataExtension", f = "GameDrawAdDataExtension.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "doRefresh", n = {"this", "beginRequestTime"}, s = {"L$0", "J$0"})
    /* renamed from: com.ss.android.ugc.aweme.ad.feed.detailfeed.game.extension.GameDrawAdDataExtension$doRefresh$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public long J$0;
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GameDrawAdDataExtension.this.doRefresh(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a5  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.detailfeed.game.extension.GameDrawAdDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void adjustRewardConfig(List<? extends Aweme> list, Integer num) {
        int iIntValue;
        Iterator<T> it = list.iterator();
        int iLIZ = 0;
        while (it.hasNext()) {
            iLIZ += C20341214bn.LIZ((Aweme) it.next());
        }
        AdDetailFeedRewardModel adDetailFeedRewardModel = ((AdDetailFeedParam) getFeedParam()).getAdDetailFeedRewardModel();
        Integer viewTime = null;
        if (adDetailFeedRewardModel != null && adDetailFeedRewardModel.getViewTime() != null) {
            AdDetailFeedRewardModel adDetailFeedRewardModel2 = ((AdDetailFeedParam) getFeedParam()).getAdDetailFeedRewardModel();
            if (adDetailFeedRewardModel2 != null) {
                viewTime = adDetailFeedRewardModel2.getViewTime();
            }
            Intrinsics.checkNotNull(viewTime);
            iIntValue = viewTime.intValue();
        } else {
            iIntValue = 120;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("maxViewTimeSecond: ");
        sb.append(iLIZ);
        sb.append("; effectiveTimeShare: ");
        sb.append(num);
        AdALogHelper.LIZIZ("GameDrawAdDataExtension", StringBuilderCache.release(sb));
        AdDetailFeedRewardModel adDetailFeedRewardModel3 = ((AdDetailFeedParam) getFeedParam()).getAdDetailFeedRewardModel();
        if (adDetailFeedRewardModel3 != null) {
            adDetailFeedRewardModel3.setViewTime(Integer.valueOf(iIntValue));
        }
        AdDetailFeedRewardModel adDetailFeedRewardModel4 = ((AdDetailFeedParam) getFeedParam()).getAdDetailFeedRewardModel();
        if (adDetailFeedRewardModel4 != null) {
            adDetailFeedRewardModel4.setRealRewardTime(Integer.valueOf(Math.min(iLIZ, iIntValue)));
        }
    }
}
