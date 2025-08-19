package com.ss.android.ugc.aweme.im.business.sharemergepage.refresh;

import Y.AConsumerS100S0100000_13;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes6.dex */
public final class ShareCommentRefresher {
    public static final ShareCommentRefresher LIZ = new ShareCommentRefresher();

    public static Object LIZJ(long j, List list, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ChatRoomApiUtil.LIZJ(j, list).observeOn(Schedulers.io()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS896S0100000_12((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<Object>) 397), 62), new AConsumerS100S0100000_13((Function1) new ALambdaS896S0100000_12((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<Object>) 398), 62));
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
                Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new ShareCommentRefresher$doRefresh$2(originConvId, mergeShareCardConId, list, message, null), continuation);
                if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objWithContext;
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(long r19, java.lang.String r21, java.util.List<com.bytedance.im.core.model.Message> r22, com.bytedance.im.core.model.Message r23, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r24) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.refresh.ShareCommentRefresher.LIZIZ(long, java.lang.String, java.util.List, com.bytedance.im.core.model.Message, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
