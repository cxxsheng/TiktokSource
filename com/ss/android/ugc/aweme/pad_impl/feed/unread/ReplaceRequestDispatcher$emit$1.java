package com.ss.android.ugc.aweme.pad_impl.feed.unread;

import X.C20208913vY;
import X.C781160Udr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.feed.unread.ReplaceRequestDispatcher$emit$1", f = "ReplaceRequestDispatcher.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class ReplaceRequestDispatcher$emit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AvailableWindowSize $windowSize;
    public final /* synthetic */ Function0<String> $windowType;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplaceRequestDispatcher$emit$1(Function0<String> function0, AvailableWindowSize availableWindowSize, Continuation<? super ReplaceRequestDispatcher$emit$1> continuation) {
        super(2, continuation);
        this.$windowType = function0;
        this.$windowSize = availableWindowSize;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReplaceRequestDispatcher$emit$1(this.$windowType, this.$windowSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            long jLIZ = ((C781160Udr) PadReplaceUnreadExperiment.LIZIZ.getValue()).LIZ();
            this.label = 1;
            if (DelayKt.delay(jLIZ, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        HashMap map = new HashMap();
        Function0<String> function0 = this.$windowType;
        AvailableWindowSize availableWindowSize = this.$windowSize;
        map.put("only_normal_video", ProfileManager.VERSION);
        map.put("pad_window_type", function0.invoke());
        map.put("pad_window_width", String.valueOf(availableWindowSize.LIZJ));
        map.put("pad_window_height", String.valueOf(availableWindowSize.LIZLLL));
        EventBusWrapper.post(new C20208913vY("pad_rotate", 15, map));
        return Unit.INSTANCE;
    }
}
