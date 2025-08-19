package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule;

import X.C09FZ;
import X.C09I5;
import X.C2382409Fb;
import X.C2383509Fm;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.RecommendFeedAwemeModelKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$collect$1", f = "HolderRootVM.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class HolderRootVM$collect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2383509Fm $data;
    public int label;
    public final /* synthetic */ HolderRootVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HolderRootVM$collect$1(HolderRootVM holderRootVM, C2383509Fm c2383509Fm, Continuation<? super HolderRootVM$collect$1> continuation) {
        super(2, continuation);
        this.this$0 = holderRootVM;
        this.$data = c2383509Fm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HolderRootVM$collect$1(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        Aweme aweme2;
        SeriesStructV2 seriesStructV2;
        SeriesStatusStruct seriesStatusStruct;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2382409Fb c2382409Fb = this.this$0.u;
            C2383509Fm c2383509Fm = this.$data;
            this.label = 1;
            obj = c2382409Fb.LIZIZ(c2383509Fm, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJ((C09I5) obj)) {
            int i2 = C09FZ.LIZ[this.$data.a.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    C2383509Fm c2383509Fm2 = this.$data;
                    int i3 = !RecommendFeedAwemeModelKt.LIZLLL(c2383509Fm2) ? 1 : 0;
                    if (c2383509Fm2 != null && (aweme2 = c2383509Fm2.b) != null && (seriesStructV2 = aweme2.seriesInfo) != null && (seriesStatusStruct = seriesStructV2.status) != null) {
                        seriesStatusStruct.isCollected = i3;
                    }
                }
            } else {
                C2383509Fm c2383509Fm3 = this.$data;
                int i4 = !RecommendFeedAwemeModelKt.LIZJ(c2383509Fm3) ? 1 : 0;
                if (c2383509Fm3 != null && (aweme = c2383509Fm3.b) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                    albumInfoStruct.isCollect = i4;
                }
            }
            this.this$0.cl1(this.$data);
        }
        this.this$0.v = false;
        return Unit.INSTANCE;
    }
}
