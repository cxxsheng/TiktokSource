package com.ss.android.ugc.aweme.emoji.smallemoji;

import X.C1739920vGl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.smallemoji.RecentSmallEmojiRepo$dataStateFlow$1", f = "RecentSmallEmojiRepo.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class RecentSmallEmojiRepo$dataStateFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $curUid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentSmallEmojiRepo$dataStateFlow$1(long j, Continuation<? super RecentSmallEmojiRepo$dataStateFlow$1> continuation) {
        super(2, continuation);
        this.$curUid = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecentSmallEmojiRepo$dataStateFlow$1(this.$curUid, continuation);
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
            List<String> listLIZJ = C1739920vGl.LIZ().LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dataStateFlow, write,dataUid=");
            sb.append(RecentSmallEmojiRepo.LIZIZ);
            sb.append(",curUid=");
            sb.append(this.$curUid);
            IMLog.LIZIZ("RecentSmallEmojiRepo", StringBuilderCache.release(sb));
            MutableStateFlow<List<String>> mutableStateFlow = RecentSmallEmojiRepo.LIZ;
            RecentSmallEmojiRepo.LIZIZ = Boxing.boxLong(this.$curUid);
            MutableStateFlow<List<String>> mutableStateFlow2 = RecentSmallEmojiRepo.LIZ;
            Intrinsics.checkNotNull(listLIZJ);
            mutableStateFlow2.setValue(listLIZJ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
