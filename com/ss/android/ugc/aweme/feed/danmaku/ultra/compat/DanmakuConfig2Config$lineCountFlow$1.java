package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuLineCountResearchAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineCountFlow$1", f = "DanmakuConfig2Config.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuConfig2Config$lineCountFlow$1 extends SuspendLambda implements Function4<Integer, Boolean, Aweme, Continuation<? super Integer>, Object> {
    public /* synthetic */ int I$0;
    public /* synthetic */ Object L$0;
    public /* synthetic */ boolean Z$0;
    public int label;

    public DanmakuConfig2Config$lineCountFlow$1(Continuation<? super DanmakuConfig2Config$lineCountFlow$1> continuation) {
        super(4, continuation);
    }

    public final Object invoke(int i, boolean z, Aweme aweme, Continuation<? super Integer> continuation) {
        DanmakuConfig2Config$lineCountFlow$1 danmakuConfig2Config$lineCountFlow$1 = new DanmakuConfig2Config$lineCountFlow$1(continuation);
        danmakuConfig2Config$lineCountFlow$1.I$0 = i;
        danmakuConfig2Config$lineCountFlow$1.Z$0 = z;
        danmakuConfig2Config$lineCountFlow$1.L$0 = aweme;
        return danmakuConfig2Config$lineCountFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Boolean bool, Aweme aweme, Continuation<? super Integer> continuation) {
        return invoke(num.intValue(), bool.booleanValue(), aweme, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int i = this.I$0;
            boolean z = this.Z$0;
            Aweme aweme = (Aweme) this.L$0;
            Lazy lazy = DanmakuLineCountResearchAB.LIZ;
            return Boxing.boxInt(DanmakuLineCountResearchAB.LIZ(i, LongerVideoSizeUtils.isHorizontal(aweme), z));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
