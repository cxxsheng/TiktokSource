package com.ss.android.ugc.aweme.ml.video.channel.ui;

import X.C21331418Td;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.ui.MLVideoChannelListViewKt$observeUIState$2", f = "MLVideoChannelListView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MLVideoChannelListViewKt$observeUIState$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2Feed $this_observeUIState;
    public /* synthetic */ boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoChannelListViewKt$observeUIState$2(C2Feed c2Feed, Continuation<? super MLVideoChannelListViewKt$observeUIState$2> continuation) {
        super(2, continuation);
        this.$this_observeUIState = c2Feed;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MLVideoChannelListViewKt$observeUIState$2 mLVideoChannelListViewKt$observeUIState$2 = new MLVideoChannelListViewKt$observeUIState$2(this.$this_observeUIState, continuation);
        mLVideoChannelListViewKt$observeUIState$2.Z$0 = ((Boolean) obj).booleanValue();
        return mLVideoChannelListViewKt$observeUIState$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state change  isError changed ");
            sb.append(z);
            C21331418Td.LJFF(StringBuilderCache.release(sb));
            if (z) {
                this.$this_observeUIState.doLoadError(true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
