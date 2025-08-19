package com.ss.android.ugc.aweme.ad.feed.detailfeed.extension;

import X.C21572619Nx;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes40.dex */
public final class DrawAdDataExtension extends CommonDataExtension<AdDetailFeedParam, List<? extends Aweme>> {
    public static final C21572619Nx Companion = new Object() { // from class: X.19Nx
    };

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ad.feed.detailfeed.extension.DrawAdDataExtension", f = "DrawAdDataExtension.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "doRefresh", n = {"this", "beginRequestTime"}, s = {"L$0", "J$0"})
    /* renamed from: com.ss.android.ugc.aweme.ad.feed.detailfeed.extension.DrawAdDataExtension$doRefresh$1, reason: invalid class name */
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
            return DrawAdDataExtension.this.doRefresh(this);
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
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d2  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.detailfeed.extension.DrawAdDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void adjustRewardConfig(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r5, java.lang.Integer r6) {
        /*
            r4 = this;
            java.util.Iterator r1 = r5.iterator()
            r3 = 0
            r2 = 0
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            int r0 = X.C20341214bn.LIZ(r0)
            int r2 = r2 + r0
            goto L6
        L18:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r4.getFeedParam()
            com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam r0 = (com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam) r0
            com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel r0 = r0.getAdDetailFeedRewardModel()
            r1 = 0
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.ad.feed.detailfeed.DrawAdExtraModel r0 = r0.getExtra()
            if (r0 == 0) goto L96
            java.lang.Integer r0 = r0.getExpectRewardTime()
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r4.getFeedParam()
            com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam r0 = (com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam) r0
            com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel r0 = r0.getAdDetailFeedRewardModel()
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.ad.feed.detailfeed.DrawAdExtraModel r0 = r0.getExtra()
            if (r0 == 0) goto L47
            java.lang.Integer r1 = r0.getExpectRewardTime()
        L47:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r3 = r1.intValue()
        L4e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "maxViewTimeSecond: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "; effectiveTimeShare: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DrawAdDetailFeedDataExtension"
            com.ss.android.ugc.aweme.ad.base.log.AdALogHelper.LIZIZ(r0, r1)
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r4.getFeedParam()
            com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam r0 = (com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam) r0
            com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel r1 = r0.getAdDetailFeedRewardModel()
            if (r1 == 0) goto L7e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1.setViewTime(r0)
        L7e:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r4.getFeedParam()
            com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam r0 = (com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam) r0
            com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel r1 = r0.getAdDetailFeedRewardModel()
            if (r1 == 0) goto L95
            int r0 = java.lang.Math.min(r2, r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.setRealRewardTime(r0)
        L95:
            return
        L96:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.draw.ab.UseServerDrawEffectiveTimeAb.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.draw.ab.UseServerDrawEffectiveTimeAb.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Ld3
            if (r6 == 0) goto Lad
            int r3 = r6.intValue()
            goto L4e
        Lad:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r5, r3)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.feed.model.reward.DrawData r0 = r0.getDrawData()
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.feed.model.reward.EffectiveTime r0 = r0.getEffectiveTime()
            if (r0 == 0) goto Ld3
            java.lang.Integer r0 = r0.getInspireTimeShare()
            if (r0 == 0) goto Ld3
            int r3 = r0.intValue()
            goto L4e
        Ld3:
            r3 = 90
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.detailfeed.extension.DrawAdDataExtension.adjustRewardConfig(java.util.List, java.lang.Integer):void");
    }
}
