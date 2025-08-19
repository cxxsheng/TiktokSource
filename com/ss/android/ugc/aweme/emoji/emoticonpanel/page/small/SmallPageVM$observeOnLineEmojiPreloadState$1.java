package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small;

import X.C1740530vHk;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small.SmallPageVM$observeOnLineEmojiPreloadState$1", f = "SmallPageVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class SmallPageVM$observeOnLineEmojiPreloadState$1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
    public /* synthetic */ int I$0;
    public int label;
    public final /* synthetic */ SmallPageVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallPageVM$observeOnLineEmojiPreloadState$1(SmallPageVM smallPageVM, Continuation<? super SmallPageVM$observeOnLineEmojiPreloadState$1> continuation) {
        super(2, continuation);
        this.this$0 = smallPageVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SmallPageVM$observeOnLineEmojiPreloadState$1 smallPageVM$observeOnLineEmojiPreloadState$1 = new SmallPageVM$observeOnLineEmojiPreloadState$1(this.this$0, continuation);
        smallPageVM$observeOnLineEmojiPreloadState$1.I$0 = ((Number) obj).intValue();
        return smallPageVM$observeOnLineEmojiPreloadState$1;
    }

    public final Object invoke(int i, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
        return invoke(num.intValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int i = this.I$0;
            IMLog.i("SmallPageModel", "observeOnLineEmojiPreloadState1");
            if (i == 2 && Intrinsics.areEqual(this.this$0.LJFF.getValue().LIZ, C1740530vHk.LIZ)) {
                this.this$0.LJIILJJIL("online_emoticon_ready", null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
