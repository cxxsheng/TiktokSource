package com.ss.android.ugc.aweme.feed.ui.masklayer2.action;

import X.C0XD7;
import X.C2199921Awd;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.AddWatchLaterAction$upsertWatchLater$1", f = "AddWatchLaterAction.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class AddWatchLaterAction$upsertWatchLater$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ Context $context;
    public int label;
    public final /* synthetic */ C0XD7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddWatchLaterAction$upsertWatchLater$1(Context context, Aweme aweme, C0XD7 c0xd7, Continuation<? super AddWatchLaterAction$upsertWatchLater$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$aweme = aweme;
        this.this$0 = c0xd7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddWatchLaterAction$upsertWatchLater$1(this.$context, this.$aweme, this.this$0, continuation);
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
            C2199921Awd c2199921Awd = C2199921Awd.LIZIZ;
            Context context = this.$context;
            Aweme aweme = this.$aweme;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C0XD7 c0xd7 = this.this$0;
            linkedHashMap.put("enter_from", c0xd7.c);
            String str = c0xd7.h.l;
            if (str.length() == 0) {
                str = "long_press";
            }
            linkedHashMap.put("enter_method", str);
            linkedHashMap.put("toast_enter_method", "long_press_toast");
            this.label = 1;
            if (c2199921Awd.LIZ(context, aweme, true, true, linkedHashMap, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
