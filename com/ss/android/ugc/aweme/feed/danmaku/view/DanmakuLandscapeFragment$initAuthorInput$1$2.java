package com.ss.android.ugc.aweme.feed.danmaku.view;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuInputUtils;
import com.ss.android.ugc.aweme.feed.danmaku.widget.DanmakuAuthorCheckView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuLandscapeFragment$initAuthorInput$1$2", f = "DanmakuLandscapeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DanmakuLandscapeFragment$initAuthorInput$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DanmakuAuthorCheckView $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuLandscapeFragment$initAuthorInput$1$2(DanmakuAuthorCheckView danmakuAuthorCheckView, Continuation<? super DanmakuLandscapeFragment$initAuthorInput$1$2> continuation) {
        super(2, continuation);
        this.$it = danmakuAuthorCheckView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuLandscapeFragment$initAuthorInput$1$2(this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$it.setChecked(((Keva) DanmakuInputUtils.LIZ.getValue()).getBoolean("enabled", true));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
