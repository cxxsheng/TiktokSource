package com.ss.android.ugc.aweme.im.share.sharelist.fetch;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger$tryRefreshRelationList$1", f = "ShareContactRequestTrigger.kt", i = {0, 2, 2, 2, 4, 4, 4, 5, 5, 5, 8, 8, 8, 8, 9, 9, 9, 10}, l = {MotionEventCompat.AXIS_GENERIC_16, 55, 61, IMOptSubThreadExperiment.ALL_OPEN, 73, 84, 86, 90, 97, 101, 107}, m = "invokeSuspend", n = {"reqUID", "reqUID", "lastResponse", "currentTimeS", "reqUID", "currentTimeS", "requestStart", "reqUID", "resp", "currentTimeS", "resp", "needRetry", "it", "currentTimeS", "resp", "needRetry", "currentTimeS", "resp"}, s = {"L$0", "L$0", "L$1", "J$0", "L$0", "J$0", "J$1", "L$0", "L$1", "J$0", "L$0", "L$1", "L$3", "J$0", "L$0", "L$1", "J$0", "L$0"})
/* loaded from: classes31.dex */
public final class ShareContactRequestTrigger$tryRefreshRelationList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GetShareListResponse $cachedResponse;
    public final /* synthetic */ ShareContactRequestTrigger.TriggerSource $source;
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareContactRequestTrigger$tryRefreshRelationList$1(ShareContactRequestTrigger.TriggerSource triggerSource, GetShareListResponse getShareListResponse, Continuation<? super ShareContactRequestTrigger$tryRefreshRelationList$1> continuation) {
        super(2, continuation);
        this.$source = triggerSource;
        this.$cachedResponse = getShareListResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareContactRequestTrigger$tryRefreshRelationList$1(this.$source, this.$cachedResponse, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:120:0x02cb, B:122:0x02d7], limit reached: 256 */
    /* JADX WARN: Path cross not found for [B:122:0x02d7, B:120:0x02cb], limit reached: 256 */
    /* JADX WARN: Path cross not found for [B:132:0x0336, B:143:0x036e], limit reached: 256 */
    /* JADX WARN: Path cross not found for [B:143:0x036e, B:132:0x0336], limit reached: 256 */
    /* JADX WARN: Path cross not found for [B:204:0x04ec, B:188:0x0497], limit reached: 256 */
    /* JADX WARN: Path cross not found for [B:239:0x049f, B:193:0x04a7], limit reached: 256 */
    /* JADX WARN: Path cross not found for [B:23:0x0098, B:32:0x00df], limit reached: 256 */
    /* JADX WARN: Path cross not found for [B:32:0x00df, B:23:0x0098], limit reached: 256 */
    /* JADX WARN: Path cross not found for [B:54:0x014e, B:62:0x017b], limit reached: 256 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0324 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04aa A[Catch: Exception -> 0x04bc, TRY_LEAVE, TryCatch #1 {Exception -> 0x04bc, blocks: (B:190:0x049f, B:195:0x04aa), top: B:239:0x049f }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x055b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x019b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x022e  */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.02xe] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:221:0x0559 -> B:170:0x040d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:223:0x055c -> B:170:0x040d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 1470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger$tryRefreshRelationList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
