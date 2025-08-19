package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC1021500ca1;
import X.C964830b6c;
import X.C972810bJU;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier$collectComponentVerifyResult$2", f = "MsgReachVerifier.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {76, 77}, m = "invokeSuspend", n = {"list", "componentId", "maxComponentCount", "index$iv", "list", "componentId", "maxComponentCount", "index$iv"}, s = {"L$0", "L$5", "I$0", "I$1", "L$0", "L$5", "I$0", "I$1"})
/* loaded from: classes17.dex */
public final class MsgReachVerifier$collectComponentVerifyResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<C972810bJU>>, Object> {
    public final /* synthetic */ List<C964830b6c> $params;
    public final /* synthetic */ String $tabId;
    public final /* synthetic */ AbstractC1021500ca1 $trigger;
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ MsgReachVerifier this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachVerifier$collectComponentVerifyResult$2(List<C964830b6c> list, AbstractC1021500ca1 abstractC1021500ca1, String str, MsgReachVerifier msgReachVerifier, Continuation<? super MsgReachVerifier$collectComponentVerifyResult$2> continuation) {
        super(2, continuation);
        this.$params = list;
        this.$trigger = abstractC1021500ca1;
        this.$tabId = str;
        this.this$0 = msgReachVerifier;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MsgReachVerifier$collectComponentVerifyResult$2(this.$params, this.$trigger, this.$tabId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<C972810bJU>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:33|66|34|(2:36|62)|77|37) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:43|(1:70)|44|68|45|(2:47|63)(3:48|72|49)) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0131, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x017d, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cb  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x00a2 -> B:17:0x00c5). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier$collectComponentVerifyResult$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
