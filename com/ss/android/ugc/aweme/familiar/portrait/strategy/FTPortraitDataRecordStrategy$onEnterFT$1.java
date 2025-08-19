package com.ss.android.ugc.aweme.familiar.portrait.strategy;

import X.C1024920cfX;
import X.C2254151D4o;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.portrait.strategy.FTPortraitDataRecordStrategy$onEnterFT$1", f = "FTPortraitDataRecordStrategy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class FTPortraitDataRecordStrategy$onEnterFT$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $time;
    public int label;
    public final /* synthetic */ C2254151D4o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FTPortraitDataRecordStrategy$onEnterFT$1(C2254151D4o c2254151D4o, int i, Continuation<? super FTPortraitDataRecordStrategy$onEnterFT$1> continuation) {
        super(2, continuation);
        this.this$0 = c2254151D4o;
        this.$time = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FTPortraitDataRecordStrategy$onEnterFT$1(this.this$0, this.$time, continuation);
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
            C2254151D4o c2254151D4o = this.this$0;
            c2254151D4o.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter_ft_time_");
            sb.append(c2254151D4o.LJIILL());
            C1024920cfX.LIZ(c2254151D4o, StringBuilderCache.release(sb), Boxing.boxInt(this.$time), false, this.this$0.LIZ);
            C2254151D4o c2254151D4o2 = this.this$0;
            c2254151D4o2.LIZ.erase(c2254151D4o2.LJIJI());
            Keva keva = c2254151D4o2.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("show_unread_Time_");
            sb2.append(c2254151D4o2.LJIILL());
            keva.erase(StringBuilderCache.release(sb2));
            Keva keva2 = c2254151D4o2.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("show_new_friend_num_");
            sb3.append(c2254151D4o2.LJIILL());
            keva2.erase(StringBuilderCache.release(sb3));
            Keva keva3 = c2254151D4o2.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("show_new_friend_time_");
            sb4.append(c2254151D4o2.LJIILL());
            keva3.erase(StringBuilderCache.release(sb4));
            c2254151D4o2.LIZ.erase(c2254151D4o2.LJIJ());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
