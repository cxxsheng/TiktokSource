package com.ss.android.ugc.aweme.im.business.sharemergepage.util;

import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import androidx.collection.RenamedLruCache;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MergeMsgInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS132S1100000_6;
import kotlin.jvm.internal.ALambdaS22S2000000_12;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader$syncDownload$2$1", f = "ShareMergeDownloader.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ShareMergeDownloader$syncDownload$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MergeMsgInfo>>, Object> {
    public final /* synthetic */ Message $message;
    public final /* synthetic */ String $skey;
    public final /* synthetic */ String $uri;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMergeDownloader$syncDownload$2$1(String str, String str2, Message message, Continuation<? super ShareMergeDownloader$syncDownload$2$1> continuation) {
        super(2, continuation);
        this.$uri = str;
        this.$skey = str2;
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareMergeDownloader$syncDownload$2$1(this.$uri, this.$skey, this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MergeMsgInfo>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<MergeMsgInfo>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<MergeMsgInfo>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Observable<List<MergeMsgInfo>> observableDoOnNext;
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
            String str = this.$uri;
            String str2 = this.$skey;
            Message message = this.$message;
            this.L$0 = str;
            this.L$1 = str2;
            this.L$2 = message;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            ShareMergeDownloader.LIZ.getClass();
            RenamedLruCache<String, Observable<List<MergeMsgInfo>>> renamedLruCache = ShareMergeDownloader.LIZJ;
            synchronized (renamedLruCache) {
                observableDoOnNext = renamedLruCache.get(str);
                if (observableDoOnNext != null) {
                    String str3 = ShareMergeDownloader.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get cache observable return it, msgid is ");
                    sb.append(message.getMsgId());
                    IMLog.i(str3, StringBuilderCache.release(sb));
                } else {
                    String str4 = ShareMergeDownloader.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("request it from network, msgid is ");
                    sb2.append(message.getMsgId());
                    IMLog.i(str4, StringBuilderCache.release(sb2));
                    observableDoOnNext = ShareMergeDownloader.RequestUrl.LIZ(message, str).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS132S1100000_6(str, message, 21), 17)).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS22S2000000_12(str, str2, 14), 17)).flatMap(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(368), 17)).subscribeOn(Schedulers.trampoline()).doOnError(new AConsumerS99S0100000_12((Function1) new ALambdaS63S1000000_12(str, 90), 44)).doOnNext(new AConsumerS99S0100000_12((Function1) new ALambdaS63S1000000_12(str, 91), 44));
                    Intrinsics.checkNotNull(observableDoOnNext);
                    renamedLruCache.put(str, observableDoOnNext);
                }
            }
            observableDoOnNext.subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<Object>) 399), 44), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<Object>) 400), 44));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
