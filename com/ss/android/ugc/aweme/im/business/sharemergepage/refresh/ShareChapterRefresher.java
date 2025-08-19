package com.ss.android.ugc.aweme.im.business.sharemergepage.refresh;

import X.C572060MOz;
import Y.AConsumerS100S0100000_13;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class ShareChapterRefresher {
    public static final ShareChapterRefresher LIZ = new ShareChapterRefresher();

    public static Object LIZJ(long j, List list, Continuation continuation) throws JSONException, NumberFormatException {
        Observable observableObserveOn;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Observable observableLIZIZ = C572060MOz.LIZIZ(Boxing.boxLong(j), list);
        if (observableLIZIZ != null && (observableObserveOn = observableLIZIZ.observeOn(Schedulers.io())) != null) {
            observableObserveOn.subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS896S0100000_12((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<Object>) 395), 61), new AConsumerS100S0100000_13((Function1) new ALambdaS896S0100000_12((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<Object>) 396), 61));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static Object LIZ(Message message, ShareMergeContent shareMergeContent, List list, Continuation continuation) {
        String mergeShareCardConId;
        if (shareMergeContent != null) {
            long originConvId = shareMergeContent.getOriginConvId();
            if (message != null && (mergeShareCardConId = MsgExtKt.getMergeShareCardConId(message)) != null) {
                if (list == null) {
                    return Unit.INSTANCE;
                }
                Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new ShareChapterRefresher$doRefresh$2(originConvId, mergeShareCardConId, list, null), continuation);
                if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objWithContext;
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(long r17, java.lang.String r19, java.util.List<com.bytedance.im.core.model.Message> r20, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r21) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.refresh.ShareChapterRefresher.LIZIZ(long, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
