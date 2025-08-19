package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import X.C13P4;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuMaskV2AB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSmartSwitchUIAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$loadFromRemote$shouldUseSmartMode$1", f = "DanmakuSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DanmakuSource$loadFromRemote$shouldUseSmartMode$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public int label;
    public final /* synthetic */ DanmakuSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuSource$loadFromRemote$shouldUseSmartMode$1(DanmakuSource danmakuSource, Continuation<? super DanmakuSource$loadFromRemote$shouldUseSmartMode$1> continuation) {
        super(2, continuation);
        this.this$0 = danmakuSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuSource$loadFromRemote$shouldUseSmartMode$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DanmakuSource danmakuSource = this.this$0;
            Aweme aweme = danmakuSource.b;
            int i = danmakuSource.d;
            boolean z = true;
            if ((DanmakuMaskV2AB.LIZ() && C13P4.LIZ(aweme)) || i != 0 || aweme == null || ((!LongerVideoSizeUtils.LIZJ(aweme) && !LongerVideoSizeUtils.LIZ(aweme)) || (DanmakuSmartSwitchUIAB.LIZ() && !this.this$0.f.invoke().booleanValue()))) {
                z = false;
            }
            return Boxing.boxBoolean(z);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
