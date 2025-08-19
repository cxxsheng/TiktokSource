package com.ss.android.ugc.aweme.pad_impl.channel.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$refreshSection$1", f = "ChannelDataViewModel.kt", i = {0}, l = {266}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes33.dex */
public final class ChannelDataViewModel$refreshSection$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Boolean, Unit> $callback;
    public final /* synthetic */ int $count;
    public final /* synthetic */ int $position;
    public final /* synthetic */ String $sectionId;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ChannelDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelDataViewModel$refreshSection$1(ChannelDataViewModel channelDataViewModel, String str, int i, int i2, Function1<? super Boolean, Unit> function1, Continuation<? super ChannelDataViewModel$refreshSection$1> continuation) {
        super(2, continuation);
        this.this$0 = channelDataViewModel;
        this.$sectionId = str;
        this.$count = i;
        this.$position = i2;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChannelDataViewModel$refreshSection$1 channelDataViewModel$refreshSection$1 = new ChannelDataViewModel$refreshSection$1(this.this$0, this.$sectionId, this.$count, this.$position, this.$callback, continuation);
        channelDataViewModel$refreshSection$1.L$0 = obj;
        return channelDataViewModel$refreshSection$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$refreshSection$1$4", f = "ChannelDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$refreshSection$1$4, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Boolean, Unit> $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$callback, continuation);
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
                this.$callback.invoke(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x01e0: INVOKE 
      (r15 I:kotlinx.coroutines.CoroutineScope)
      (r16 I:kotlin.coroutines.CoroutineContext)
      (r17 I:kotlinx.coroutines.CoroutineStart)
      (r18 I:kotlin.jvm.functions.Function2)
      (r19 I:int)
      (r20 I:java.lang.Object)
     STATIC call: kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart, kotlin.jvm.functions.Function2, int, java.lang.Object):kotlinx.coroutines.Job A[Catch: all -> 0x01f7, MD:(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart, kotlin.jvm.functions.Function2, int, java.lang.Object):kotlinx.coroutines.Job (m)] (LINE:17236448), block:B:73:0x01bf */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0086 A[Catch: Exception -> 0x01be, all -> 0x01f7, TryCatch #0 {Exception -> 0x01be, blocks: (B:17:0x005a, B:18:0x005d, B:20:0x0065, B:22:0x006b, B:24:0x0071, B:34:0x0086, B:36:0x00a9, B:37:0x00ad, B:39:0x00b3, B:41:0x00c4, B:42:0x00c6, B:44:0x00d5, B:46:0x00d9, B:48:0x00df, B:50:0x00e5, B:51:0x00e9, B:53:0x00ef, B:56:0x0101, B:58:0x010e, B:59:0x0112, B:61:0x0118, B:63:0x012f, B:65:0x013f, B:66:0x0155, B:67:0x0159, B:70:0x016a, B:71:0x019b, B:9:0x0024, B:11:0x0036, B:12:0x003a), top: B:79:0x000c, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019b A[Catch: Exception -> 0x01be, all -> 0x01f7, TRY_LEAVE, TryCatch #0 {Exception -> 0x01be, blocks: (B:17:0x005a, B:18:0x005d, B:20:0x0065, B:22:0x006b, B:24:0x0071, B:34:0x0086, B:36:0x00a9, B:37:0x00ad, B:39:0x00b3, B:41:0x00c4, B:42:0x00c6, B:44:0x00d5, B:46:0x00d9, B:48:0x00df, B:50:0x00e5, B:51:0x00e9, B:53:0x00ef, B:56:0x0101, B:58:0x010e, B:59:0x0112, B:61:0x0118, B:63:0x012f, B:65:0x013f, B:66:0x0155, B:67:0x0159, B:70:0x016a, B:71:0x019b, B:9:0x0024, B:11:0x0036, B:12:0x003a), top: B:79:0x000c, outer: #1 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$refreshSection$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
